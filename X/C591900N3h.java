package X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0N3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591900N3h {
    public static final C591900N3h LIZ = new C591900N3h();
    public static final C591960N3n LIZIZ = C591960N3n.LIZIZ;
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public static Object LIZLLL;
    public static Method LJ;

    public static boolean LIZ(Context context) {
        ActivityManager activityManager;
        ConfigurationInfo deviceConfigurationInfo;
        boolean z = false;
        try {
            Object systemService = context.getSystemService("activity");
            if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null && (deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo()) != null && deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                z = true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.uti.ecl2", "ises3sup1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return z;
        }
    }
}
