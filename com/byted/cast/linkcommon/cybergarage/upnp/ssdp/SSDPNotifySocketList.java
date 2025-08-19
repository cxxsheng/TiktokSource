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
public class SSDPNotifySocketList extends Vector {
    public InetAddress[] binds;
    public ContextManager.CastContext mCastContext;

    public static String com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPNotifySocketList_1358537636_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1358537636);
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

    public SSDPNotifySocketList() {
    }

    public void close() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPNotifySocket(i).close();
        }
        clear();
    }

    public void start() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPNotifySocket(i).start();
        }
    }

    public void stop() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPNotifySocket(i).stop();
        }
    }

    public boolean open() {
        String[] strArr;
        InetAddress[] inetAddressArr = this.binds;
        if (inetAddressArr != null) {
            strArr = new String[inetAddressArr.length];
            for (int i = 0; i < inetAddressArr.length; i++) {
                strArr[i] = com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPNotifySocketList_1358537636_java_net_InetAddress_getHostAddress(inetAddressArr[i]);
            }
        } else {
            ArrayList<String> hostAddresses = HostInterface.getHostAddresses();
            strArr = new String[hostAddresses.size()];
            for (int i2 = 0; i2 < hostAddresses.size(); i2++) {
                strArr[i2] = hostAddresses.get(i2);
            }
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (strArr[i3] != null) {
                SSDPNotifySocket sSDPNotifySocket = new SSDPNotifySocket(this.mCastContext);
                if (sSDPNotifySocket.open(strArr[i3])) {
                    add(sSDPNotifySocket);
                }
            }
        }
        if (size() == 0) {
            return false;
        }
        return true;
    }

    public SSDPNotifySocket getSSDPNotifySocket(int i) {
        return (SSDPNotifySocket) get(i);
    }

    public void setControlPoint(ControlPoint controlPoint) {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPNotifySocket(i).setControlPoint(controlPoint);
        }
    }

    public SSDPNotifySocketList(ContextManager.CastContext castContext, InetAddress[] inetAddressArr) {
        this.mCastContext = castContext;
        this.binds = inetAddressArr;
    }
}
