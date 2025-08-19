package X;

import android.R;
import android.content.Context;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;

/* renamed from: X.0XKR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKR {
    public static int LIZIZ(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    public static int LIZJ(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    public static int LIZLLL(Context context) {
        if (LIZJ(context) != LIZIZ(context)) {
            int i = Settings.Secure.getInt(context.getContentResolver(), "navigation_gesture_on", 0);
            int i2 = Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0);
            if (i == 0 && i2 == 0) {
                return LIZJ(context) - LIZIZ(context);
            }
        }
        return 0;
    }

    public static void LIZ(Fragment fragment) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (fragment.getActivity() != null && fragment.getActivity().getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragment.getActivity().getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragment.getActivity().getWindow()), R.id.content)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getY() == 0.0f && fragment.getView() != null) {
            fragment.getView().setPadding(0, StatusBarUtil.getStatusBarHeight(), 0, 0);
        }
    }
}
