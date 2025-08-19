package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0frm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147830frm {
    public static C1147830frm LIZ(JSONObject jSONObject) {
        C1147830frm c1147830frm = new C1147830frm();
        jSONObject.optString("invite_code");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("income_info_list");
        if (jSONArrayOptJSONArray == null) {
            return c1147830frm;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i);
                Object obj = new Object() { // from class: X.0frn
                };
                new C1144150flq();
                jSONObject2.optInt("amount");
                LuckyCatUtils.LIZ(jSONObject2.optString("key"));
                jSONObject2.optString("text");
                jSONObject2.optString("url");
                arrayList.add(obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.api.mo.UserInfoModel", "ext", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return c1147830frm;
    }
}
