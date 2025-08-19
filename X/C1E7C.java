package X;

import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.window.base.shop.screenAdapt.WindowDisplayMetricsInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E7C, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E7C {
    public static final SparseArray<WindowDisplayMetricsInfo> LIZ = new SparseArray<>();

    public static DisplayMetrics LIZ(Resources resources) throws IllegalAccessException, IllegalArgumentException {
        Field field;
        if (resources == null) {
            return null;
        }
        C1E78 c1e78 = C1E78.LJIJJ;
        if (c1e78.LJIILL && (field = c1e78.LJIILLIIL) != null) {
            try {
                Object obj = field.get(resources);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.util.DisplayMetrics");
                return (DisplayMetrics) obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sho1.scr4.WindowAutoSize", "gmet2omiu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static void LIZJ(DisplayMetrics displayMetrics, float f, int i, float f2, float f3) {
        C1E78 c1e78 = C1E78.LJIJJ;
        c1e78.LIZJ.getClass();
        displayMetrics.density = f;
        displayMetrics.densityDpi = i;
        c1e78.LIZJ.getClass();
        displayMetrics.scaledDensity = f2;
        int i2 = C1E7F.LIZ[c1e78.LIZJ.LIZ.ordinal()];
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
        DisplayMetrics displayMetrics2 = PluginResourcesKt.pluginResources(activity).getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics2, "getDisplayMetrics(...)");
        LIZJ(displayMetrics2, f, i, f2, f3);
        C1E78 c1e78 = C1E78.LJIJJ;
        Application application = c1e78.LIZ;
        Resources resourcesPluginResources = null;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mApplication");
        } else {
            Resources resourcesPluginResources2 = PluginResourcesKt.pluginResources(application);
            if (resourcesPluginResources2 != null && (displayMetrics = resourcesPluginResources2.getDisplayMetrics()) != null) {
                LIZJ(displayMetrics, f, i, f2, f3);
            }
        }
        DisplayMetrics displayMetrics3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        if (displayMetrics3 != null) {
            LIZJ(displayMetrics3, f, i, f2, f3);
        }
        DisplayMetrics displayMetricsLIZ = LIZ(PluginResourcesKt.pluginResources(activity));
        Application application2 = c1e78.LIZ;
        if (application2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mApplication");
        } else {
            resourcesPluginResources = PluginResourcesKt.pluginResources(application2);
        }
        DisplayMetrics displayMetricsLIZ2 = LIZ(resourcesPluginResources);
        if (displayMetricsLIZ != null) {
            LIZJ(displayMetricsLIZ, f, i, f2, f3);
        }
        if (displayMetricsLIZ2 != null) {
            LIZJ(displayMetricsLIZ2, f, i, f2, f3);
        }
    }
}
