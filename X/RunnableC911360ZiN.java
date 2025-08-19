package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.config.LiveDetectionConfig;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.services.liveAnomalyDetection.LiveAnomalyDetectManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC911360ZiN implements Runnable {
    public static final RunnableC911360ZiN a = new RunnableC911360ZiN();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("predictRunnable, userCount: ");
        sb.append(LiveAnomalyDetectManager.f);
        C911390ZiQ.LIZ("LiveAnomalyDetect", StringBuilderCache.release(sb));
        LiveAnomalyDetectManager liveAnomalyDetectManager = LiveAnomalyDetectManager.a;
        if (((LiveDetectionConfig) LiveAnomalyDetectManager.b.getValue()).getRequiredAudienceCount() > LiveAnomalyDetectManager.f) {
            return;
        }
        Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        JSONObject jSONObjectPut = new JSONObject().put("trigger_event", "anchor_detect");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(strValueOf, jSONObjectPut) { // from class: X.0Zi4
            /* JADX WARN: Illegal instructions before constructor call */
            {
                LiveAnomalyDetectManager callback = LiveAnomalyDetectManager.a;
                Intrinsics.checkNotNullParameter(strValueOf, "token");
                Intrinsics.checkNotNullParameter(jSONObjectPut, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                super(strValueOf, callback, "live_anomaly_detection", jSONObjectPut, false);
            }
        });
    }
}
