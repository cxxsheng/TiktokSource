package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class SSDPSearchResponseSocket extends HTTPUSocket implements Runnable {
    public CallbackRunnable _d_p;
    public ControlPoint controlPoint;
    public Thread deviceSearchResponseThread;

    public ControlPoint getControlPoint() {
        return this.controlPoint;
    }

    public void stop() {
        this.castLogger.d("SSDPSearchResponseSocket", "_DLNA_SEARCH stop");
        this.deviceSearchResponseThread = null;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, IOException {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        ControlPoint controlPoint = getControlPoint();
        while (this.deviceSearchResponseThread == threadCurrentThread) {
            Thread.yield();
            SSDPPacket sSDPPacketReceive = receive();
            if (sSDPPacketReceive != null) {
                CastLogger castLogger = this.castLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_DLNA_SEARCH receive search package ");
                sb.append(sSDPPacketReceive.toString());
                castLogger.d("SSDPSearchResponseSocket", StringBuilderCache.release(sb));
                if (controlPoint != null) {
                    controlPoint.searchResponseReceived(sSDPPacketReceive);
                }
            } else {
                return;
            }
        }
    }

    public void start() {
        InetAddress localAddress;
        StringBuffer stringBuffer = new StringBuffer("Cyber.SSDPSearchResponseSocket/");
        DatagramSocket datagramSocket = getDatagramSocket();
        if (datagramSocket != null && (localAddress = datagramSocket.getLocalAddress()) != null) {
            stringBuffer.append(localAddress);
            stringBuffer.append(':');
            stringBuffer.append(datagramSocket.getLocalPort());
        }
        if (this.deviceSearchResponseThread != null) {
            return;
        }
        CastLogger castLogger = this.castLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_DLNA_SEARCH start:");
        sb.append(stringBuffer.toString());
        castLogger.d("SSDPSearchResponseSocket", StringBuilderCache.release(sb));
        TransmitThread transmitThread = new TransmitThread(this, stringBuffer.toString());
        this.deviceSearchResponseThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
    }

    public void setControlPoint(ControlPoint controlPoint) {
        this.controlPoint = controlPoint;
    }

    public SSDPSearchResponseSocket(ContextManager.CastContext castContext) {
        super(castContext);
        setControlPoint(null);
    }

    public boolean post(String str, int i, SSDPSearchResponse sSDPSearchResponse) {
        return post(str, i, sSDPSearchResponse.getHeader(), "sink", false);
    }

    public boolean post(String str, int i, SSDPSearchRequest sSDPSearchRequest) throws JSONException, IOException {
        boolean z;
        ControlPoint controlPoint;
        CastLogger castLogger = this.castLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_DLNA_SEARCH post search request addr:");
        sb.append(str);
        sb.append(", port:");
        sb.append(i);
        sb.append(", req:");
        sb.append(sSDPSearchRequest.toString());
        castLogger.d("SSDPSearchResponseSocket", StringBuilderCache.release(sb));
        String string = sSDPSearchRequest.toString();
        ControlPoint controlPoint2 = this.controlPoint;
        if (controlPoint2 != null && !controlPoint2.isSendSearchSuccess()) {
            z = true;
        } else {
            z = false;
        }
        boolean zPost = post(str, i, string, "source", z);
        if (zPost && (controlPoint = this.controlPoint) != null) {
            if (!controlPoint.isSendSearchSuccess()) {
                ContextManager.getMonitor(this.castContext).getSourceMonitor().sendDlnaSearchSendSuccess(null);
            }
            this.controlPoint.setSendSearchSuccess(true);
        }
        return zPost;
    }
}
