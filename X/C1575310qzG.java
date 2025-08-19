package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ad.sheo.JSBHandler;
import com.bytedance.android.ad.sheo.JSBResult;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1575310qzG implements JSBHandler {
    public final LokiComponentContextHolder LIZ;

    public C1575310qzG(LokiComponentContextHolder contextHolder) {
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        this.LIZ = contextHolder;
    }

    public static void LIZ(LokiComponentContextHolder lokiComponentContextHolder, String str, Map map) {
        String str2 = str;
        if (str2 == null) {
            str2 = "";
        }
        C1519230pWo.LIZ(16, "bridge_process", str2, lokiComponentContextHolder.LJ.LJI(), null, map);
    }

    @Override // com.bytedance.android.ad.sheo.JSBHandler
    public final void handleJSB(final String name, JSONObject jSONObject, final JSBResult callback) {
        final JSONObject jSONObject2 = jSONObject;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1565530qjU interfaceC1565530qjU = new InterfaceC1565530qjU() { // from class: X.0qzH
            @Override // X.InterfaceC1565530qjU
            public final void onComplete(JSONObject data) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                Intrinsics.checkNotNullParameter(data, "data");
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bridge call success, method name: ");
                sb.append(name);
                sb.append(", params: ");
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                LokiLogger.LIZ("DefaultSheoJSBHandler", StringBuilderCache.release(sb));
                C1575310qzG.LIZ(this.LIZ.LIZ, name, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "sheo"), TuplesKt.to("state", "execute success"), TuplesKt.to("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data))));
                callback.onResult(data);
            }

            @Override // X.InterfaceC1565530qjU
            public final void onError(int i, String message) throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                Intrinsics.checkNotNullParameter(message, "message");
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bridge call fail, method name: ");
                sb.append(name);
                sb.append(", params: ");
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                LokiLogger.LIZ("DefaultSheoJSBHandler", StringBuilderCache.release(sb));
                C1575310qzG.LIZ(this.LIZ.LIZ, name, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "sheo"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", message)));
                JSBResult jSBResult = callback;
                this.LIZ.getClass();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("msg", message);
                jSBResult.onResult(jSONObject4);
            }

            @Override // X.InterfaceC1565530qjU
            public final void onError(int i, String message, JSONObject data) throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(data, "data");
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bridge call fail, method name: ");
                sb.append(name);
                sb.append(", params: ");
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                LokiLogger.LIZ("DefaultSheoJSBHandler", StringBuilderCache.release(sb));
                C1575310qzG.LIZ(this.LIZ.LIZ, name, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "sheo"), TuplesKt.to("state", "execute error"), TuplesKt.to("msg", message)));
                JSBResult jSBResult = callback;
                this.LIZ.getClass();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("msg", message);
                jSBResult.onResult(jSONObject4);
            }
        };
        ALambdaS113S1200000_31 aLambdaS113S1200000_31 = new ALambdaS113S1200000_31(this, name, callback, 3);
        InterfaceC1519450pXA interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class);
        if (interfaceC1519450pXA != null) {
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            interfaceC1519450pXA.LIZJ(name, jSONObject2, this.LIZ, interfaceC1565530qjU, aLambdaS113S1200000_31);
        }
    }
}
