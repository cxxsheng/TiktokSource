package X;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* renamed from: X.0H7U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7U {
    public static volatile String LIZ;
    public static volatile String LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;

    public static List LIZ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(234822739);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public static void LIZIZ(Context context) {
        if (!LIZJ) {
            synchronized (C0H7U.class) {
                if (!LIZJ) {
                    String packageName = context.getPackageName();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(packageName);
                    sb.append(":push");
                    LIZ = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(packageName);
                    sb2.append(":pushservice");
                    LIZIZ = StringBuilderCache.release(sb2);
                    LIZJ = true;
                }
            }
        }
    }

    public static boolean LIZLLL(Context context) {
        if (!LIZLLL && !LJ) {
            synchronized (C0H7U.class) {
                if (!LIZLLL && !LJ) {
                    LIZJ(context);
                }
                LIZLLL = true;
            }
        }
        return LJ;
    }

    public static void LIZJ(Context context) {
        try {
            List<ActivityManager.RunningAppProcessInfo> listLIZ = LIZ((ActivityManager) context.getSystemService("activity"));
            LIZIZ(context);
            if (listLIZ != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listLIZ) {
                    if (runningAppProcessInfo != null && !TextUtils.isEmpty(runningAppProcessInfo.processName) && (TextUtils.equals(runningAppProcessInfo.processName, LIZ) || TextUtils.equals(runningAppProcessInfo.processName, LIZIZ))) {
                        LJ = true;
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.im.dow5.pus18", "inrun1staloc4", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
