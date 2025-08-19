package com.bytedance.android.ec.core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES10;
import android.opengl.GLES20;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;

/* loaded from: classes46.dex */
public class ScreenUtils {
    public static int mMaxTextureSizeBelowLollipop = -1;
    public static int mMaxTextureSizeForLollipop = -1;
    public static int screenHeight = -1;
    public static int screenWidth = -1;
    public static int statusBarHeight = -1;

    public static Context getApplicationContext() {
        return ECAppInfoService.INSTANCE.getApplicationContext();
    }

    public static int getMaxTextureSize() {
        int i = getmMaxTextureSizeForLollipop();
        if (i <= 0) {
            return getScreenHeight();
        }
        return i;
    }

    public static int getMinScreenContentHeight() {
        return (getScreenHeight() - getStatusBarHeight()) - getNavigationBarHeight();
    }

    public static int getScreenWidth() {
        return getScreenWidth(getApplicationContext());
    }

    public static int getStatusBarHeightNew() {
        if (statusBarHeight == -1) {
            statusBarHeight = getStatusBarHeight();
        }
        return statusBarHeight;
    }

    public static int getNavigationBarHeight() {
        Resources resources;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        Context applicationContext = getApplicationContext();
        if (applicationContext == null || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier((resources = applicationContext.getResources()), "navigation_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
    }

    public static int getScreenHeight2Dp() {
        return (int) (getScreenHeight(getApplicationContext()) / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
    }

    public static int[] getScreenSize() {
        int[] iArr = new int[2];
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            DisplayMetrics displayMetrics = applicationContext.getResources().getDisplayMetrics();
            return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
        }
        return iArr;
    }

    public static int getScreenWidth2Dp() {
        return (int) (getScreenWidth(getApplicationContext()) / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
    }

    public static int getStatusBarHeight() {
        Resources resources;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        Context applicationContext = getApplicationContext();
        if (applicationContext == null || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier((resources = applicationContext.getResources()), "status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
    }

    public static int getmMaxTextureSizeBelowLollipop() {
        int i = mMaxTextureSizeBelowLollipop;
        if (i > 0) {
            return i;
        }
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        int i2 = iArr[0];
        mMaxTextureSizeBelowLollipop = i2;
        return i2;
    }

    public static int getScreenHeight() {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            if (defaultDisplay == null) {
                return 0;
            }
            defaultDisplay.getSize(point);
            return point.y;
        }
        return applicationContext.getResources().getDisplayMetrics().heightPixels;
    }

    public static int getmMaxTextureSizeForLollipop() {
        int i = mMaxTextureSizeForLollipop;
        if (i > 0) {
            return i;
        }
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        int[] iArr = new int[2];
        EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 64, 12374, 64, 12344}, 0);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
        int[] iArr2 = new int[1];
        GLES20.glGetIntegerv(3379, iArr2, 0);
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        EGL14.eglTerminate(eGLDisplayEglGetDisplay);
        int i2 = iArr2[0];
        mMaxTextureSizeForLollipop = i2;
        return i2;
    }

    public static boolean isDouyin(Context context) {
        return "com.ss.android.ugc.aweme".equals(context.getPackageName());
    }

    public static boolean vivoNavigationGestureEnabled(Context context) {
        if (Settings.Secure.getInt(context.getContentResolver(), "navigation_gesture_on", 0) == 0) {
            return false;
        }
        return true;
    }

    public static int getNavigationBarBackgroundHeight(Context context) {
        Activity currentActivity;
        if ((context == null || (currentActivity = scanForActivity(context)) == null) && (currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity()) == null) {
            return 0;
        }
        return getNavigationBarBgHeight(currentActivity);
    }

    public static int getScreenHeight(Context context) {
        int i = screenHeight;
        if (i > 0) {
            return i;
        }
        if (context == null) {
            return 0;
        }
        initScreenSize(context);
        int i2 = screenHeight;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int getScreenWidth(Context context) {
        int i = screenWidth;
        if (i > 0) {
            return i;
        }
        if (context == null) {
            return 0;
        }
        initScreenSize(context);
        int i2 = screenWidth;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int getWindowContentHeight(Activity activity) {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), rect);
        return rect.height();
    }

    public static Activity scanForActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return scanForActivity(((ContextWrapper) context).getBaseContext());
    }

    public static int getFixedScreenWidth(Context context) {
        int screenWidth2;
        int screenHeight2;
        if (isDouyin(context)) {
            if (ToolUtils.isHuaweiDevice()) {
                screenWidth2 = getScreenWidthForFold(context);
            } else {
                screenWidth2 = com.bytedance.common.utility.UIUtils.getScreenWidth(context);
            }
            screenHeight2 = com.bytedance.common.utility.UIUtils.getScreenHeight(context);
        } else {
            screenWidth2 = getScreenWidth(context);
            screenHeight2 = getScreenHeight(context);
        }
        if (screenWidth2 <= screenHeight2) {
            return screenWidth2;
        }
        return screenHeight2;
    }

    public static int getNavigationBarBgHeight(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getId() != -1 && activity.getResources().getResourceEntryName(childAt.getId()).equals("navigationBarBackground")) {
                return childAt.getHeight();
            }
        }
        return 0;
    }

    public static int getNavigationBarHeight(Context context) {
        Resources resources;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (!navigationBarExist(scanForActivity(context)) || vivoNavigationGestureEnabled(context) || checkDeviceHasNavigationBar(context) || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier((resources = context.getResources()), "navigation_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
    }

    public static int getScreenWidth2(Context context) {
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            if (i > i2) {
                i = i2;
            }
            if (i != 0) {
                return i;
            }
        }
        return getScreenWidth(context);
    }

    public static int getScreenWidthForFold(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay == null) {
                    return 0;
                }
                defaultDisplay.getSize(point);
                return point.x;
            }
            return getScreenWidth(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.scr55", "getScreenWidthForFold", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static boolean navigationBarExist(Activity activity) {
        if (activity == null) {
            return false;
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        int i3 = displayMetrics2.heightPixels;
        if (i2 - displayMetrics2.widthPixels <= 0 && i - i3 <= 0) {
            return false;
        }
        return true;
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.scr55", "chdevhanavbar", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    public static int getFullScreenHeight(Context context) {
        WindowManager windowManager;
        if (context == null) {
            return 0;
        }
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.scr55", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
            int screenHeight2 = getScreenHeight(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return screenHeight2;
        }
    }

    public static void initScreenSize(Context context) {
        if (context == null) {
            return;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay == null) {
                    return;
                }
                defaultDisplay.getRealSize(point);
                screenHeight = point.y;
                screenWidth = point.x;
                return;
            }
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            screenHeight = displayMetrics.heightPixels;
            screenWidth = displayMetrics.widthPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.scr55", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void solidateHeight(View view, int i) {
        if (view.getLayoutParams().height != i) {
            view.getLayoutParams().height = i;
            view.requestLayout();
        }
    }
}
