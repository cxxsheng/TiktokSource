package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0W95, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W95 {
    public final Map<String, C0W94> LIZ = new HashMap();

    public static List<C0W94> LIZ(int i, String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (i != 0) {
                if (i == 1) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!next.equals("bdwk_create")) {
                            arrayList.add(new C0W94(next, jSONObject.optString(next)));
                        }
                    }
                }
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bdwk_create");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        arrayList.add(new C0W94(next2, jSONObjectOptJSONObject.optString(next2)));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.addr.AddressParam", "papar", "java/lang/Exception", ProfileManager.VERSION);
            C0H2Q.LIZ("AddressParam");
        }
        return arrayList;
    }
}
