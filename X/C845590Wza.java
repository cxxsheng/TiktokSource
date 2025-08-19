package X;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AppUtils;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Wza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845590Wza {
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static int LIZJ() throws NumberFormatException {
        WindowManager windowManager;
        Application application;
        if (Build.VERSION.SDK_INT >= 30) {
            IBaseHostApp iBaseHostApp = (IBaseHostApp) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostApp.class));
            Object systemService = null;
            if (iBaseHostApp != null && (application = iBaseHostApp.application()) != null) {
                systemService = application.getSystemService("window");
            }
            if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                WindowInsets windowInsets = currentWindowMetrics.getWindowInsets();
                Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
                Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout());
                Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
                return insetsIgnoringVisibility.top;
            }
            return 0;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.R$dimen");
            int i = Integer.parseInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("status_bar_height").get(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance()).toString());
            Resources resources = AppUtils.LIZ().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            return resources.getDimensionPixelSize(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ut.SystemUIUtils", "gstabarhe", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public static int LIZ(Context context) {
        if (context == null) {
            C844080Wx9.LIZJ("Classroom_SystemUIUtils", new IllegalStateException("获取屏幕宽度时， context 为空"));
            return 0;
        }
        if (PadUtils.LIZJ()) {
            Point pointLIZIZ = PadUtils.LIZIZ(context, new Point());
            if (pointLIZIZ != null) {
                return pointLIZIZ.y;
            }
            return LIZIZ;
        }
        int i = LIZIZ;
        if (i > 0) {
            return i;
        }
        LJ(context);
        int i2 = LIZIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int LIZIZ(Context context) {
        if (context == null) {
            C844080Wx9.LIZJ("Classroom_SystemUIUtils", new IllegalStateException("获取屏幕宽度时， context 为空"));
            return 0;
        }
        if (PadUtils.LIZJ()) {
            Point pointLIZIZ = PadUtils.LIZIZ(context, new Point());
            if (pointLIZIZ != null) {
                return pointLIZIZ.x;
            }
            return LIZ;
        }
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        LJ(context);
        return Math.max(LIZ, 0);
    }

    public static boolean LJFF(Context context) {
        WindowManager windowManager;
        int rotation;
        Activity activityLJI = C842130Wu0.LJI(context);
        if (activityLJI != null) {
            windowManager = activityLJI.getWindowManager();
        } else {
            windowManager = null;
        }
        if (windowManager != null && (rotation = windowManager.getDefaultDisplay().getRotation()) != 0) {
            if (rotation != 1) {
                if (rotation != 2 && rotation == 3) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZLLL(Context context) {
        Activity activityLJI = C842130Wu0.LJI(context);
        if (activityLJI == null) {
            return false;
        }
        Point point = new Point();
        activityLJI.getWindowManager().getDefaultDisplay().getRealSize(point);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLJI.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        if (2 == activityLJI.getResources().getConfiguration().orientation) {
            if (point.x != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content).getWidth()) {
                return true;
            }
        }
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
        if (rect.bottom == point.y) {
            return false;
        }
        return true;
    }

    public static void LJ(Context context) {
        WindowManager windowManager;
        if (context == null) {
            return;
        }
        try {
            Object systemService = context.getSystemService("window");
            if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay == null) {
                    return;
                }
                defaultDisplay.getRealSize(point);
                LIZIZ = point.y;
                LIZ = point.x;
                return;
            }
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            LIZIZ = displayMetrics.heightPixels;
            LIZ = displayMetrics.widthPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ut.SystemUIUtils", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
