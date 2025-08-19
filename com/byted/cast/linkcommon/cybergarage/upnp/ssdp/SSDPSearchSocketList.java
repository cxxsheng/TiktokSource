package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.upnp.device.SearchListener;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Vector;

/* loaded from: classes43.dex */
public class SSDPSearchSocketList extends Vector {
    public InetAddress[] binds;
    public CastLogger castLogger;
    public ContextManager.CastContext mCastContext;
    public String multicastIPv4;
    public String multicastIPv6;
    public int port;

    /* renamed from: com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPSearchSocketList_-618576061_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m232x9abb830b(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-618576061);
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

    public synchronized void close() {
        int size = size();
        for (int i = 0; i < size; i++) {
            SSDPSearchSocket sSDPSearchSocket = getSSDPSearchSocket(i);
            if (sSDPSearchSocket != null) {
                sSDPSearchSocket.close();
            }
        }
        clear();
    }

    public synchronized void start() {
        int size = size();
        for (int i = 0; i < size; i++) {
            SSDPSearchSocket sSDPSearchSocket = getSSDPSearchSocket(i);
            if (sSDPSearchSocket != null) {
                sSDPSearchSocket.start();
            }
        }
    }

    public synchronized void stop() {
        int size = size();
        for (int i = 0; i < size; i++) {
            SSDPSearchSocket sSDPSearchSocket = getSSDPSearchSocket(i);
            if (sSDPSearchSocket != null) {
                sSDPSearchSocket.stop();
            }
        }
    }

    public SSDPSearchSocketList() {
        this.multicastIPv4 = "239.255.255.250";
        this.multicastIPv6 = SSDP.getIPv6Address();
        this.port = 1900;
    }

    public synchronized boolean open() {
        String[] strArr;
        SSDPSearchSocket sSDPSearchSocket;
        InetAddress[] inetAddressArr = this.binds;
        if (inetAddressArr != null) {
            strArr = new String[inetAddressArr.length];
            for (int i = 0; i < inetAddressArr.length; i++) {
                strArr[i] = m232x9abb830b(inetAddressArr[i]);
            }
        } else {
            ArrayList<String> hostAddresses = HostInterface.getHostAddresses();
            int size = hostAddresses.size();
            strArr = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                strArr[i2] = hostAddresses.get(i2);
            }
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str = strArr[i3];
            if (str != null) {
                if (HostInterface.isIPv6Address(str)) {
                    sSDPSearchSocket = new SSDPSearchSocket(this.mCastContext, strArr[i3], this.port, this.multicastIPv6);
                } else {
                    sSDPSearchSocket = new SSDPSearchSocket(this.mCastContext, strArr[i3], this.port, this.multicastIPv4);
                }
                add(sSDPSearchSocket);
            }
        }
        return true;
    }

    public void addSearchListener(SearchListener searchListener) {
        int size = size();
        for (int i = 0; i < size; i++) {
            SSDPSearchSocket sSDPSearchSocket = getSSDPSearchSocket(i);
            if (sSDPSearchSocket != null) {
                sSDPSearchSocket.addSearchListener(searchListener);
            }
        }
    }

    public SSDPSearchSocket getSSDPSearchSocket(int i) {
        try {
            return (SSDPSearchSocket) get(i);
        } catch (Exception e) {
            this.castLogger.e("SSDPSearchSocketList", e.getMessage());
            return null;
        }
    }

    public SSDPSearchSocketList(ContextManager.CastContext castContext, InetAddress[] inetAddressArr) {
        this.multicastIPv4 = "239.255.255.250";
        this.multicastIPv6 = SSDP.getIPv6Address();
        this.port = 1900;
        this.binds = inetAddressArr;
        this.mCastContext = castContext;
        this.castLogger = ContextManager.getLogger(castContext);
    }

    public SSDPSearchSocketList(ContextManager.CastContext castContext, InetAddress[] inetAddressArr, int i, String str, String str2) {
        this.multicastIPv4 = "239.255.255.250";
        SSDP.getIPv6Address();
        this.binds = inetAddressArr;
        this.port = i;
        this.multicastIPv4 = str;
        this.multicastIPv6 = str2;
        this.mCastContext = castContext;
        this.castLogger = ContextManager.getLogger(castContext);
    }
}
