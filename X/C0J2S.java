package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0J2S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J2S {
    public static <T> T LIZ(Class<?> cls, Class<T> cls2, Class<?> cls3, Object obj) {
        if (cls == null) {
            return null;
        }
        try {
            Object objNewInstance = cls.getDeclaredConstructor(cls3).newInstance(obj);
            if (cls2.isInstance(objNewInstance)) {
                return cls2.cast(objNewInstance);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.uti.ReflexUtil", "tryNewImpl", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.d("ReflexUtil", "tryNewImpl Exception", th);
        }
        return null;
    }
}
