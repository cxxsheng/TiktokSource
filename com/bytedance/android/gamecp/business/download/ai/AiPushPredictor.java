package com.bytedance.android.gamecp.business.download.ai;

import X.C120I;
import X.C1884340z1h;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.AiPushLimitManager;
import com.bytedance.android.gamecp.business.download.ai.AiPushPredictorMonitor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class AiPushPredictor {
    public static long LIZ;
    public static Disposable LIZIZ;

    public static void LIZ(final int i, JSONObject jSONObject, final Function2 function2) {
        AiPushPredictorMonitor.LIZ(i, AiPushPredictorMonitor.Status.PREDICT, null, null, null, null, 60);
        HostProxy.getHostService().getAiService().LJL(jSONObject, new C120I() { // from class: X.0yzF
            @Override // X.C120I
            public final void onComplete(JSONObject result) {
                boolean z;
                Double dValueOf;
                Intrinsics.checkNotNullParameter(result, "result");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("【预测结果】 result：");
                sb.append(result);
                GameCPLogger.LIZJ("push_calculate_trigger_predict", StringBuilderCache.release(sb));
                if (result.optInt("code") == 0) {
                    z = true;
                } else {
                    z = false;
                }
                String strOptString = null;
                if (z) {
                    JSONObject jSONObjectOptJSONObject = result.optJSONObject("strategy");
                    if (jSONObjectOptJSONObject != null && (dValueOf = Double.valueOf(jSONObjectOptJSONObject.optDouble("score"))) != null) {
                        if (dValueOf.doubleValue() >= C1884340z1h.LIZ.getValue().LJIIJ()) {
                            JSONObject jSONObjectOptJSONObject2 = result.optJSONObject("strategy");
                            if (jSONObjectOptJSONObject2 != null) {
                                strOptString = jSONObjectOptJSONObject2.optString("id");
                            }
                            GameCPLogger.LIZJ("push_calculate_trigger_predict", "【预测结果-成功】,需要请求服务端");
                            AiPushPredictorMonitor.LIZ(i, AiPushPredictorMonitor.Status.SUCCESS, null, null, null, null, 60);
                            function2.invoke(Boolean.TRUE, strOptString);
                            return;
                        }
                        GameCPLogger.LIZIZ("push_calculate_trigger_predict", "【预测结果-失败】score is less than settings");
                        AiPushPredictorMonitor.LIZ(i, AiPushPredictorMonitor.Status.FAIL, "predict_result_threshold_low", null, null, null, 56);
                        function2.invoke(Boolean.FALSE, null);
                        return;
                    }
                    GameCPLogger.LIZIZ("push_calculate_trigger_predict", "【预测结果-失败】 score is null");
                    AiPushPredictorMonitor.LIZ(i, AiPushPredictorMonitor.Status.FAIL, "predict_result_score_empty", null, null, null, 56);
                    return;
                }
                String strOptString2 = result.optString("message");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("【预测结果-失败】算法包推理失败 error=");
                sb2.append(strOptString2);
                GameCPLogger.LIZIZ("push_calculate_trigger_predict", StringBuilderCache.release(sb2));
                AiPushPredictorMonitor.LIZ(i, AiPushPredictorMonitor.Status.FAIL, "predict_result_error", null, null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("message", strOptString2)), 24);
                function2.invoke(Boolean.FALSE, null);
            }
        });
    }

    public static void LIZIZ(final int i, final JSONObject jSONObject, final Function2 onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerInstallPushPredict sense =");
        sb.append(i);
        sb.append(" params =");
        sb.append(jSONObject);
        GameCPLogger.LIZJ("push_calculate_trigger_predict", StringBuilderCache.release(sb));
        if (jSONObject == null) {
            GameCPLogger.LIZJ("push_calculate_trigger_predict", "params is null.");
            AiPushPredictorMonitor.LIZ(i, AiPushPredictorMonitor.Status.FAIL, "params_empty", null, null, null, 56);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - LIZ;
        if (jElapsedRealtime < C1884340z1h.LIZ.getValue().LJIIIZ() * 60 * 1000) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("push:召回预测失败,上次预测距今才");
            sb2.append(jElapsedRealtime);
            sb2.append(" 毫秒");
            GameCPLogger.LIZJ("push_calculate_trigger_predict", StringBuilderCache.release(sb2));
            AiPushPredictorMonitor.LIZ(i, AiPushPredictorMonitor.Status.FAIL, "too_fast_frequency_to_trigger", null, null, null, 56);
            return;
        }
        LIZ = SystemClock.elapsedRealtime();
        if (!AiPushLimitManager.LIZIZ(i)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("passive sense =");
            sb3.append(i);
            sb3.append(" exceeded the limit");
            GameCPLogger.LIZJ("push_calculate_trigger_predict", StringBuilderCache.release(sb3));
            return;
        }
        if (HostProxy.getHostService().getHostBusiness().isEnablePersonalRecommend()) {
            Disposable disposable = LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZIZ = null;
            JSONObject jSONObject2 = AiUserPortraitUtils.LIZ;
            LIZIZ = AiUserPortraitUtils.LIZ(2, jSONObject, new ALambdaS116S0101000_12(i, (int) onResult, (Function2<? super Boolean, ? super String, Unit>) 0), new Function2<Integer, String, Unit>() { // from class: com.bytedance.android.gamecp.business.download.ai.AiPushPredictor$triggerInstallPushPredict$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                    int iIntValue = num.intValue();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("用户画像数据获取失败,code=");
                    sb4.append(iIntValue);
                    sb4.append(",msg=");
                    sb4.append(str);
                    GameCPLogger.LIZJ("push_calculate_trigger_predict", StringBuilderCache.release(sb4));
                    AiPushPredictor.LIZ(i, jSONObject, onResult);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        LIZ(i, jSONObject, onResult);
    }
}
