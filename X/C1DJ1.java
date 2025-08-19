package X;

import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.msg.utils.MainTaskScheduler;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DJ1, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DJ1 implements InterfaceC2256891DFc {
    public final /* synthetic */ C2257891DIy LIZ;

    @Override // X.InterfaceC2256891DFc
    public final void onWSConnected() {
        C1618190s6Q.LIZJ(this.LIZ.n, "on ws connected");
        if (!this.LIZ.l.LIZLLL()) {
            QmiHandler.removeMessages2(this.LIZ.b, 103);
        }
        this.LIZ.LIZIZ();
        this.LIZ.LJII();
        this.LIZ.LJIIJ();
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DJC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<C1DJ0> it = this.a.LIZ.l.LIZIZ().iterator();
                while (it.hasNext()) {
                    OnWSPayloadListener onWSPayloadListener = it.next().b;
                    if (onWSPayloadListener != null) {
                        onWSPayloadListener.onWSConnected();
                    }
                }
            }
        });
    }

    public C1DJ1(C2257891DIy c2257891DIy) {
        this.LIZ = c2257891DIy;
    }

    @Override // X.InterfaceC2256891DFc
    public final void LIZ(final PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DJB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<C1DJ0> it = this.a.LIZ.l.LIZIZ().iterator();
                while (it.hasNext()) {
                    OnWSPayloadListener onWSPayloadListener = it.next().b;
                    if (onWSPayloadListener != null) {
                        onWSPayloadListener.onWSPayload(payloadItem);
                    }
                }
            }
        });
        if (Intrinsics.areEqual(payloadItem.getPayloadType(), PayloadItemType.PAYLOAD_TYPE_UMGW.getType())) {
            Message messageObtainMessage = this.LIZ.b.obtainMessage(106, payloadItem);
            if (messageObtainMessage != null) {
                messageObtainMessage.sendToTarget();
                return;
            }
            return;
        }
        C1DHT c1dht = this.LIZ.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("drop ws message due to payload type: ");
        sb.append(payloadItem.getPayloadType());
        C1618190s6Q.LIZJ(c1dht, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2256891DFc
    public final void onWSDisconnected(final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1DHT c1dht = this.LIZ.n;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on ws disconnected, reason: ");
        sb.append(reason);
        C1618190s6Q.LIZJ(c1dht, StringBuilderCache.release(sb));
        Iterator<Map.Entry<Long, C1DJ0>> it = this.LIZ.l.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().c.LIZLLL(C2257971DJg.LIZ);
        }
        this.LIZ.k.LIZ.clear();
        C2257891DIy c2257891DIy = this.LIZ;
        if (QmiHandler.hasMessages2(c2257891DIy.b, 107)) {
            QmiHandler.removeMessages2(c2257891DIy.b, 107);
        }
        this.LIZ.LIZIZ();
        C2257891DIy c2257891DIy2 = this.LIZ;
        c2257891DIy2.LJI(c2257891DIy2.LIZ());
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DJD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<C1DJ0> it2 = this.a.LIZ.l.LIZIZ().iterator();
                while (it2.hasNext()) {
                    OnWSPayloadListener onWSPayloadListener = it2.next().b;
                    if (onWSPayloadListener != null) {
                        onWSPayloadListener.onWSDisconnected(reason);
                    }
                }
            }
        });
    }
}
