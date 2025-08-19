package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.Utils;
import com.byted.cast.linkcommon.cybergarage.cast.CastSSDPPacket;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.net.BindException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class HTTPUSocket {
    public static final String TAG = "HTTPUSocket";
    public final ContextManager.CastContext castContext;
    public final CastLogger castLogger;
    public String localAddr = "";
    public CastMonitor mMonitor;
    public TeaEventTrack mTeaEventTrack;
    public DatagramSocket ssdpUniSock;

    public static String com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPUSocket_1969616527_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1969616527);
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

    public void finalize() {
        close();
    }

    public DatagramSocket getDatagramSocket() {
        return this.ssdpUniSock;
    }

    public DatagramSocket getUDPSocket() {
        return this.ssdpUniSock;
    }

    public boolean close() {
        DatagramSocket datagramSocket = this.ssdpUniSock;
        if (datagramSocket == null) {
            return true;
        }
        try {
            datagramSocket.close();
            this.ssdpUniSock = null;
            return true;
        } catch (Exception e) {
            Debug.warning(e);
            return false;
        }
    }

    public String getLocalAddress() {
        if (this.localAddr.length() > 0) {
            return this.localAddr;
        }
        DatagramSocket datagramSocket = this.ssdpUniSock;
        if (datagramSocket == null) {
            return this.localAddr;
        }
        return com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPUSocket_1969616527_java_net_InetAddress_getHostAddress(datagramSocket.getLocalAddress());
    }

    public boolean open() {
        close();
        try {
            this.ssdpUniSock = new DatagramSocket();
            return true;
        } catch (Exception e) {
            Debug.warning(e);
            close();
            return false;
        }
    }

    public SSDPPacket receive() throws IOException {
        int i;
        if (Utils.isOppo6()) {
            i = 2048;
        } else {
            i = 1024;
        }
        SSDPPacket sSDPPacket = new SSDPPacket(new byte[i], i);
        sSDPPacket.setLocalAddress(getLocalAddress());
        try {
            this.ssdpUniSock.receive(sSDPPacket.getDatagramPacket());
            sSDPPacket.setTimeStamp(System.currentTimeMillis());
            return sSDPPacket;
        } catch (Exception unused) {
            return null;
        }
    }

    public CastSSDPPacket receiveBDlink() throws IOException {
        int i;
        if (Utils.isOppo6()) {
            i = 2048;
        } else {
            i = 1024;
        }
        CastSSDPPacket castSSDPPacket = new CastSSDPPacket(new byte[i], i);
        castSSDPPacket.setLocalAddress(getLocalAddress());
        try {
            this.ssdpUniSock.receive(castSSDPPacket.getDatagramPacket());
            castSSDPPacket.setTimeStamp(System.currentTimeMillis());
            return castSSDPPacket;
        } catch (Exception unused) {
            return null;
        }
    }

    public void setLocalAddress(String str) {
        this.localAddr = str;
    }

    public HTTPUSocket(ContextManager.CastContext castContext) {
        this.castContext = castContext;
        this.castLogger = ContextManager.getLogger(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
    }

    public boolean open(int i) throws SocketException {
        close();
        try {
            InetSocketAddress inetSocketAddress = new InetSocketAddress(i);
            DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
            this.ssdpUniSock = datagramSocket;
            datagramSocket.setReuseAddress(true);
            this.ssdpUniSock.bind(inetSocketAddress);
            return true;
        } catch (Exception unused) {
            close();
            return false;
        }
    }

    public boolean open(String str, int i) {
        close();
        try {
            this.ssdpUniSock = new DatagramSocket(new InetSocketAddress(InetAddress.getByName(str), i));
            setLocalAddress(str);
            return true;
        } catch (BindException unused) {
            if (!open(i)) {
                return false;
            }
            setLocalAddress(str);
            return true;
        } catch (Exception unused2) {
            close();
            return false;
        }
    }

    public boolean post(String str, int i, String str2, String str3, boolean z) throws JSONException, IOException {
        try {
            this.ssdpUniSock.send(new DatagramPacket(str2.getBytes(), str2.getBytes().length, InetAddress.getByName(str), i));
            return true;
        } catch (Exception e) {
            if ("source".equals(str3)) {
                if (z) {
                    this.mMonitor.getSourceMonitor().sendDlnaBrowseError(22900012, e.getLocalizedMessage(), null);
                    if (this.mTeaEventTrack != null) {
                        HashMap<String, String> map = new HashMap<>();
                        map.put("err_code", String.valueOf(22900012));
                        map.put("err_msg", e.getMessage());
                        map.put("err_exception", e.getLocalizedMessage());
                        this.mTeaEventTrack.trackDlnaBrowse("failure", map);
                    }
                }
                CastLogger castLogger = this.castLogger;
                String str4 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_DLNA_SEARCH post search message e :");
                sb.append(e.getLocalizedMessage());
                castLogger.i(str4, StringBuilderCache.release(sb));
                return false;
            }
            this.castLogger.e(TAG, " post search message e :", e);
            return false;
        }
    }
}
