package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Bzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227351Bzm {
    public final long LIZ;
    public C2227361Bzn LIZIZ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger_type", this.LIZ);
        C2227361Bzn c2227361Bzn = this.LIZIZ;
        if (c2227361Bzn != null) {
            JSONObject jSONObject2 = new JSONObject();
            Object obj = c2227361Bzn.LIZ;
            if (obj != null) {
                jSONObject2.put("guidance_type", obj);
            }
            Object obj2 = c2227361Bzn.LIZIZ;
            if (obj2 != null) {
                jSONObject2.put("name", obj2);
            }
            Object obj3 = c2227361Bzn.LIZJ;
            if (obj3 != null) {
                jSONObject2.put("condition_name", obj3);
            }
            Long l = c2227361Bzn.LIZLLL;
            if (l != null) {
                jSONObject2.put("click_action", l.longValue());
            }
            Object obj4 = c2227361Bzn.LJ;
            if (obj4 != null) {
                jSONObject2.put("extra_data", obj4);
            }
            Object obj5 = c2227361Bzn.LJFF;
            if (obj5 != null) {
                jSONObject2.put("click_position", obj5);
            }
            Object obj6 = c2227361Bzn.LJI;
            if (obj6 != null) {
                jSONObject2.put("image_url", obj6);
            }
            Object obj7 = c2227361Bzn.LJII;
            if (obj7 != null) {
                jSONObject2.put(MiPushMessage.KEY_TITLE, obj7);
            }
            Object obj8 = c2227361Bzn.LJIIIIZZ;
            if (obj8 != null) {
                jSONObject2.put("sub_title", obj8);
            }
            List<C2226701Byj> list = c2227361Bzn.LJIIIZ;
            if (list != null) {
                JSONArray jSONArray = new JSONArray();
                for (C2226701Byj c2226701Byj : list) {
                    c2226701Byj.getClass();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("item", c2226701Byj.LIZ);
                    jSONObject3.put("status", c2226701Byj.LIZIZ);
                    jSONArray.put(jSONObject3);
                }
                jSONObject2.put("check_status", jSONArray);
            }
            Long l2 = c2227361Bzn.LJIIJ;
            if (l2 != null) {
                jSONObject2.put("show_duration", l2.longValue());
            }
            jSONObject.put("window_info", jSONObject2);
        }
        return jSONObject;
    }

    public C2227351Bzm(long j) {
        this.LIZ = j;
    }
}
