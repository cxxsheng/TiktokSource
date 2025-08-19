package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0WdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831740WdF {
    public final Map<String, String> LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;

    public final String toString() {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            Map<String, String> map = this.LIZ;
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            jSONObject.put("common_params", new JSONObject(map));
            Map<String, String> map2 = this.LIZIZ;
            Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            jSONObject.put("homepage_params", new JSONObject(map2));
            Map<String, String> map3 = this.LIZJ;
            Intrinsics.checkNotNull(map3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            jSONObject.put("feed_params", new JSONObject(map3));
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.bff.RequestParams", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        Object jSONObject2 = obj;
        if (thM1869exceptionOrNullimpl != null) {
            jSONObject2 = new JSONObject();
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C831740WdF(boolean z) {
        String value;
        Map<String, Map<String, String>> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        if (NearbyLargeFontModeCompat.LIZ()) {
            value = String.valueOf(C831750WdG.LIZ());
        } else {
            value = ProfileManager.VERSION;
        }
        Intrinsics.checkNotNullParameter(value, "value");
        linkedHashMap.put("font_scale", value);
        Map<String, Map<String, String>> map5 = C423101dy.LIZ;
        if (map5 != null && (map4 = map5.get("common_params")) != null) {
            for (Map.Entry<String, String> entry : map4.entrySet()) {
                String key = entry.getKey();
                String value2 = entry.getValue();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value2, "value");
                this.LIZ.put(key, value2);
            }
        }
        Map<String, Map<String, String>> map6 = C423101dy.LIZ;
        if (map6 != null && (map3 = map6.get("homepage_params")) != null) {
            for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                String key2 = entry2.getKey();
                String value3 = entry2.getValue();
                Intrinsics.checkNotNullParameter(key2, "key");
                Intrinsics.checkNotNullParameter(value3, "value");
                this.LIZIZ.put(key2, value3);
            }
        }
        if (z && (map = C423101dy.LIZ) != null && (map2 = map.get("feed_params")) != null) {
            for (Map.Entry<String, String> entry3 : map2.entrySet()) {
                String key3 = entry3.getKey();
                String value4 = entry3.getValue();
                Intrinsics.checkNotNullParameter(key3, "key");
                Intrinsics.checkNotNullParameter(value4, "value");
                this.LIZJ.put(key3, value4);
            }
        }
    }
}
