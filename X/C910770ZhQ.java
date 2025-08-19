package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.gamePrediction.GamePredictResultStrategy;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZhQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910770ZhQ implements InterfaceC911610Zim {
    public static final C910770ZhQ a = new C910770ZhQ();
    public static boolean b = true;
    public static boolean c = true;
    public static final C910800ZhT d = C910810ZhU.LIZ.getValue();
    public static InterfaceC910760ZhP e;
    public static ArrayList<Integer> f;
    public static ArrayList<Integer> g;
    public static ArrayList<Boolean> h;

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) throws JSONException {
        Map<String, Float> value;
        JSONObject jSONObjectLIZIZ;
        Map<String, Float> value2;
        boolean z = true;
        if (!inferResponse.LIZ) {
            z = false;
        }
        if (z && (inferResponse instanceof C910780ZhR)) {
            boolean z2 = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Succeed in response of algorithm package, probability is ");
            C910780ZhR c910780ZhR = (C910780ZhR) inferResponse;
            GamePredictResultStrategy gamePredictResultStrategy = c910780ZhR.LJII;
            Integer numValueOf = null;
            if (gamePredictResultStrategy != null) {
                value = gamePredictResultStrategy.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            sb.append(", timerPredictEnable=");
            sb.append(c);
            C911390ZiQ.LIZ("LAI-GamePredictManager", StringBuilderCache.release(sb));
            if (c && (!c910780ZhR.LIZIZ || d.LIZ())) {
                GamePredictResultStrategy gamePredictResultStrategy2 = c910780ZhR.LJII;
                if (gamePredictResultStrategy2 != null && (value2 = gamePredictResultStrategy2.getValue()) != null) {
                    jSONObjectLIZIZ = C599802Fl.LIZIZ(value2);
                } else {
                    jSONObjectLIZIZ = null;
                }
                JSONObject jSONObject = new JSONObject();
                GamePredictResultStrategy gamePredictResultStrategy3 = c910780ZhR.LJII;
                if (gamePredictResultStrategy3 != null) {
                    numValueOf = Integer.valueOf(gamePredictResultStrategy3.getType());
                }
                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("code", Integer.valueOf(c910780ZhR.LJFF)).putOpt("message", c910780ZhR.LJI).putOpt("strategy", jSONObject.putOpt("type", numValueOf).putOpt("value", jSONObjectLIZIZ));
                InterfaceC910760ZhP interfaceC910760ZhP = e;
                if (interfaceC910760ZhP != null) {
                    Intrinsics.checkNotNull(jSONObjectPutOpt);
                    interfaceC910760ZhP.onComplete(jSONObjectPutOpt);
                    return;
                }
                return;
            }
            InterfaceC910760ZhP interfaceC910760ZhP2 = e;
            if (interfaceC910760ZhP2 == null) {
                return;
            }
            interfaceC910760ZhP2.onComplete(new JSONObject());
            return;
        }
        boolean z3 = C911390ZiQ.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Error in response of algorithm package,");
        sb2.append(Integer.valueOf(inferResponse.LIZJ));
        sb2.append(" and message=");
        sb2.append(inferResponse.getRawString());
        C911390ZiQ.LIZIZ("LAI-GamePredictManager", StringBuilderCache.release(sb2));
        InterfaceC910760ZhP interfaceC910760ZhP3 = e;
        if (interfaceC910760ZhP3 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", Integer.valueOf(inferResponse.LIZJ));
            jSONObject2.put("message", inferResponse.getRawString());
            interfaceC910760ZhP3.onComplete(jSONObject2);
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
            C911390ZiQ.LIZ("LAI-GamePredictManager", "game predict will not work in this room because diff game list is empty");
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("code", GeckoXAdapter.INVALID_BUCKET_ID).putOpt("message", "game predict will not work in this room because diff game list is empty");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPutOpt, "putOpt(...)");
            callback.onComplete(jSONObjectPutOpt);
            return;
        }
        params.put("is_first_predict", b);
        e = callback;
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0ZhN
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:52:0x01d9 A[PHI: r13
              0x01d9: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v2 java.lang.String) binds: [B:49:0x01d0, B:47:0x01cd] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 481
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC910740ZhN.run():void");
            }
        });
    }
}
