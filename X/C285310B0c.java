package X;

import com.bytedance.android.livesdk.log.Mob;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0B0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285310B0c {
    public final Mob.Extra LIZ = Mob.Extra.obtain();

    public final Map<String, String> LIZJ() {
        Map<String, String> map = this.LIZ.map();
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final void LIZIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ.putAll(map);
    }

    public final void LIZ(Map<String, String> adExtra) {
        Intrinsics.checkNotNullParameter(adExtra, "adExtra");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((LinkedHashMap) adExtra).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        this.LIZ.putAdExtra(jSONObject);
    }
}
