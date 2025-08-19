package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* renamed from: X.0ZN9, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZN9 {
    public static C0ZN8 LIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            C0ZN8 c0zn8 = new C0ZN8();
            if (jSONObject.get("crop_x") != null) {
                c0zn8.LJIIIZ(JSONObjectProtectorUtils.getInt(jSONObject, "crop_x"));
                if (jSONObject.get("crop_y") != null) {
                    c0zn8.LJIIJ(JSONObjectProtectorUtils.getInt(jSONObject, "crop_y"));
                    if (jSONObject.get("crop_w") != null) {
                        c0zn8.LJIIIIZZ(JSONObjectProtectorUtils.getInt(jSONObject, "crop_w"));
                        if (jSONObject.get("crop_h") != null) {
                            c0zn8.LJII(JSONObjectProtectorUtils.getInt(jSONObject, "crop_h"));
                            if (jSONObject.get("stride_w") != null) {
                                c0zn8.LJIIL(JSONObjectProtectorUtils.getInt(jSONObject, "stride_w"));
                                if (jSONObject.get("stride_h") != null) {
                                    c0zn8.LJIIJJI(JSONObjectProtectorUtils.getInt(jSONObject, "stride_h"));
                                    return c0zn8;
                                }
                                return null;
                            }
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
