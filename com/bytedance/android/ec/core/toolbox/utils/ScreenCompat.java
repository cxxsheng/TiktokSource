package com.bytedance.android.ec.core.toolbox.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ScreenCompat {
    public static final ScreenCompat LIZ = new ScreenCompat();

    public static int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    @JvmStatic
    public static final int LIZIZ(Context context) {
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity2;
        Display defaultDisplay;
        int i = 0;
        if (context == null) {
            return 0;
        }
        Rect rect = new Rect();
        boolean z = context instanceof Activity;
        if (!z || (activity = (Activity) context) == null || (window = activity.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            return 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
        int iHeight = rect.height();
        LIZ.getClass();
        int iLIZ = LIZ(context);
        if (z && (activity2 = (Activity) context) != null && activity2.getWindowManager() != null) {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            Point point = new Point();
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                defaultDisplay.getRealSize(point);
            }
            i = point.y;
        }
        return (i - iLIZ) - iHeight;
    }

    @JvmStatic
    public static final int navigationBarHeight(Context context) {
        Activity activity;
        String resourceEntryName;
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null) {
            return 0;
        }
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int i = 0;
        while (true) {
            if (i >= viewGroup.getChildCount()) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            int id = childAt.getId();
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = ApplicationUtil.INSTANCE.getApplication().getResources().getResourceEntryName(id);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.too47.ut.nav18", "gres4nabid", "java/lang/Throwable", ProfileManager.VERSION);
                    resourceEntryName = null;
                }
                if (Intrinsics.areEqual(resourceEntryName, "navigationBarBackground") && childAt.getVisibility() == 0) {
                    if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewGroup) & 2) != 0 || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier((resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()), "navigation_bar_height", "dimen", "android")) == 0) {
                        return 0;
                    }
                    return resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                }
            }
            i++;
        }
        return 0;
    }
}
