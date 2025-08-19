package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.InetAddress;

/* loaded from: classes43.dex */
public class SSDPNotifySocket extends HTTPMUSocket implements Runnable {
    public CallbackRunnable _d_p;
    public ControlPoint controlPoint;
    public Thread deviceNotifyThread;
    public boolean useIPv6Address;

    public static String com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPNotifySocket_779951267_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(779951267);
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

    public ControlPoint getControlPoint() {
        return this.controlPoint;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.ssdp.HTTPMUSocket
    public boolean close() {
        return super.close();
    }

    public void stop() {
        this.mLogger.d("SSDPNotifySocket", "_DLNA_SEARCH stop");
        this.deviceNotifyThread = null;
    }

    @Override // java.lang.Runnable
    public void run() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        ControlPoint controlPoint = getControlPoint();
        while (this.deviceNotifyThread == threadCurrentThread) {
            Thread.yield();
            try {
                SSDPPacket sSDPPacketReceive = receive();
                if (sSDPPacketReceive != null) {
                    InetAddress multicastInetAddress = getMulticastInetAddress();
                    InetAddress hostInetAddress = sSDPPacketReceive.getHostInetAddress();
                    if (multicastInetAddress.equals(hostInetAddress) || (DLNAOptionUtils.isEnableBroadcastSearch(this.mCastContext) && "255.255.255.255".equals(com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPNotifySocket_779951267_java_net_InetAddress_getHostAddress(hostInetAddress)))) {
                        if (controlPoint != null) {
                            controlPoint.notifyReceived(sSDPPacketReceive);
                        }
                    }
                }
            } catch (IOException e) {
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_DLNA_SEARCH receive notify exception ");
                sb.append(e.getMessage());
                castLogger.d("SSDPNotifySocket", StringBuilderCache.release(sb));
                return;
            }
        }
    }

    public void start() {
        StringBuffer stringBuffer = new StringBuffer("Cyber.SSDPNotifySocket/");
        String localAddress = getLocalAddress();
        if (localAddress != null && localAddress.length() > 0) {
            stringBuffer.append(getLocalAddress());
            stringBuffer.append(':');
            stringBuffer.append(getLocalPort());
            stringBuffer.append(" -> ");
            stringBuffer.append(getMulticastAddress());
            stringBuffer.append(':');
            stringBuffer.append(getMulticastPort());
            stringBuffer.append("SSDPNotifySocket");
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_DLNA_SEARCH start:");
        sb.append(stringBuffer.toString());
        castLogger.d("SSDPNotifySocket", StringBuilderCache.release(sb));
        TransmitThread transmitThread = new TransmitThread(this, stringBuffer.toString());
        this.deviceNotifyThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
    }

    public void setControlPoint(ControlPoint controlPoint) {
        this.controlPoint = controlPoint;
    }

    public SSDPNotifySocket(ContextManager.CastContext castContext) {
        super(castContext);
        setMulticastInetAddress("239.255.255.250", 1900);
        setControlPoint(null);
    }

    public boolean open(String str) {
        String iPv6Address;
        this.useIPv6Address = false;
        if (HostInterface.isIPv6Address(str)) {
            iPv6Address = SSDP.getIPv6Address();
            this.useIPv6Address = true;
        } else {
            iPv6Address = "239.255.255.250";
        }
        return super.open(iPv6Address, 1900, str);
    }

    public boolean post(SSDPNotifyRequest sSDPNotifyRequest) {
        String iPv6Address;
        if (this.useIPv6Address) {
            iPv6Address = SSDP.getIPv6Address();
        } else {
            iPv6Address = "239.255.255.250";
        }
        sSDPNotifyRequest.setHost(iPv6Address, 1900);
        return post((HTTPRequest) sSDPNotifyRequest);
    }

    public boolean postWithBroadcast(SSDPNotifyRequest sSDPNotifyRequest, String str, int i) {
        sSDPNotifyRequest.setHost("255.255.255.255", 1900);
        setMulticastInetAddress("255.255.255.255", 1900);
        return postWithBroadcast((HTTPRequest) sSDPNotifyRequest, str, i);
    }

    public boolean post(SSDPNotifyRequest sSDPNotifyRequest, String str, int i) {
        String iPv6Address;
        if (this.useIPv6Address) {
            iPv6Address = SSDP.getIPv6Address();
        } else {
            iPv6Address = "239.255.255.250";
        }
        sSDPNotifyRequest.setHost(iPv6Address, 1900);
        return post((HTTPRequest) sSDPNotifyRequest, str, i);
    }
}
