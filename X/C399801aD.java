package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.01aD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C399801aD {
    public static List<Object> LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (jSONObject.optInt("wrapper_type_description", -1) != 1) {
            arrayList.add(jSONObject);
            return arrayList;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("wrapper_array_data");
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                arrayList.add(jSONArrayOptJSONArray.get(i));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.uti.BatchLogWrapUtils", "stripData", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }
}
