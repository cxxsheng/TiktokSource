package com.bytedance.android.live.core.utils;

import X.C1295704vQ;
import X.C1621630sBy;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes25.dex */
public class ScreenUtils {
    public static int getScreenHeight() {
        return C1621630sBy.LJIL();
    }

    public static int getScreenWidth() {
        return C1621630sBy.LJJI();
    }

    public static int LIZJ() {
        Resources resourcesLJIJI = C1621630sBy.LJIJI();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesLJIJI, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return resourcesLJIJI.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static int getNavBarHeight() {
        Resources resourcesLJIJI = C1621630sBy.LJIJI();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesLJIJI, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            return resourcesLJIJI.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static int getPortraitHeight() {
        if (getScreenWidth() < getScreenHeight()) {
            return getScreenHeight();
        }
        return getScreenWidth();
    }

    public static int getPortraitWidth() {
        if (getScreenWidth() > getScreenHeight()) {
            return getScreenHeight();
        }
        return getScreenWidth();
    }

    public static int getRealScreenWidth(Activity activity) {
        return LIZ(activity).widthPixels;
    }

    public static int LIZIZ(Context context) {
        if (context == null) {
            return 0;
        }
        return LIZ(C1295704vQ.LIZ(context)).heightPixels;
    }

    public static int getRealScreenHeight(Activity activity) {
        if (activity == null) {
            return 0;
        }
        return LIZ(activity).heightPixels;
    }

    public static DisplayMetrics LIZ(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    public static int getApplicationScreenHeight(Context context) {
        Rect rect = new Rect();
        if (context instanceof Activity) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), rect);
        }
        return rect.height();
    }

    public static boolean checkDeviceHasNavigationBar(Context context) throws Resources.NotFoundException {
        boolean z;
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "config_showNavigationBar", "bool", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            z = resources.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            z = false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"qemu.hw.mainkeys"});
            if (ProfileManager.VERSION.equals(str)) {
                return false;
            }
            if (!"0".equals(str)) {
                return z;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.scr55", "chdevhanavbar", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    public static int getFullScreenHeight(Context context) {
        WindowManager windowManager;
        if (context == null) {
            return 0;
        }
        try {
            if (context instanceof Activity) {
                windowManager = ((Activity) context).getWindowManager();
            } else {
                windowManager = (WindowManager) context.getSystemService("window");
            }
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
                return displayMetrics.heightPixels;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.scr55", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
                int screenHeight = getScreenHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return screenHeight;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.ut.scr55", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
            return getScreenHeight();
        }
    }

    public static int getRealNavigationBarHeight(Context context) {
        int dimensionPixelSize;
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        Rect rect = new Rect();
        if (context instanceof Activity) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), rect);
            return Math.min(Math.max((getFullScreenHeight(context) - C1621630sBy.LJJII()) - rect.height(), 0), dimensionPixelSize);
        }
        if (!checkDeviceHasNavigationBar(context)) {
            return 0;
        }
        return dimensionPixelSize;
    }

    public static boolean isNavBarVisible(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        if (viewGroup == null) {
            return false;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            int id = viewGroup.getChildAt(i).getId();
            if (id != -1) {
                try {
                    if ("navigationBarBackground".equals(C1621630sBy.LJIJI().getResourceEntryName(id)) && viewGroup.getChildAt(i).getVisibility() == 0) {
                        return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.scr55", "isnav1barvis", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
        }
        return false;
    }

    public static boolean supportFullScreen(Context context, int i) {
        int fullScreenHeight = (getFullScreenHeight(context) - C1621630sBy.LJJII()) - getRealNavigationBarHeight(context);
        int iLJJI = C1621630sBy.LJJI() * 16;
        int i2 = iLJJI / 9;
        new FrameLayout.LayoutParams(-1, -1);
        if (fullScreenHeight * 9 > iLJJI && i2 <= fullScreenHeight - i) {
            return true;
        }
        return false;
    }
}
