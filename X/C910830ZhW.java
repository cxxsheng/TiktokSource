package X;

import android.os.Message;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.services.gameDetailPreloadPrediction.GameDetailPreloadPredictResultStrategy;
import com.bytedance.android.live.ai.impl.services.gameDetailPreloadPrediction.GameDetailPreloadPredictResultStrategyValue;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZhW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910830ZhW implements InterfaceC911610Zim, WeakHandler.IHandler {
    public static final C910830ZhW a = new C910830ZhW();
    public static boolean b = true;
    public static boolean c = true;
    public static InterfaceC910760ZhP d;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) throws JSONException {
        GameDetailPreloadPredictResultStrategyValue value;
        GameDetailPreloadPredictResultStrategyValue value2;
        Integer numValueOf;
        String id;
        Boolean prob_adjust;
        Float prob_float;
        if (c) {
            boolean z = true;
            if (!inferResponse.LIZ) {
                z = false;
            }
            if (z && (inferResponse instanceof C910860ZhZ)) {
                boolean z2 = C911390ZiQ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Succeed in response of algorithm package, probability is ");
                C910860ZhZ c910860ZhZ = (C910860ZhZ) inferResponse;
                GameDetailPreloadPredictResultStrategy gameDetailPreloadPredictResultStrategy = c910860ZhZ.LJII;
                Unit unit = null;
                if (gameDetailPreloadPredictResultStrategy != null) {
                    value = gameDetailPreloadPredictResultStrategy.getValue();
                } else {
                    value = null;
                }
                sb.append(value);
                C911390ZiQ.LIZ("LAI-GameDetailPreloadPredictManager", StringBuilderCache.release(sb));
                try {
                    GameDetailPreloadPredictResultStrategy gameDetailPreloadPredictResultStrategy2 = c910860ZhZ.LJII;
                    if (gameDetailPreloadPredictResultStrategy2 != null) {
                        value2 = gameDetailPreloadPredictResultStrategy2.getValue();
                    } else {
                        value2 = null;
                    }
                    GameDetailPreloadPredictResultStrategy gameDetailPreloadPredictResultStrategy3 = c910860ZhZ.LJII;
                    if (gameDetailPreloadPredictResultStrategy3 != null) {
                        numValueOf = Integer.valueOf(gameDetailPreloadPredictResultStrategy3.getType());
                    } else {
                        numValueOf = null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", numValueOf);
                    if (value2 != null) {
                        id = value2.getId();
                    } else {
                        id = null;
                    }
                    jSONObject.put("id", id);
                    if (value2 != null) {
                        prob_adjust = value2.getProb_adjust();
                    } else {
                        prob_adjust = null;
                    }
                    jSONObject.put("prob_adjust", prob_adjust);
                    if (value2 != null) {
                        prob_float = value2.getProb_float();
                    } else {
                        prob_float = null;
                    }
                    jSONObject.put("prob_float", prob_float);
                    jSONObject.put("raw_data", c910860ZhZ.LJIIIIZZ);
                    jSONObject.put("code", c910860ZhZ.LJFF);
                    jSONObject.put("message", c910860ZhZ.LJI);
                    InterfaceC910760ZhP interfaceC910760ZhP = d;
                    if (interfaceC910760ZhP != null) {
                        interfaceC910760ZhP.onComplete(jSONObject);
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.ser.gameDetailPreloadPrediction.GameDetailPreloadPredictManager", "sendResponseToAiDownloadPredictor", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            }
            InterfaceC910760ZhP interfaceC910760ZhP2 = d;
            if (interfaceC910760ZhP2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", Integer.valueOf(inferResponse.LIZJ));
                jSONObject2.put("message", inferResponse.getRawString());
                interfaceC910760ZhP2.onComplete(jSONObject2);
            }
            boolean z3 = C911390ZiQ.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error in response of algorithm package,");
            sb2.append(Integer.valueOf(inferResponse.LIZJ));
            sb2.append(" and message=");
            sb2.append(inferResponse.getRawString());
            C911390ZiQ.LIZIZ("LAI-GameDetailPreloadPredictManager", StringBuilderCache.release(sb2));
        }
    }

    public static void LIZIZ(final JSONObject params, final InterfaceC910760ZhP callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("games");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        if (jSONArrayOptJSONArray.length() == 0) {
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-GameDetailPreloadPredictManager", "game predict will not work in this room because diff game list is empty");
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("code", GeckoXAdapter.INVALID_BUCKET_ID).putOpt("message", "game predict will not work in this room because diff game list is empty");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPutOpt, "putOpt(...)");
            callback.onComplete(jSONObjectPutOpt);
            return;
        }
        params.put("is_first_predict", b);
        d = callback;
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0ZhX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (C910830ZhW.b) {
                    C910830ZhW.b = false;
                    C910830ZhW.c = true;
                }
                boolean z2 = C911390ZiQ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("game prediction has started, inputJson is ");
                sb.append(params);
                C911390ZiQ.LIZ("LAI-GameDetailPreloadPredictManager", StringBuilderCache.release(sb));
                Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                final String strValueOf = String.valueOf(System.currentTimeMillis());
                final JSONObject jSONObject = params;
                final C910830ZhW c910830ZhW = C910830ZhW.a;
                Pair pairLIZ = AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(strValueOf, jSONObject, c910830ZhW) { // from class: X.0ZhY
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(strValueOf, c910830ZhW, "live_game_detail_preload", jSONObject);
                        Intrinsics.checkNotNullParameter(strValueOf, "token");
                        Intrinsics.checkNotNullParameter(jSONObject, "params");
                        Intrinsics.checkNotNullParameter(c910830ZhW, "callback");
                    }
                });
                if (!((Boolean) pairLIZ.getFirst()).booleanValue()) {
                    InterfaceC910760ZhP interfaceC910760ZhP = callback;
                    JSONObject jSONObjectPutOpt2 = new JSONObject().putOpt("code", GeckoXAdapter.INVALID_BUCKET_ID).putOpt("message", pairLIZ.getSecond());
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPutOpt2, "putOpt(...)");
                    interfaceC910760ZhP.onComplete(jSONObjectPutOpt2);
                }
            }
        });
    }
}
