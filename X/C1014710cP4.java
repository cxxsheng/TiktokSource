package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014710cP4 {
    public static String LIZ(AbstractC1015100cPh trackParams, String path) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(path, "path");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"."}, false, 0, 6, (Object) null);
        Object obj = trackParams.get((String) listSplit$default.get(0));
        if (obj == null) {
            return null;
        }
        String jsonString = obj.toString();
        List keys = CollectionsKt___CollectionsKt.drop(listSplit$default, 1);
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(keys, "keys");
        Object objLIZ = C1014680cP1.LIZ(jsonString);
        if (objLIZ != null) {
            Iterator it = keys.iterator();
            while (true) {
                if (it.hasNext()) {
                    String str = (String) it.next();
                    if (!(objLIZ instanceof JSONObject) || (jSONObject = (JSONObject) objLIZ) == null || (objLIZ = jSONObject.opt(str)) == null) {
                        break;
                    }
                } else if (objLIZ instanceof String) {
                    return (String) objLIZ;
                }
            }
        }
        return null;
    }

    public static JSONObject LIZIZ(JSONObject jsonObj, List keys, Object value, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(value, "value");
        String str = (String) keys.get(0);
        if (keys.size() == 1) {
            if (!z && jsonObj.has(str) && jsonObj.get(str) != null && jsonObj.get(str).toString().length() != 0) {
                return null;
            }
            jsonObj.put(str, value);
            return jsonObj;
        }
        if (jsonObj.has(str)) {
            try {
                JSONObject jSONObjectLIZIZ = LIZIZ(new JSONObject(jsonObj.get(str).toString()), CollectionsKt___CollectionsKt.drop(keys, 1), value, z);
                if (jSONObjectLIZIZ == null) {
                    return null;
                }
                jsonObj.put(str, jSONObjectLIZIZ);
                return jsonObj;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.mob.saa1.saa13", "ujob", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
