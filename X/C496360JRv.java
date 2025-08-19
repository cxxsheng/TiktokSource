package X;

import O.O;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.util.IllegalColorException;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0JRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496360JRv {
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static int LJIIIZ() {
        if (LocaleManager.getInst().isRTL()) {
            return R.anim.minigame_microapp_i_slide_in_left_rtl;
        }
        return R.anim.minigame_microapp_i_slide_in_right;
    }

    public static int LJIIJ() {
        if (LocaleManager.getInst().isRTL()) {
            return R.anim.minigame_microapp_i_slide_out_left_rtl;
        }
        return R.anim.minigame_microapp_i_slide_out_right;
    }

    public static float LIZIZ(float f) {
        return (f * ResUtils.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float LIZJ(float f) {
        return (f * ResUtils.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static String LJIIJJI(int i) {
        if (HostAppInfoUtil.getHostApplication() == null) {
            return "";
        }
        return ResUtils.getString(i);
    }

    public static int LJIILLIIL(float f) {
        return (int) ((f / ResUtils.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static CharSequence LJIJJLI(int i) {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (hostApplication == null) {
            return "";
        }
        return hostApplication.getText(i);
    }

    public static final int LJFF(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = ResUtils.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static final int LJII(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = ResUtils.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    public static boolean LJIILIIL(int i) {
        if ((C19837212ch.LIZ() && i == 120) || i <= 100) {
            return false;
        }
        return true;
    }

    public static int LJIILJJIL(String str) throws IllegalColorException {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.UIUtils", "pacol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            throw new IllegalColorException(O.C("illegal color ", str));
        }
    }

    public static void LIZ(C2230331CAy c2230331CAy) {
        if (c2230331CAy != null && c2230331CAy.getParent() != null) {
            ViewParent parent = c2230331CAy.getParent();
            if (!(parent instanceof ViewGroup)) {
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c2230331CAy);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.UIUtils", "detachFromParent", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "UIUtils", e.getStackTrace());
            }
        }
    }

    public static int LIZLLL(Activity activity) {
        int iLJI = LJI(activity);
        int iLJFF = LJFF(activity);
        if (ResUtils.getResources().getConfiguration().orientation == 1 && DevicesUtil.tryCheckNotchInScreenInTop(activity) == DevicesUtil.NotchResult.RET_TRUE) {
            iLJFF += DevicesUtil.getStatusBarHeight(activity);
        }
        return iLJI - iLJFF;
    }

    public static int LJ(Context context) {
        WindowManager windowManager;
        if (LIZIZ < 0 && (windowManager = (WindowManager) context.getSystemService("window")) != null) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            LIZ = point.x;
            LIZIZ = point.y;
        }
        return LIZIZ;
    }

    public static int LJI(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        int i = 0;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
            i = displayMetrics.heightPixels;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.UIUtils", "getScreenHeightWithNavBar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }

    public static int LJIIIIZZ(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        int i = 0;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
            i = displayMetrics.widthPixels;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.UIUtils", "getScreenWidthWithNavBar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }

    public static void LJIIZILJ(View view) {
        if (view == null) {
            return;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.UIUtils", "removeParentView", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.d("UIUtils", e);
        }
    }

    public static int LJIIL(Context context, boolean z) {
        float statusBarHeight;
        float fLIZIZ;
        int iLIZIZ = (int) LIZIZ(44.0f);
        if (z) {
            statusBarHeight = 0;
            fLIZIZ = LIZIZ(14.0f);
        } else {
            statusBarHeight = DevicesUtil.getStatusBarHeight(context);
            fLIZIZ = LIZIZ(0.0f);
        }
        return iLIZIZ + ((int) (statusBarHeight + fLIZIZ));
    }

    public static final void LJIJJ(View view, int i) {
        if (view != null && view.getVisibility() != i) {
            if (i == 0 || i == 8 || i == 4) {
                view.setVisibility(i);
            }
        }
    }

    public static int LJIILL(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.UIUtils", "pacol", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("UIUtils", O.C("illegal color ", str), e);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
    }

    public static String LJIJ(String str, String str2) {
        if (str == null) {
            return str2;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder("#");
        if (length == 7) {
            if (str.charAt(0) == '#') {
                return str;
            }
        } else if (length == 9) {
            if (str.charAt(0) == '#') {
                sb.append(str.substring(7, 9));
                sb.append(str.substring(1, 7));
                return sb.toString();
            }
        } else if ((length == 4 || length == 5) && str.charAt(0) == '#') {
            if (length == 5) {
                sb.append(str.charAt(4));
                sb.append(str.charAt(4));
            }
            sb.append(str.charAt(1));
            sb.append(str.charAt(1));
            sb.append(str.charAt(2));
            sb.append(str.charAt(2));
            sb.append(str.charAt(3));
            sb.append(str.charAt(3));
            return sb.toString();
        }
        return str2;
    }

    public static void LJIJI(int i, Activity activity, BdpAppContext bdpAppContext) {
        if (((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, i);
    }
}
