package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0HbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C448340HbJ {
    public final boolean LIZ;
    public final int LIZIZ;

    public C448340HbJ() {
    }

    public C448340HbJ(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.LIZ = jSONObject.optBoolean("enable_harmony_os4_importance_category", false);
            this.LIZIZ = jSONObject.optInt("harmony_os4_importance_category_intercept_strategy", 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.no.NotificationSettings", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
