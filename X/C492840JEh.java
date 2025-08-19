package X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492840JEh {
    public static int LIZ = 0;
    public static int LIZIZ = 0;
    public static float LIZJ = -1.0f;

    public static int LIZIZ(Context context) {
        if (LIZIZ == 0 || LIZ == 0) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                LIZIZ = displayMetrics.widthPixels;
                LIZ = displayMetrics.heightPixels;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.ut.DensityUtil", "gscrhe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (ResUtils.getResources().getConfiguration().orientation == 1) {
            int i = LIZIZ;
            int i2 = LIZ;
            if (i <= i2) {
                return i2;
            }
            return i;
        }
        int i3 = LIZIZ;
        int i4 = LIZ;
        if (i3 >= i4) {
            return i4;
        }
        return i3;
    }

    public static int LIZ(Context context, float f) {
        float f2 = LIZJ;
        if (f2 < 0.0f) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                f2 = displayMetrics.density;
                LIZJ = f2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.ut.DensityUtil", "getScreenDensity", "java/lang/Exception", ProfileManager.VERSION);
                f2 = 2.0f;
            }
        }
        return (int) ((f * f2) + 0.5f);
    }
}
