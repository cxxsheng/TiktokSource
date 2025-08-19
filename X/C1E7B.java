package X;

import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.utils.screenAdapt.DisplayMetricsInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E7B, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E7B {
    public static final SparseArray<DisplayMetricsInfo> LIZ = new SparseArray<>();

    public static DisplayMetrics LIZ(Resources resources) throws IllegalAccessException, IllegalArgumentException {
        Field field;
        if (resources == null) {
            return null;
        }
        C1E79 c1e79 = C1E79.LJIJJ;
        if (c1e79.LJIILL && (field = c1e79.LJIILLIIL) != null) {
            try {
                Object obj = field.get(resources);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.util.DisplayMetrics");
                return (DisplayMetrics) obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.ut.scr4.aut56", "gmet2omiu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static void LIZJ(DisplayMetrics displayMetrics, float f, int i, float f2, float f3) {
        C1E79 c1e79 = C1E79.LJIJJ;
        c1e79.LIZJ.getClass();
        displayMetrics.density = f;
        displayMetrics.densityDpi = i;
        c1e79.LIZJ.getClass();
        displayMetrics.scaledDensity = f2;
        int i2 = C1E7G.LIZ[c1e79.LIZJ.LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 4) {
                    displayMetrics.xdpi = f3;
                    return;
                }
                return;
            }
            displayMetrics.xdpi = f3 * 25.4f;
            return;
        }
        displayMetrics.xdpi = f3 * 72.0f;
    }

    public static void LIZIZ(Activity activity, float f, int i, float f2, float f3) {
        DisplayMetrics displayMetrics;
        DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics2, "getDisplayMetrics(...)");
        LIZJ(displayMetrics2, f, i, f2, f3);
        C1E79 c1e79 = C1E79.LJIJJ;
        Application application = c1e79.LIZ;
        Resources resources = null;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mApplication");
        } else {
            Resources resources2 = application.getResources();
            if (resources2 != null && (displayMetrics = resources2.getDisplayMetrics()) != null) {
                LIZJ(displayMetrics, f, i, f2, f3);
            }
        }
        DisplayMetrics displayMetrics3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        if (displayMetrics3 != null) {
            LIZJ(displayMetrics3, f, i, f2, f3);
        }
        DisplayMetrics displayMetricsLIZ = LIZ(activity.getResources());
        Application application2 = c1e79.LIZ;
        if (application2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mApplication");
        } else {
            resources = application2.getResources();
        }
        DisplayMetrics displayMetricsLIZ2 = LIZ(resources);
        if (displayMetricsLIZ != null) {
            LIZJ(displayMetricsLIZ, f, i, f2, f3);
        }
        if (displayMetricsLIZ2 != null) {
            LIZJ(displayMetricsLIZ2, f, i, f2, f3);
        }
    }
}
