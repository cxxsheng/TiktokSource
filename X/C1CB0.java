package X;

import com.bytedance.minigame.merge.appbase.json.Constraints;
import com.bytedance.minigame.merge.appbase.json.JsonFieldConstraint;
import com.bytedance.minigame.merge.appbase.json.JsonFieldUtils;
import org.json.JSONObject;

/* renamed from: X.1CB0, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CB0 {
    public final C2230341CAz LIZ;

    public C1CB0(JSONObject jSONObject) {
        C2230341CAz c2230341CAz = new C2230341CAz();
        this.LIZ = c2230341CAz;
        Class cls = Integer.TYPE;
        c2230341CAz.LIZ = ((Integer) JsonFieldUtils.opt(jSONObject, true, "top", cls, Integer.valueOf(c2230341CAz.LIZ), Constraints.DIMENSION_RX)).intValue();
        c2230341CAz.LIZIZ = ((Integer) JsonFieldUtils.opt(jSONObject, true, "left", cls, Integer.valueOf(c2230341CAz.LIZIZ), Constraints.DIMENSION_RX)).intValue();
        c2230341CAz.LIZJ = ((Integer) JsonFieldUtils.opt(jSONObject, true, "width", cls, Integer.valueOf(c2230341CAz.LIZJ), Constraints.DIMENSION_RX)).intValue();
        c2230341CAz.LIZLLL = ((Integer) JsonFieldUtils.opt(jSONObject, true, "height", cls, Integer.valueOf(c2230341CAz.LIZLLL), Constraints.DIMENSION_RX)).intValue();
        c2230341CAz.LJ = ((Integer) JsonFieldUtils.opt(jSONObject, true, "zIndex", cls, Integer.valueOf(c2230341CAz.LJ), new JsonFieldConstraint[0])).intValue();
        c2230341CAz.LJFF = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "fixed", Boolean.TYPE, Boolean.valueOf(c2230341CAz.LJFF), new JsonFieldConstraint[0])).booleanValue();
        c2230341CAz.LJI = JsonFieldUtils.has(jSONObject, true, "zIndex");
        c2230341CAz.LJII = JsonFieldUtils.has(jSONObject, true, "fixed");
    }
}
