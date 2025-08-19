package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2058707vC {
    public static final void LIZ(String key, Object value, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            jSONObject.put(key, value);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.act38.dee17", "pusaf2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
