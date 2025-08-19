package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* renamed from: X.01e0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C423301e0 {
    public static final Gson LIZ = new Gson();

    public static <T> T LIZ(JsonElement jsonElement, Type type) {
        try {
            return (T) LIZ.fromJson(jsonElement, type);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.ut.GsonUtil", "con1", "java/lang/Throwable", ProfileManager.VERSION);
            jsonElement.toString();
            return null;
        }
    }
}
