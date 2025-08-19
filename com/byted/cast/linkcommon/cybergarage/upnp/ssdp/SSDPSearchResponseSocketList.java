package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Vector;

/* loaded from: classes43.dex */
public class SSDPSearchResponseSocketList extends Vector {
    public InetAddress[] binds;
    public final ContextManager.CastContext castContext;

    public static String com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPSearchResponseSocketList_1862862365_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1862862365);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public boolean open() {
        return open(1900);
    }

    public void close() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPSearchResponseSocket(i).close();
        }
        clear();
    }

    public void start() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPSearchResponseSocket(i).start();
        }
    }

    public void stop() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPSearchResponseSocket(i).stop();
        }
    }

    public SSDPSearchResponseSocketList(ContextManager.CastContext castContext) {
        this.castContext = castContext;
    }

    public SSDPSearchResponseSocket getSSDPSearchResponseSocket(int i) {
        return (SSDPSearchResponseSocket) get(i);
    }

    public void setControlPoint(ControlPoint controlPoint) {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPSearchResponseSocket(i).setControlPoint(controlPoint);
        }
    }

    public boolean open(int i) {
        String[] strArr;
        InetAddress[] inetAddressArr = this.binds;
        if (inetAddressArr != null) {
            strArr = new String[inetAddressArr.length];
            for (int i2 = 0; i2 < inetAddressArr.length; i2++) {
                strArr[i2] = com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPSearchResponseSocketList_1862862365_java_net_InetAddress_getHostAddress(inetAddressArr[i2]);
            }
        } else {
            ArrayList<String> hostAddresses = HostInterface.getHostAddresses();
            int size = hostAddresses.size();
            strArr = new String[size];
            for (int i3 = 0; i3 < size; i3++) {
                strArr[i3] = hostAddresses.get(i3);
            }
        }
        for (String str : strArr) {
            try {
                SSDPSearchResponseSocket sSDPSearchResponseSocket = new SSDPSearchResponseSocket(this.castContext);
                if (sSDPSearchResponseSocket.open(str, i)) {
                    add(sSDPSearchResponseSocket);
                }
            } catch (Exception unused) {
                stop();
                close();
                clear();
                return false;
            }
        }
        if (size() == 0) {
            return false;
        }
        return true;
    }

    public SSDPSearchResponseSocketList(InetAddress[] inetAddressArr, ContextManager.CastContext castContext) {
        this.castContext = castContext;
        this.binds = inetAddressArr;
    }

    public boolean post(SSDPSearchRequest sSDPSearchRequest, boolean z) {
        String iPv6Address;
        int size = size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            if (i < size()) {
                SSDPSearchResponseSocket sSDPSearchResponseSocket = getSSDPSearchResponseSocket(i);
                String localAddress = sSDPSearchResponseSocket.getLocalAddress();
                sSDPSearchRequest.setLocalAddress(localAddress, z);
                if (z) {
                    iPv6Address = "239.255.255.250";
                } else {
                    iPv6Address = "255.255.255.255";
                }
                if (HostInterface.isIPv6Address(localAddress)) {
                    iPv6Address = SSDP.getIPv6Address();
                }
                if (!sSDPSearchResponseSocket.post(iPv6Address, 1900, sSDPSearchRequest)) {
                    z2 = false;
                }
            }
        }
        return z2;
    }

    public void postIpv4(SSDPSearchRequest sSDPSearchRequest, boolean z) {
        String str;
        int size = size();
        for (int i = 0; i < size; i++) {
            if (i < size()) {
                SSDPSearchResponseSocket sSDPSearchResponseSocket = getSSDPSearchResponseSocket(i);
                String localAddress = sSDPSearchResponseSocket.getLocalAddress();
                sSDPSearchRequest.setLocalAddress(localAddress, z);
                if (z) {
                    str = "239.255.255.250";
                } else {
                    str = "255.255.255.255";
                }
                if (!HostInterface.isIPv6Address(localAddress)) {
                    sSDPSearchResponseSocket.post(str, 1900, sSDPSearchRequest);
                }
            }
        }
    }
}
