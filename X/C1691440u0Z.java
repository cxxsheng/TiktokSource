package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u0Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691440u0Z {
    public static final void LIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        PlayletCenterSourceHolder.INSTANCE.getClass();
        HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
        if (mapLIZIZ != null) {
            for (Map.Entry entry : mapLIZIZ.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (!jSONObject.has(str)) {
                    jSONObject.put(str, value);
                }
            }
        }
    }

    public static final void LIZIZ(JSONObject jSONObject, Aweme aweme) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        for (Map.Entry<String, String> entry : C1694610u5g.LIZIZ.LJIILL(aweme).entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!jSONObject.has(key)) {
                jSONObject.put(key, value);
            }
        }
    }
}
