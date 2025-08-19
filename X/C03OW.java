package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03OW, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03OW {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(String name, JSONObject jsonObject) {
        boolean z;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(name, "name");
        JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject(name);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        String strOptString = jsonObject.optString(name);
        if (strOptString != null && strOptString.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return new JSONObject(strOptString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.new81.jso11", "optJSONObject", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
