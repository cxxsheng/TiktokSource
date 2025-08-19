package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* renamed from: X.0HW1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HW1 {
    public static final Gson LIZ = new Gson();

    public static String LIZIZ(Object obj) {
        try {
            return LIZ.toJson(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.GsonUtils", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static Object LIZ(Class cls, String str) {
        try {
            return LIZ.fromJson(str, cls);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.GsonUtils", "f", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
