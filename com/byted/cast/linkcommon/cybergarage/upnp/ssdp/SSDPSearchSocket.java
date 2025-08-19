package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.upnp.device.SearchListener;
import com.byted.cast.linkcommon.cybergarage.util.ListenerList;
import com.byted.cast.linkcommon.cybergarage.util.TimerUtil;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;

/* loaded from: classes43.dex */
public class SSDPSearchSocket extends HTTPMUSocket implements Runnable {
    public CallbackRunnable _d_p;
    public ListenerList deviceSearchListenerList;
    public Thread deviceSearchThread;
    public boolean useIPv6Address;

    public static byte[] com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPSearchSocket_1922508871_java_net_InetAddress_getAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(100029, inetAddress)) {
            return inetAddress.getAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100029, inetAddress, objArr)) {
            return inetAddress.getAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(1922508871);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, "byte[]", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (byte[]) resultPreInvoke.getReturnValue();
        }
        byte[] address = inetAddress.getAddress();
        heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, address, extraInfo, true);
        return address;
    }

    public void stop() throws IOException {
        this.mLogger.i("SSDPSearchSocket", "stop");
        close();
        this.deviceSearchThread = null;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        while (this.deviceSearchThread == threadCurrentThread) {
            Thread.yield();
            try {
                SSDPPacket sSDPPacketReceive = receive();
                if (sSDPPacketReceive != null) {
                    TimerUtil.waitTime(5);
                    if (sSDPPacketReceive.isDiscover()) {
                        performSearchListener(sSDPPacketReceive);
                    }
                }
            } catch (IOException unused) {
                return;
            }
        }
    }

    public void start() {
        StringBuffer stringBuffer = new StringBuffer("Cyber.SSDPSearchSocket/");
        String localAddress = getLocalAddress();
        if (localAddress != null && localAddress.length() > 0) {
            stringBuffer.append(getLocalAddress());
            stringBuffer.append(':');
            stringBuffer.append(getLocalPort());
            stringBuffer.append(" -> ");
            stringBuffer.append(getMulticastAddress());
            stringBuffer.append(':');
            stringBuffer.append(getMulticastPort());
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("will start thread:");
        sb.append(stringBuffer.toString());
        castLogger.i("SSDPSearchSocket", StringBuilderCache.release(sb));
        TransmitThread transmitThread = new TransmitThread(this, stringBuffer.toString());
        this.deviceSearchThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
    }

    public void addSearchListener(SearchListener searchListener) {
        this.deviceSearchListenerList.add(searchListener);
    }

    public void removeSearchListener(SearchListener searchListener) {
        this.deviceSearchListenerList.remove(searchListener);
    }

    public boolean open(Inet4Address inet4Address) {
        this.useIPv6Address = false;
        return open("239.255.255.250", 1900, inet4Address);
    }

    public boolean open(Inet6Address inet6Address) {
        this.useIPv6Address = true;
        return open(SSDP.getIPv6Address(), 1900, inet6Address);
    }

    public void performSearchListener(SSDPPacket sSDPPacket) {
        int size = this.deviceSearchListenerList.size();
        for (int i = 0; i < size; i++) {
            ((SearchListener) this.deviceSearchListenerList.get(i)).deviceSearchReceived(sSDPPacket);
        }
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
        return open(iPv6Address, 1900, str);
    }

    public SSDPSearchSocket(ContextManager.CastContext castContext, InetAddress inetAddress) {
        super(castContext);
        this.deviceSearchListenerList = new ListenerList();
        this.deviceSearchThread = null;
        if (com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPSearchSocket_1922508871_java_net_InetAddress_getAddress(inetAddress).length != 4) {
            open((Inet6Address) inetAddress);
        } else {
            open((Inet4Address) inetAddress);
        }
    }

    public boolean open(String str, String str2) {
        if (HostInterface.isIPv6Address(str) && HostInterface.isIPv6Address(str2)) {
            this.useIPv6Address = true;
        } else if (HostInterface.isIPv4Address(str) && HostInterface.isIPv4Address(str2)) {
            this.useIPv6Address = false;
        } else {
            throw new IllegalArgumentException("Cannot open a UDP Socket for IPv6 address on IPv4 interface or viceversa");
        }
        return open(str2, 1900, str);
    }

    public SSDPSearchSocket(ContextManager.CastContext castContext, String str, int i, String str2) {
        super(castContext);
        this.deviceSearchListenerList = new ListenerList();
        this.deviceSearchThread = null;
        open(str, str2);
    }
}
