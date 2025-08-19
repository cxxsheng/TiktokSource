package X;

import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.android.live.base.model.message.ILiveMessageDelegate;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0rhv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603000rhv extends C1DL8 {
    public final String a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public int h;

    public C1603000rhv() {
        this("live_message");
    }

    @Override // X.C1DL8, X.C1DHU
    public final void onRelease() throws JSONException {
        long j;
        int i = this.h;
        if (i > 0) {
            int i2 = this.g;
            if (i2 > 0) {
                j = (long) ((this.b / i2) * 1000.0f);
            } else {
                j = 0;
            }
            float f = i;
            long j2 = (long) ((this.c / f) * 1000.0f);
            long j3 = (long) ((this.d / f) * 1000.0f);
            long j4 = (long) ((this.e / f) * 1000.0f);
            long j5 = (long) ((this.f / f) * 1000.0f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("httpCost: ");
            sb.append(j);
            sb.append(", decodeCost: ");
            sb.append(j2);
            sb.append(", decodeDispatchInterval: ");
            sb.append(j3);
            sb.append(", dispatchCost: ");
            sb.append(j4);
            sb.append(", totalClientCost: ");
            sb.append(j5);
            C1DGN.LIZ(StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, this.a);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("http_cost", j);
            jSONObject2.put("decode_cost", j2);
            jSONObject2.put("decode_dispatch_interval", j3);
            jSONObject2.put("dispatch_cost", j4);
            jSONObject2.put("total_client_cost", j5);
            LiveTracingMonitor.LJ("ttlive_message_dispatch_cost_status", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, jSONObject2, new JSONObject());
        }
    }

    public C1603000rhv(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        long receiveTime;
        long receiveTime2;
        if (iMessage instanceof AbstractC1602990rhu) {
            AbstractC1602990rhu abstractC1602990rhu = (AbstractC1602990rhu) iMessage;
            if (abstractC1602990rhu.isTimeCostCanUse()) {
                if (abstractC1602990rhu.getMessageFrom() == 0) {
                    receiveTime2 = abstractC1602990rhu.getReceiveTime() - abstractC1602990rhu.getHttpSendTime();
                } else {
                    receiveTime2 = 0;
                }
                long decodeEndTime = abstractC1602990rhu.getDecodeEndTime() - abstractC1602990rhu.getDecodeStartTime();
                long enqueueDispatchTime = abstractC1602990rhu.getEnqueueDispatchTime() - abstractC1602990rhu.getDecodeEndTime();
                long consumeTime = abstractC1602990rhu.getConsumeTime() - abstractC1602990rhu.getEnqueueDispatchTime();
                long consumeTime2 = abstractC1602990rhu.getConsumeTime() - abstractC1602990rhu.getReceiveTime();
                if (receiveTime2 > 0) {
                    this.b += receiveTime2 / 1000.0f;
                    this.g++;
                }
                this.c += decodeEndTime / 1000.0f;
                this.d += enqueueDispatchTime / 1000.0f;
                this.e += consumeTime / 1000.0f;
                this.f += consumeTime2 / 1000.0f;
                this.h++;
                return false;
            }
            return false;
        }
        if (!(iMessage instanceof ILiveMessage)) {
            return false;
        }
        ILiveMessageDelegate iLiveMessageDelegate = (ILiveMessageDelegate) iMessage;
        if (!iLiveMessageDelegate.isTimeCostCanUse()) {
            return false;
        }
        if (iLiveMessageDelegate.getMessageFrom() == 0) {
            receiveTime = iLiveMessageDelegate.getReceiveTime() - iLiveMessageDelegate.getHttpSendTime();
        } else {
            receiveTime = 0;
        }
        long decodeEndTime2 = iLiveMessageDelegate.getDecodeEndTime() - iLiveMessageDelegate.getDecodeStartTime();
        long enqueueDispatchTime2 = iLiveMessageDelegate.getEnqueueDispatchTime() - iLiveMessageDelegate.getDecodeEndTime();
        long consumeTime3 = iLiveMessageDelegate.getConsumeTime() - iLiveMessageDelegate.getEnqueueDispatchTime();
        long consumeTime4 = iLiveMessageDelegate.getConsumeTime() - iLiveMessageDelegate.getReceiveTime();
        if (receiveTime > 0) {
            this.b += receiveTime / 1000.0f;
            this.g++;
        }
        this.c += decodeEndTime2 / 1000.0f;
        this.d += enqueueDispatchTime2 / 1000.0f;
        this.e += consumeTime3 / 1000.0f;
        this.f += consumeTime4 / 1000.0f;
        this.h++;
        return false;
    }
}
