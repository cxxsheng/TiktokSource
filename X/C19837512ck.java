package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.GlobalProxyLancet;
import com.ss.android.ad.splash.utils.ScreenUtils;
import java.util.List;

/* renamed from: X.12ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19837512ck {
    public static Boolean LIZ;
    public static List<String> LIZIZ;

    public static boolean LIZJ(View view) {
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        if (!view.isAttachedToWindow() || (rootWindowInsets = view.getRootWindowInsets()) == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null || displayCutout.getSafeInsetTop() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String str) {
        String lowerCase = Build.BRAND.toLowerCase();
        if (!TextUtils.isEmpty(lowerCase)) {
            return lowerCase.equals(str);
        }
        return false;
    }

    public static Activity LIZ(View view) {
        while (view != null) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                return null;
            }
        }
        return null;
    }

    public static boolean LJ(View view) {
        Activity activityLIZ = LIZ(view);
        boolean z = false;
        if (activityLIZ == null) {
            return false;
        }
        Window window = activityLIZ.getWindow();
        if ((window.getAttributes().flags & 1024) == 1024) {
            z = true;
        }
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
        if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 4) == 4 && (iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 1024) == 1024) {
            return true;
        }
        return z;
    }

    public static boolean LJFF(View view) {
        Activity activityLIZ = LIZ(view);
        if (activityLIZ != null) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLIZ.getWindow()));
            int i = activityLIZ.getWindow().getAttributes().flags;
            if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 1024) != 0 && (iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 4) == 0 && (i & 1024) == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int LIZIZ(View view) {
        DisplayCutout displayCutout;
        Context context = view.getContext();
        if (context.getResources().getConfiguration().orientation != 1) {
            return 0;
        }
        if (LIZLLL("oppo")) {
            return ScreenUtils.LJ(context);
        }
        if (Build.VERSION.SDK_INT >= 28 && (context instanceof Activity) && view.isAttachedToWindow() && (displayCutout = view.getRootWindowInsets().getDisplayCutout()) != null) {
            return displayCutout.getSafeInsetTop();
        }
        return ScreenUtils.LJ(context);
    }
}
