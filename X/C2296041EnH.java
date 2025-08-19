package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EnH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296041EnH {
    public static final /* synthetic */ int LIZ = 0;

    public static DisplayMetrics LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static int LIZLLL(Context context) {
        if (context == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        defaultDisplay.getRealSize(new Point());
        defaultDisplay.getMetrics(displayMetrics);
        return ScreenUtils.getScreenHeight(context);
    }

    public static float LJ(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize;
        if (context == null) {
            return 0.0f;
        }
        DisplayMetrics displayMetricsLIZJ = LIZJ(context);
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        return dimensionPixelSize / displayMetricsLIZJ.density;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0262 A[PHI: r3 r11
      0x0262: PHI (r3v24 int) = (r3v23 int), (r3v26 int), (r3v30 int), (r3v29 int) binds: [B:118:0x025c, B:120:0x0260, B:103:0x022c, B:50:0x014b] A[DONT_GENERATE, DONT_INLINE]
      0x0262: PHI (r11v14 com.bytedance.android.blender.base.core.util.NavigationBarType) = 
      (r11v13 com.bytedance.android.blender.base.core.util.NavigationBarType)
      (r11v17 com.bytedance.android.blender.base.core.util.NavigationBarType)
      (r11v22 com.bytedance.android.blender.base.core.util.NavigationBarType)
      (r11v25 com.bytedance.android.blender.base.core.util.NavigationBarType)
     binds: [B:118:0x025c, B:120:0x0260, B:103:0x022c, B:50:0x014b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LIZIZ(android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2296041EnH.LIZIZ(android.content.Context):float");
    }

    public static int LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((f * LIZJ(context).density) + 0.5f);
    }
}
