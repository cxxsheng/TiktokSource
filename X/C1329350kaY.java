package X;

import android.app.Activity;
import com.bytedance.common.utility.DeviceUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329350kaY {
    public static double LIZ = 230.0d;
    public static final int LIZIZ = UnitUtils.dp2px(96.0d);
    public static final int LIZJ = UnitUtils.dp2px(74.0d);
    public static int LIZLLL = -1;
    public static int LJ = -1;
    public static long LJFF = -1;
    public static String LJI;

    public static int LIZ() {
        if (LJ == -1) {
            LJ = UnitUtils.dp2px(LIZ);
        }
        return LJ;
    }

    public static boolean LIZJ(float f) {
        if (Math.abs(f) <= 10.0f) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZLLL == -1) {
            int navigationBarHeight = 0;
            int screenHeight = ScreenUtils.getScreenHeight(activity);
            if (DeviceUtils.hasNavBar(activity)) {
                navigationBarHeight = ScreenUtils.getNavigationBarHeight(activity);
            }
            LIZLLL = (screenHeight - navigationBarHeight) - LIZIZ;
        }
        return LIZLLL;
    }
}
