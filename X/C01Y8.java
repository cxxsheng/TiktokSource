package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.01Y8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Y8 {
    public static final Map<Object, Boolean> LIZ = new ConcurrentHashMap();
    public static final Map<Object, Integer> LIZIZ = new ConcurrentHashMap();
    public static final Map<Object, Long> LIZJ = new ConcurrentHashMap();
    public static final Map<Object, Float> LIZLLL = new ConcurrentHashMap();
    public static final Map<Object, Double> LJ = new ConcurrentHashMap();
    public static final Map<Object, String> LJFF = new ConcurrentHashMap();
    public static final Map<Object, Object> LJI = new ConcurrentHashMap();
    public static final Object LJII = new Object();

    public static boolean LIZ() {
        try {
            C01GA.LIZ.getClass();
            return C01GA.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.abc2", "enaca", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static <T> T LIZIZ(Class cls) {
        ABKey aBKey = (ABKey) cls.getAnnotation(ABKey.class);
        if (aBKey != null) {
            return (T) LIZJ(aBKey.value());
        }
        return null;
    }

    public static boolean LIZLLL(Class cls) {
        ABKey aBKey = (ABKey) cls.getAnnotation(ABKey.class);
        if (aBKey != null) {
            return LJ(aBKey.value());
        }
        return false;
    }

    public static boolean LJFF(Class cls) {
        if (cls.getAnnotation(SettingsKey.class) != null || cls.getAnnotation(NoCache.class) != null) {
            return false;
        }
        return true;
    }

    public static <T> T LIZJ(String str) {
        try {
            Map<String, Object> map = C197000ib.LIZ;
            if (((HashMap) map).containsKey(str)) {
                return (T) ((HashMap) map).get(str);
            }
            Map<String, Object> map2 = C197000ib.LIZIZ;
            if (((HashMap) map2).containsKey(str)) {
                return (T) ((HashMap) map2).get(str);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.per24", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJ(String str) {
        boolean z = C01Y7.LIZ;
        if (C01Y7.LIZ) {
            if (!((HashMap) C197000ib.LIZ).containsKey(str) && !((HashMap) C197000ib.LIZIZ).containsKey(str)) {
                return false;
            }
            return true;
        }
        boolean z2 = C01EU.LIZ;
        if (!C01EU.LIZ) {
            return false;
        }
        return ((HashMap) C197000ib.LIZIZ).containsKey(str);
    }
}
