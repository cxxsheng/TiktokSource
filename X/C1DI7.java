package X;

import android.os.Handler;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.msg.utils.MainTaskScheduler;
import com.ss.ugc.live.sdk.platform.bytelink.ByteLinkMessageProvider;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import com.ss.ugc.live.sdk.platform.bytelink.utils.WSSubscribeRequestManager;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DI7, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DI7 implements C1DFY {
    public boolean a;
    public final /* synthetic */ ByteLinkMessageProvider b;

    @Override // X.C1DFY
    public final void LJ(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
    }

    @Override // X.C1DFY
    public final void onWSConnected() {
        this.a = true;
        this.b.x.LIZIZ("on ws connected");
        ByteLinkMessageProvider byteLinkMessageProvider = this.b;
        QmiHandler.removeMessages2(byteLinkMessageProvider.d, MessageConstant.MessageType.MESSAGE_DATA);
        QmiHandler.removeMessages2(byteLinkMessageProvider.d, 4104);
        this.b.LIZ();
        this.b.LJIILIIL();
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DID
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<OnWSPayloadListener> it = this.a.b.f14185t.iterator();
                while (it.hasNext()) {
                    it.next().onWSConnected();
                }
            }
        });
        ByteLinkMessageProvider byteLinkMessageProvider2 = this.b;
        byteLinkMessageProvider2.x.LIZIZ("register all tenants");
        Map<String, TenantPublishers> map = byteLinkMessageProvider2.x.f.LIZ().tenant_publishers_map;
        if (map != null) {
            Iterator<Map.Entry<String, TenantPublishers>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                byteLinkMessageProvider2.LJIILLIIL(key, "update", null);
            }
        }
    }

    public C1DI7(ByteLinkMessageProvider byteLinkMessageProvider) {
        this.b = byteLinkMessageProvider;
    }

    @Override // X.C1DFY
    public final void onWSDisconnected(final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1DHR c1dhr = this.b.x;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on ws disconnected, reason: ");
        sb.append(reason);
        c1dhr.LIZIZ(StringBuilderCache.release(sb));
        boolean z = this.a;
        this.a = false;
        ByteLinkMessageProvider byteLinkMessageProvider = this.b;
        if (QmiHandler.hasMessages2(byteLinkMessageProvider.d, MessageConstant.MessageType.MESSAGE_REVOKE)) {
            QmiHandler.removeMessages2(byteLinkMessageProvider.d, MessageConstant.MessageType.MESSAGE_REVOKE);
        }
        this.b.LIZ();
        if (this.b.x.g.invoke().LIZIZ() && z) {
            obtainMessage(4112).sendToTarget();
        } else if (this.b.x.g.invoke().LIZ()) {
            ByteLinkMessageProvider byteLinkMessageProvider2 = this.b;
            long jMin = byteLinkMessageProvider2.h;
            if (jMin <= 0) {
                jMin = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            }
            int i = byteLinkMessageProvider2.q;
            if (i > 0) {
                long jPow = jMin * ((long) Math.pow(2.0d, i));
                this.b.x.g.invoke().getClass();
                jMin = Math.min(jPow, 80000L);
            }
            this.b.LJIIL(jMin);
        } else {
            this.b.LJIIL(0L);
        }
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DIE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<OnWSPayloadListener> it = this.a.b.f14185t.iterator();
                while (it.hasNext()) {
                    it.next().onWSDisconnected(reason);
                }
            }
        });
    }

    @Override // X.C1DFY
    public final void LIZ(final PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        if (!this.b.LJIIIZ()) {
            return;
        }
        C1DHR c1dhr = this.b.x;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on ws message received, payload type: ");
        sb.append(payloadItem.getPayloadType());
        sb.append(", log id: ");
        sb.append(C2257601DHv.LJ(payloadItem));
        c1dhr.LIZIZ(StringBuilderCache.release(sb));
        String payloadType = payloadItem.getPayloadType();
        if (!Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_MSG.getType()) && !Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_RECONNECT.getType())) {
            if (Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_CLOSE.getType())) {
                this.b.LJFF("server close");
                this.b.LJIIL(0L);
            } else if (Intrinsics.areEqual(payloadType, "subscribe_ack")) {
                ByteLinkMessageProvider byteLinkMessageProvider = this.b;
                C1DHR c1dhr2 = byteLinkMessageProvider.x;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("receive subscribe ack, seqId: ");
                sb2.append(payloadItem.getSeqId());
                c1dhr2.LIZIZ(StringBuilderCache.release(sb2));
                WSSubscribeRequestManager wSSubscribeRequestManager = byteLinkMessageProvider.u;
                wSSubscribeRequestManager.getClass();
                C1DIK c1dik = wSSubscribeRequestManager.LIZJ.get(Long.valueOf(payloadItem.getSeqId()));
                if (c1dik != null) {
                    wSSubscribeRequestManager.LIZIZ.incrementAndGet();
                    wSSubscribeRequestManager.LIZJ.remove(Long.valueOf(payloadItem.getSeqId()));
                    if (!c1dik.LIZJ) {
                        C1DIL c1dil = c1dik.LIZIZ;
                        if (c1dil != null) {
                            QmiHandler.removeCallbacks2((Handler) MainTaskScheduler.LIZ.getValue(), c1dil);
                        }
                        InterfaceC2257751DIk interfaceC2257751DIk = c1dik.LIZLLL;
                        if (interfaceC2257751DIk != null) {
                            interfaceC2257751DIk.LIZIZ(true);
                        }
                    }
                }
                obtainMessage(4113, payloadItem).sendToTarget();
            } else {
                obtainMessage(4113, payloadItem).sendToTarget();
            }
        } else {
            this.b.f14184m = System.currentTimeMillis();
            payloadItem.receiveTime = System.currentTimeMillis();
            obtainMessage(4107, payloadItem).sendToTarget();
        }
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DIB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<OnWSPayloadListener> it = this.a.b.f14185t.iterator();
                while (it.hasNext()) {
                    it.next().onWSPayload(payloadItem);
                }
            }
        });
    }
}
