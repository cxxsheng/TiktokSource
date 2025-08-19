package X;

import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11O5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11O5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final JSONArray LJIIL;

    public final String LIZ() {
        JSONArray jSONArray = this.LJIIL;
        if (jSONArray != null && jSONArray.length() > 0) {
            String strOptString = jSONArray.optString(0);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        }
        return "";
    }

    public C11O5(JSONObject jSONObject) {
        this.LJIIJ = 1;
        this.LJIIJJI = "";
        this.LIZ = jSONObject.optString("game_id");
        this.LIZIZ = jSONObject.optString("game_name");
        this.LIZJ = jSONObject.optString("user_id");
        this.LIZLLL = jSONObject.optInt(Scene.SCENE_SERVICE);
        this.LJ = jSONObject.optString("anchor_id");
        this.LJFF = jSONObject.optString("room_id");
        this.LJI = jSONObject.optString("video_id");
        this.LJII = jSONObject.optInt("biz_type");
        this.LJIIIIZZ = jSONObject.optString("promote_instance_id");
        this.LJIIIZ = jSONObject.optString("reserve_id");
        this.LJIIJ = jSONObject.optInt("reserve_type", 1);
        String strOptString = jSONObject.optString("reserve_version_num", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.LJIIJJI = strOptString;
        this.LJIIL = jSONObject.optJSONArray("game_package_names");
    }
}
