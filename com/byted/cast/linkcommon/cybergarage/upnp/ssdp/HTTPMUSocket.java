package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Utils;
import com.byted.cast.linkcommon.cybergarage.cast.CastSSDPPacket;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.util.Enumeration;

/* loaded from: classes43.dex */
public class HTTPMUSocket {
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public InetSocketAddress ssdpMultiGroup;
    public NetworkInterface ssdpMultiIf;
    public MulticastSocket ssdpMultiSock;

    /* renamed from: com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_-1164832549_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m231xe0b05c32(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1164832549);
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

    public static String com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_1222652168_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1222652168);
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

    public static Enumeration com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_1222652168_java_net_NetworkInterface_getInetAddresses(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1222652168);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static String com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_340041187_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(340041187);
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

    public static Enumeration com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_340041187_java_net_NetworkInterface_getInetAddresses(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(340041187);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public HTTPMUSocket() {
    }

    public void finalize() throws IOException {
        close();
    }

    public MulticastSocket getSocket() {
        return this.ssdpMultiSock;
    }

    public int getLocalPort() {
        return this.ssdpMultiSock.getLocalPort();
    }

    public InetAddress getMulticastInetAddress() {
        return this.ssdpMultiGroup.getAddress();
    }

    public int getMulticastPort() {
        return this.ssdpMultiGroup.getPort();
    }

    public String getMulticastAddress() {
        return m231xe0b05c32(getMulticastInetAddress());
    }

    public boolean close() throws IOException {
        MulticastSocket multicastSocket = this.ssdpMultiSock;
        if (multicastSocket == null) {
            return true;
        }
        try {
            multicastSocket.leaveGroup(this.ssdpMultiGroup, this.ssdpMultiIf);
            this.ssdpMultiSock.close();
            this.ssdpMultiSock = null;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public String getLocalAddress() {
        InetSocketAddress inetSocketAddress = this.ssdpMultiGroup;
        if (inetSocketAddress != null && this.ssdpMultiIf != null) {
            InetAddress address = inetSocketAddress.getAddress();
            Enumeration enumerationCom_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_1222652168_java_net_NetworkInterface_getInetAddresses = com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_1222652168_java_net_NetworkInterface_getInetAddresses(this.ssdpMultiIf);
            while (enumerationCom_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_1222652168_java_net_NetworkInterface_getInetAddresses.hasMoreElements()) {
                InetAddress inetAddress = (InetAddress) enumerationCom_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_1222652168_java_net_NetworkInterface_getInetAddresses.nextElement();
                if ((address instanceof Inet6Address) && (inetAddress instanceof Inet6Address)) {
                    return com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_1222652168_java_net_InetAddress_getHostAddress(inetAddress);
                }
                if ((address instanceof Inet4Address) && (inetAddress instanceof Inet4Address)) {
                    return com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_1222652168_java_net_InetAddress_getHostAddress(inetAddress);
                }
            }
        }
        return "";
    }

    public String getLocalIPV4Address() {
        InetSocketAddress inetSocketAddress = this.ssdpMultiGroup;
        if (inetSocketAddress != null && this.ssdpMultiIf != null) {
            InetAddress address = inetSocketAddress.getAddress();
            Enumeration enumerationCom_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_340041187_java_net_NetworkInterface_getInetAddresses = com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_340041187_java_net_NetworkInterface_getInetAddresses(this.ssdpMultiIf);
            while (enumerationCom_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_340041187_java_net_NetworkInterface_getInetAddresses.hasMoreElements()) {
                InetAddress inetAddress = (InetAddress) enumerationCom_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_340041187_java_net_NetworkInterface_getInetAddresses.nextElement();
                if ((address instanceof Inet4Address) && (inetAddress instanceof Inet4Address)) {
                    return com_byted_cast_linkcommon_cybergarage_upnp_ssdp_HTTPMUSocket_340041187_java_net_InetAddress_getHostAddress(inetAddress);
                }
            }
        }
        return "";
    }

    public SSDPPacket receive() {
        int i;
        if (Utils.isOppo6()) {
            i = 2048;
        } else {
            i = 1024;
        }
        SSDPPacket sSDPPacket = new SSDPPacket(new byte[i], i);
        sSDPPacket.setLocalAddress(getLocalIPV4Address());
        MulticastSocket multicastSocket = this.ssdpMultiSock;
        if (multicastSocket != null) {
            try {
                multicastSocket.receive(sSDPPacket.getDatagramPacket());
                sSDPPacket.setTimeStamp(System.currentTimeMillis());
                return sSDPPacket;
            } catch (Exception e) {
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive null pointer exception:");
                sb.append(e);
                castLogger.e("HTTPMUSocket", StringBuilderCache.release(sb));
                return null;
            }
        }
        throw new IOException("Multicast socket has already been closed.");
    }

    public CastSSDPPacket receiveBDLink() {
        int i;
        if (Utils.isOppo6()) {
            i = 2048;
        } else {
            i = 1024;
        }
        CastSSDPPacket castSSDPPacket = new CastSSDPPacket(new byte[i], i);
        castSSDPPacket.setLocalAddress(getLocalAddress());
        MulticastSocket multicastSocket = this.ssdpMultiSock;
        if (multicastSocket != null) {
            try {
                multicastSocket.receive(castSSDPPacket.getDatagramPacket());
                castSSDPPacket.setTimeStamp(System.currentTimeMillis());
                return castSSDPPacket;
            } catch (NullPointerException e) {
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive null pointer exception:");
                sb.append(e);
                castLogger.e("HTTPMUSocket", StringBuilderCache.release(sb));
                return null;
            }
        }
        throw new IOException("Multicast socket has already been closed.");
    }

    public boolean send(String str) {
        return send(str, null, -1);
    }

    public HTTPMUSocket(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
    }

    public boolean post(HTTPRequest hTTPRequest) {
        return send(hTTPRequest.toString(), null, -1);
    }

    public boolean setMulticastInetAddress(String str, int i) {
        try {
            this.ssdpMultiGroup = new InetSocketAddress(InetAddress.getByName(str), i);
            return true;
        } catch (Exception e) {
            Debug.warning(e);
            return false;
        }
    }

    public boolean open(String str, int i, String str2) {
        try {
            return open(str, i, InetAddress.getByName(str2));
        } catch (Exception e) {
            Debug.warning(e);
            return false;
        }
    }

    public boolean post(HTTPRequest hTTPRequest, String str, int i) {
        return send(hTTPRequest.toString(), str, i);
    }

    public boolean postWithBroadcast(HTTPRequest hTTPRequest, String str, int i) {
        return sendWithBroadcast(hTTPRequest.toString(), str, i);
    }

    public boolean open(String str, int i, InetAddress inetAddress) throws IOException {
        try {
            MulticastSocket multicastSocket = new MulticastSocket((SocketAddress) null);
            this.ssdpMultiSock = multicastSocket;
            multicastSocket.setReuseAddress(true);
            this.ssdpMultiSock.bind(new InetSocketAddress(i));
            if (this.ssdpMultiGroup == null) {
                this.ssdpMultiGroup = new InetSocketAddress(InetAddress.getByName(str), i);
            }
            NetworkInterface byInetAddress = NetworkInterface.getByInetAddress(inetAddress);
            this.ssdpMultiIf = byInetAddress;
            this.ssdpMultiSock.joinGroup(this.ssdpMultiGroup, byInetAddress);
            return true;
        } catch (Exception e) {
            Debug.warning(e);
            return false;
        }
    }

    public boolean send(String str, String str2, int i) throws IOException {
        MulticastSocket multicastSocket;
        try {
            if (str2 != null && i >= 0) {
                multicastSocket = new MulticastSocket((SocketAddress) null);
                multicastSocket.bind(new InetSocketAddress(str2, i));
            } else {
                multicastSocket = new MulticastSocket();
            }
            DatagramPacket datagramPacket = new DatagramPacket(str.getBytes(), str.getBytes().length, this.ssdpMultiGroup);
            multicastSocket.setTimeToLive(UPnP.getTimeToLive());
            multicastSocket.send(datagramPacket);
            multicastSocket.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean sendWithBroadcast(String str, String str2, int i) throws IOException {
        MulticastSocket multicastSocket;
        try {
            if (str2 != null && i >= 0) {
                multicastSocket = new MulticastSocket((SocketAddress) null);
                multicastSocket.bind(new InetSocketAddress(str2, i));
            } else {
                multicastSocket = new MulticastSocket();
            }
            multicastSocket.setBroadcast(true);
            DatagramPacket datagramPacket = new DatagramPacket(str.getBytes(), str.getBytes().length, this.ssdpMultiGroup);
            multicastSocket.setTimeToLive(UPnP.getTimeToLive());
            multicastSocket.send(datagramPacket);
            multicastSocket.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
