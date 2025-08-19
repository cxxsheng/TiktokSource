package X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JTW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JTW {
    public static int LIZ = -1;
    public static float LIZIZ = -1.0f;

    public static int LIZ(Context context, float f) {
        if (context == null) {
            return 0;
        }
        float f2 = LIZIZ;
        if (f2 < 0.0f) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                f2 = displayMetrics.density;
                LIZIZ = f2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.uti.DensityUtil", "getScreenDensity", "java/lang/Exception", ProfileManager.VERSION);
                f2 = 2.0f;
            }
        }
        return (int) ((f * f2) + 0.5f);
    }
}
