package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.DBHelper;
import java.lang.reflect.Field;

/* renamed from: X.19ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21658119ii {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static Field LIZLLL;
    public static Object LJ;

    public static boolean LIZ() {
        if (LIZJ) {
            return false;
        }
        if (LJ != null) {
            return true;
        }
        try {
            Field declaredField = LIZLLL;
            if (declaredField == null) {
                declaredField = DBHelper.class.getDeclaredField("mInstance");
                declaredField.setAccessible(true);
                LIZLLL = declaredField;
            }
            Object obj = declaredField.get(null);
            LJ = obj;
            if (obj == null) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.app73", "isdbhelin", "java/lang/Throwable", ProfileManager.VERSION);
            LIZJ = true;
            return false;
        }
    }
}
