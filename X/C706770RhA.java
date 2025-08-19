package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.lancet.ipc.ScreenInfoToolsLancet;
import com.ss.android.ugc.aweme.utils.RecordCacheType;
import com.ss.android.ugc.aweme.utils.StartRecordProcessCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0RhA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706770RhA {
    public static int LIZ;

    public static int LIZLLL(Display display) {
        if (display == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int LJ(WindowMetrics windowMetrics) {
        if (windowMetrics == null) {
            return 0;
        }
        return windowMetrics.getBounds().height();
    }

    public static int LJIIJJI(Display display) {
        if (display == null) {
            return 0;
        }
        Point point = new Point();
        display.getSize(point);
        return point.x;
    }

    public static int LJIIL(WindowMetrics windowMetrics) {
        if (windowMetrics == null) {
            return 0;
        }
        return windowMetrics.getBounds().width();
    }

    public static int LJIILIIL(Context context) {
        int dimensionPixelSize;
        int i = LIZ;
        if (i != 0) {
            return i;
        }
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        LIZ = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static Display LIZIZ(Context context) {
        WindowManager windowManager;
        if (context instanceof Activity) {
            if (Build.VERSION.SDK_INT >= 30) {
                return ((Activity) context).getDisplay();
            }
            windowManager = ((Activity) context).getWindowManager();
        } else {
            windowManager = (WindowManager) context.getSystemService("window");
        }
        return windowManager.getDefaultDisplay();
    }

    public static int LJFF(Context context) {
        if (ScreenInfoToolsLancet.navigationBarHeight != -1 && IPCOpt.optToolsScreen()) {
            if (IPCOpt.needCheck()) {
                IPCOpt.compareOpt("dm_screen_info_tools", String.valueOf(LIZ(context)), String.valueOf(ScreenInfoToolsLancet.navigationBarHeight));
            }
            return ScreenInfoToolsLancet.navigationBarHeight;
        }
        int iLIZ = LIZ(context);
        ScreenInfoToolsLancet.navigationBarHeight = iLIZ;
        return iLIZ;
    }

    public static int LJI(Context context) {
        if (ScreenInfoToolsLancet.screenHeight != -1 && IPCOpt.optToolsScreen()) {
            if (IPCOpt.needCheck()) {
                IPCOpt.compareOpt("dm_screen_info_tools", String.valueOf(LJII(context, false)), String.valueOf(ScreenInfoToolsLancet.screenHeight));
            }
            return ScreenInfoToolsLancet.screenHeight;
        }
        int iLJII = LJII(context, false);
        ScreenInfoToolsLancet.screenHeight = iLJII;
        return iLJII;
    }

    public static int LJIIIZ(Context context) {
        if (ScreenInfoToolsLancet.screenWidth != -1 && IPCOpt.optToolsScreen()) {
            if (IPCOpt.needCheck()) {
                IPCOpt.compareOpt("dm_screen_info_tools", String.valueOf(LJIIJ(context, false)), String.valueOf(ScreenInfoToolsLancet.screenWidth));
            }
            return ScreenInfoToolsLancet.screenWidth;
        }
        int iLJIIJ = LJIIJ(context, false);
        ScreenInfoToolsLancet.screenWidth = iLJIIJ;
        return iLJIIJ;
    }

    public static WindowMetrics LJIILJJIL(Context context) {
        WindowManager windowManager;
        try {
            if (context instanceof Activity) {
                windowManager = ((Activity) context).getWindowManager();
            } else {
                windowManager = (WindowManager) context.getSystemService("window");
            }
            return windowManager.getCurrentWindowMetrics();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.scr55", "getWindowMetricsInstance", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static int LIZJ(Context context) {
        int iLIZLLL = 0;
        if (ScreenInfoToolsLancet.fullScreenHeight != -1 && IPCOpt.optToolsScreen()) {
            if (IPCOpt.needCheck()) {
                if (context != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        iLIZLLL = LJ(LJIILJJIL(context));
                    } else {
                        iLIZLLL = LIZLLL(LIZIZ(context));
                    }
                }
                IPCOpt.compareOpt("dm_screen_info_tools", String.valueOf(iLIZLLL), String.valueOf(ScreenInfoToolsLancet.fullScreenHeight));
            }
            return ScreenInfoToolsLancet.fullScreenHeight;
        }
        if (context != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                iLIZLLL = LJ(LJIILJJIL(context));
            } else {
                iLIZLLL = LIZLLL(LIZIZ(context));
            }
        }
        ScreenInfoToolsLancet.fullScreenHeight = iLIZLLL;
        return iLIZLLL;
    }

    public static int LIZ(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize;
        boolean z;
        String str;
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        Rect rect = new Rect();
        Activity activityLIZ = C421590GYg.LIZ(context);
        if (activityLIZ != null) {
            if (activityLIZ.isFinishing() || ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
                return 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLIZ.getWindow()), rect);
            return Math.min(Math.max((LIZJ(context) - LJIILIIL(context)) - rect.height(), 0), dimensionPixelSize);
        }
        Resources resources2 = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "config_showNavigationBar", "bool", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 > 0 && resources2.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2)) {
            z = true;
        } else {
            z = false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"qemu.hw.mainkeys"});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.scr55", "chdevhanavbar", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!"0".equals(str)) {
            if (ProfileManager.VERSION.equals(str)) {
                return 0;
            }
            if (!z) {
                return 0;
            }
        }
        return dimensionPixelSize;
    }

    public static int LJII(final Context context, boolean z) {
        if (context == null) {
            return 0;
        }
        Lazy lazy = StartRecordProcessCache.LIZIZ;
        return ((Integer) StartRecordProcessCache.LIZIZ(RecordCacheType.SCREEN_HEIGHT, new Function0() { // from class: X.0XHq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Context context2 = context;
                int height = 0;
                if (Build.VERSION.SDK_INT >= 30) {
                    WindowMetrics windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context2);
                    if (windowMetricsLJIILJJIL != null) {
                        Insets insetsIgnoringVisibility = windowMetricsLJIILJJIL.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
                        int i = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
                        int i2 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
                        Rect bounds = windowMetricsLJIILJJIL.getBounds();
                        height = new Size(bounds.width() - i, bounds.height() - i2).getHeight();
                    }
                } else {
                    Display displayLIZIZ = C706770RhA.LIZIZ(context2);
                    if (displayLIZIZ != null) {
                        Point point = new Point();
                        displayLIZIZ.getSize(point);
                        height = point.y;
                    }
                }
                return Integer.valueOf(height);
            }
        }, z)).intValue();
    }

    public static int LJIIJ(final Context context, boolean z) {
        if (context == null) {
            return 0;
        }
        Lazy lazy = StartRecordProcessCache.LIZIZ;
        return ((Integer) StartRecordProcessCache.LIZIZ(RecordCacheType.SCREEN_WIDTH, new Function0() { // from class: X.0R9l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iLJIIJJI;
                Context context2 = context;
                if (Build.VERSION.SDK_INT >= 30) {
                    iLJIIJJI = C706770RhA.LJIIL(C706770RhA.LJIILJJIL(context2));
                } else {
                    iLJIIJJI = C706770RhA.LJIIJJI(C706770RhA.LIZIZ(context2));
                }
                return Integer.valueOf(iLJIIJJI);
            }
        }, z)).intValue();
    }

    public static boolean LJIILL(int i, int i2) {
        if (i2 * 9 < i * 16 && Math.abs((i2 / i) - 1.7777777910232544d) >= 0.1d) {
            return false;
        }
        return true;
    }

    public static int LJIIIIZZ(int i, int i2, Context context, Display display) {
        if (Build.VERSION.SDK_INT >= 30 && (context instanceof Activity) && ((Activity) context).isInMultiWindowMode()) {
            if (i2 <= i) {
                return 0;
            }
            return 1;
        }
        if (display == null) {
            return 0;
        }
        return display.getRotation();
    }
}
