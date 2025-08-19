package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.List;

/* renamed from: X.0Htg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459730Htg {
    public static Object LIZ;

    public static void LIZ(Class cls) {
        try {
            Field declaredField = cls.getDeclaredField("mBoundApplication");
            declaredField.setAccessible(true);
            Object obj = LIZ;
            if (obj != null) {
                Object obj2 = declaredField.get(obj);
                Field declaredField2 = obj2.getClass().getDeclaredField("providers");
                declaredField2.setAccessible(true);
                declaredField2.set(obj2, null);
                cls.getDeclaredMethod("installContentProviders", Context.class, List.class).setAccessible(true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.fas.hoo6", "hoins2con2pro8", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("HookContentProviderUtil", th, "hookInstallContentProvider failed:", new Object[0]);
        }
    }
}
