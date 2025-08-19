package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20881316gi {
    public static void LIZ(JSONObject json, String key, float f) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            json.put(key, f);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.mon.bas14", "a", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZIZ("BaseMonitor", "", th);
        }
    }

    public static void LIZIZ(JSONObject json, String key, int i) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            json.put(key, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.mon.bas14", "a", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZIZ("BaseMonitor", "", th);
        }
    }

    public static void LIZJ(JSONObject json, String key, long j) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            json.put(key, j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.mon.bas14", "a", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZIZ("BaseMonitor", "", th);
        }
    }

    public static void LIZLLL(JSONObject json, String key, String str) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            json.put(key, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.mon.bas14", "a", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZIZ("BaseMonitor", "", th);
        }
    }

    public static void LJ(JSONObject json, String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            json.put(key, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.mon.bas14", "a", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZIZ("BaseMonitor", "", th);
        }
    }

    public static void LJFF(JSONObject json, String key, boolean z) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            json.put(key, z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.mon.bas14", "a", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZIZ("BaseMonitor", "", th);
        }
    }
}
