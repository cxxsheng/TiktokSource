package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.01iR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C450801iR {
    public static Map<String, String> LIZ(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.presistence.con23.ExtraConverter", "revertTopicType", "java/lang/Exception", ProfileManager.VERSION);
        }
        return map;
    }
}
