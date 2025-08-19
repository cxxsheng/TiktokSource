package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IJA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJA {
    public static int LIZ;

    public static int LIZ(Context context) throws Resources.NotFoundException {
        int i = LIZ;
        if (i != 0) {
            return i;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
        LIZ = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static void LIZIZ(Activity activity, String str) {
        if (activity != null) {
            Window window = activity.getWindow();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        if (Intrinsics.areEqual("light", str)) {
            if (activity != null) {
                C0HJL.LIZLLL(activity.getWindow());
            }
        } else {
            if (!Intrinsics.areEqual("dark", str)) {
                return;
            }
            C0HJL.LJ(activity.getWindow(), Boolean.TRUE);
        }
    }
}
