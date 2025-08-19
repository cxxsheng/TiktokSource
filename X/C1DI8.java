package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.msg.utils.MainTaskScheduler;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DI8, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DI8 implements C1DFY {
    public final /* synthetic */ C1DI4 a;

    @Override // X.C1DFY
    public final void LJ(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
    }

    @Override // X.C1DFY
    public final void onWSConnected() {
        C1618190s6Q.LIZJ(this.a.z, "on ws connected");
        ((ArrayList) this.a.w).clear();
        C1DI4 c1di4 = this.a;
        QmiHandler.removeMessages2(c1di4.g, 2103);
        QmiHandler.removeMessages2(c1di4.g, 2104);
        this.a.LIZ();
        this.a.LJIILJJIL();
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DII
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OnWSPayloadListener onWSPayloadListener = this.a.a.f;
                if (onWSPayloadListener != null) {
                    onWSPayloadListener.onWSConnected();
                }
            }
        });
    }

    public C1DI8(C1DI4 c1di4) {
        this.a = c1di4;
    }

    @Override // X.C1DFY
    public final void onWSDisconnected(final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1DHQ c1dhq = this.a.z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on ws disconnected, reason: ");
        sb.append(reason);
        C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
        C1DI4 c1di4 = this.a;
        if (QmiHandler.hasMessages2(c1di4.g, 2108)) {
            QmiHandler.removeMessages2(c1di4.g, 2108);
        }
        this.a.LIZ();
        this.a.LJIILIIL(0L);
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DIJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OnWSPayloadListener onWSPayloadListener = this.a.a.f;
                if (onWSPayloadListener != null) {
                    onWSPayloadListener.onWSDisconnected(reason);
                }
            }
        });
    }

    @Override // X.C1DFY
    public final void LIZ(final PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        if (!this.a.LJIIJ()) {
            return;
        }
        C1DHQ c1dhq = this.a.z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on ws message received, payload type: ");
        sb.append(payloadItem.getPayloadType());
        sb.append(", log id: ");
        sb.append(C2257601DHv.LJ(payloadItem));
        C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
        String payloadType = payloadItem.getPayloadType();
        if (!Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_MSG.getType()) && !Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_RECONNECT.getType())) {
            if (Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_CLOSE.getType())) {
                this.a.LJFF("server close");
                this.a.LJIILIIL(0L);
            } else if (Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_HEARTBEAT.getType())) {
                obtainMessage(2109, payloadItem).sendToTarget();
            }
        } else {
            this.a.q = System.currentTimeMillis();
            payloadItem.receiveTime = System.currentTimeMillis();
            obtainMessage(2107, payloadItem).sendToTarget();
        }
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DIH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OnWSPayloadListener onWSPayloadListener = this.a.a.f;
                if (onWSPayloadListener != null) {
                    onWSPayloadListener.onWSPayload(payloadItem);
                }
            }
        });
    }
}
