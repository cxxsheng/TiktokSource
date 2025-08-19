package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C625202Pf {
    public static final void LIZ(String key, Object value, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            jSONObject.put(key, value);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.int132", "se", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("InteractLogUtils", e);
        }
    }
}
