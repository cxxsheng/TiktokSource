package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01Zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C397001Zl {
    public static final String LIZ(Object obj) {
        String json = null;
        if (obj == null) {
            return null;
        }
        try {
            json = new Gson().toJson(obj);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.med.ext5.jso20", "tjstrbgs", "java/lang/Exception", ProfileManager.VERSION);
            return json;
        }
    }

    public static final HashMap<String, String> LIZIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }
}
