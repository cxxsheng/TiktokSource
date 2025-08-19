package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910900Zhd implements InterfaceC911610Zim {
    public static final C910900Zhd a = new C910900Zhd();
    public static InterfaceC910760ZhP b;

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[PHI: r1 r4
      0x003d: PHI (r1v6 java.util.Map<java.lang.String, java.lang.Float>) = (r1v4 java.util.Map<java.lang.String, java.lang.Float>), (r1v7 java.util.Map<java.lang.String, java.lang.Float>) binds: [B:18:0x003b, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r4v4 java.lang.Object) = (r4v1 java.lang.Object), (r4v5 java.lang.Object) binds: [B:18:0x003b, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e A[PHI: r4
      0x007e: PHI (r4v2 java.lang.Object) = (r4v1 java.lang.Object), (r4v4 java.lang.Object) binds: [B:18:0x003b, B:20:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC911610Zim
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.ai.api.InferResponse r7) throws org.json.JSONException {
        /*
            r6 = this;
            boolean r0 = r7.LIZ
            r1 = 1
            if (r0 != r1) goto La4
            r0 = 1
        L6:
            java.lang.String r5 = "message"
            java.lang.String r4 = "code"
            if (r0 == 0) goto L87
            boolean r0 = r7 instanceof X.C910920Zhf
            if (r0 == 0) goto L87
            X.0Zhf r7 = (X.C910920Zhf) r7
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            boolean r0 = r7.LIZ
            r1 = r1 ^ r0
            r3.put(r4, r1)
            java.lang.String r0 = r7.LJFF
            r3.put(r5, r0)
            com.bytedance.android.live.ai.impl.services.gamepush.GamePushResultStrategy r0 = r7.LJI
            r5 = 0
            if (r0 == 0) goto L85
            java.util.Map r1 = r0.getValue()
            if (r1 == 0) goto L39
            java.util.Map$Entry r0 = com.bytedance.android.live.core.utils.KotlinUtilsKt.LIZIZ(r1)
            if (r0 == 0) goto L39
            java.lang.Object r4 = r0.getKey()
            if (r4 != 0) goto L3d
        L39:
            java.lang.String r4 = ""
            if (r1 == 0) goto L7e
        L3d:
            java.util.Map$Entry r0 = com.bytedance.android.live.core.utils.KotlinUtilsKt.LIZIZ(r1)
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
        L51:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            com.bytedance.android.live.ai.impl.services.gamepush.GamePushResultStrategy r0 = r7.LJI
            if (r0 == 0) goto L62
            int r0 = r0.getType()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L62:
            java.lang.String r0 = "type"
            r1.put(r0, r5)
            java.lang.String r0 = "score"
            r1.put(r0, r2)
            java.lang.String r0 = "id"
            r1.put(r0, r4)
            java.lang.String r0 = "strategy"
            r3.put(r0, r1)
            X.0ZhP r0 = X.C910900Zhd.b
            if (r0 == 0) goto L7d
            r0.onComplete(r3)
        L7d:
            return
        L7e:
            r0 = 0
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            goto L51
        L85:
            r1 = r5
            goto L39
        L87:
            X.0ZhP r2 = X.C910900Zhd.b
            if (r2 == 0) goto L7d
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            int r0 = r7.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r4, r0)
            java.lang.String r0 = r7.getRawString()
            r1.put(r5, r0)
            r2.onComplete(r1)
            return
        La4:
            r0 = 0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C910900Zhd.LIZ(com.bytedance.android.live.ai.api.InferResponse):void");
    }

    public final void LIZIZ(final JSONObject params, InterfaceC910760ZhP callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        b = callback;
        Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
        final String strValueOf = String.valueOf(System.currentTimeMillis());
        Pair pairLIZ = AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(strValueOf, params, this) { // from class: X.0Zhe
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strValueOf, this, "client_push_game", params);
                Intrinsics.checkNotNullParameter(strValueOf, "token");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(this, "callback");
            }
        });
        if (!((Boolean) pairLIZ.getFirst()).booleanValue()) {
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("code", GeckoXAdapter.INVALID_BUCKET_ID).putOpt("message", pairLIZ.getSecond());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPutOpt, "putOpt(...)");
            callback.onComplete(jSONObjectPutOpt);
        }
    }
}
