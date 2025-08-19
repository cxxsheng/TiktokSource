package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03Aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C842703Aw extends AbstractC8145030a {
    public static final C842703Aw c = new C842703Aw();
    public static final String d = "commerce_analysis";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return d;
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) throws JSONException {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Intrinsics.checkNotNullParameter(context, "context");
        C886603Rt<Value> c886603Rt = this.a;
        C842903Ay c842903Ay = C842903Ay.a;
        if (!C842903Ay.d) {
            c842903Ay.LIZIZ();
        } else {
            c842903Ay.getClass();
        }
        JSONObject jSONObject = new JSONObject();
        HashMap<String, C842803Ax> map = C842903Ay.b;
        C842803Ax c842803Ax = map.get("vv_24h");
        if (c842803Ax != null) {
            jSONObject.put("total_vv_24h", c842803Ax.LIZJ);
            jSONObject.put("commerce_vv_24h", c842803Ax.LIZIZ);
            int i = c842803Ax.LIZJ;
            if (i == 0) {
                objValueOf3 = 0;
            } else {
                objValueOf3 = Float.valueOf(c842803Ax.LIZIZ / i);
            }
            jSONObject.put("commerce_ratio_24h", objValueOf3);
        }
        C842803Ax c842803Ax2 = map.get("vv_today");
        if (c842803Ax2 != null) {
            jSONObject.put("total_vv_today", c842803Ax2.LIZJ);
            jSONObject.put("commerce_vv_today", c842803Ax2.LIZIZ);
            int i2 = c842803Ax2.LIZJ;
            if (i2 == 0) {
                objValueOf2 = 0;
            } else {
                objValueOf2 = Float.valueOf(c842803Ax2.LIZIZ / i2);
            }
            jSONObject.put("commerce_ratio_today", objValueOf2);
        }
        C842803Ax c842803Ax3 = map.get("vv_session");
        if (c842803Ax3 != null) {
            jSONObject.put("total_vv_session", c842803Ax3.LIZJ);
            jSONObject.put("commerce_vv_session", c842803Ax3.LIZIZ);
            int i3 = c842803Ax3.LIZJ;
            if (i3 == 0) {
                objValueOf = 0;
            } else {
                objValueOf = Float.valueOf(c842803Ax3.LIZIZ / i3);
            }
            jSONObject.put("commerce_ratio_session", objValueOf);
        }
        c886603Rt.LIZ(jSONObject);
    }
}
