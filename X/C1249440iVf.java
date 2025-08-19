package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("app_attach_cost_opt_ab")
/* renamed from: X.0iVf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249440iVf {
    public static volatile boolean LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static boolean LIZLLL;

    static {
        new C1249440iVf();
        LIZJ = 2;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (!LIZ) {
            Context applicationContext = ApplicationHolder.getApplication().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            LIZ(applicationContext);
        }
        int i = LIZIZ;
        if ((i & 1) > 0 && (i & 8) > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZLLL() {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "sp_app_attach_cost_opt", 0).edit();
            int intValue = ABManager.getInstance().getIntValue(true, "app_attach_cost_opt_ab", 31744, 0);
            editorEdit.putInt("config", intValue);
            if ((intValue & 1) > 0) {
                int iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(2, "helios_fast_skip_opt", "com/ss/android/ugc/aweme/experiment/HeliosFastSkipOpt", "default");
                editorEdit.putInt("helios_fast_skip", iLIZJ).putBoolean("helios_app_info_skip", C385001Uv.LJ("ab_repo_cold_boot").LIZ("helios_application_info_opt", "com/ss/android/ugc/aweme/experiment/HeliosApplicationInfoOpt", "default", false));
            }
            editorEdit.commit();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.AppAttachCostOptAB", "u", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(context);
        if ((LIZIZ & 1) > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ(Context context) {
        if (!LIZ) {
            synchronized (C1249440iVf.class) {
                if (!LIZ) {
                    try {
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "sp_app_attach_cost_opt", 0);
                        LIZIZ = sharedPreferences.getInt("config", 0);
                        LIZJ = sharedPreferences.getInt("helios_fast_skip", 2);
                        LIZLLL = sharedPreferences.getBoolean("helios_app_info_skip", false);
                    } finally {
                        try {
                            LIZ = true;
                        } catch (Throwable th) {
                        }
                    }
                    LIZ = true;
                }
            }
        }
    }
}
