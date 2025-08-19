package com.alibaba.gaiax.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GXScreenUtils {
    public static final GXScreenUtils INSTANCE = new GXScreenUtils();
    public static final DisplayMetrics dm = new DisplayMetrics();
    public static float screenHeight;
    public static float screenWidth;

    public final float getScreenHeightDP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        initScreen(context);
        return convertPixelsToDp(screenHeight);
    }

    public final float getScreenHeightPx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        initScreen(context);
        return screenHeight;
    }

    public final float getScreenWidthDP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        initScreen(context);
        return convertPixelsToDp(screenWidth);
    }

    public final float getScreenWidthPx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        initScreen(context);
        return screenWidth;
    }

    private final float convertPixelsToDp(float f) {
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "Resources.getSystem()");
        return f / (r1.getDisplayMetrics().densityDpi / BalanceExecutionNormalLow.ID);
    }

    private final void initScreen(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "context.window");
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), "context.window.decorView");
            screenWidth = r0.getMeasuredWidth();
            Window window2 = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window2, "context.window");
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "context.window.decorView");
            float measuredHeight = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredHeight();
            screenHeight = measuredHeight;
            if (screenWidth != 0.0f && measuredHeight != 0.0f) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 24 && activity.isInMultiWindowMode()) {
                Resources resources = activity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
                float f = resources.getConfiguration().screenWidthDp;
                Intrinsics.checkNotNullExpressionValue(activity.getResources(), "context.resources");
                screenWidth = Math.round((f * r0.getDisplayMetrics().density) + 0.5d);
                Resources resources2 = activity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "context.resources");
                float f2 = resources2.getConfiguration().screenHeightDp;
                Intrinsics.checkNotNullExpressionValue(activity.getResources(), "context.resources");
                float fRound = Math.round((f2 * r0.getDisplayMetrics().density) + 0.5d);
                screenHeight = fRound;
                if (screenWidth != 0.0f && fRound != 0.0f) {
                    return;
                }
            }
            WindowManager windowManager = activity.getWindowManager();
            Intrinsics.checkNotNullExpressionValue(windowManager, "context.windowManager");
            windowManager.getDefaultDisplay().getMetrics(dm);
            screenWidth = r1.widthPixels;
            screenHeight = r1.heightPixels;
            return;
        }
        Object systemService = context.getApplicationContext().getSystemService("window");
        if (!(systemService instanceof WindowManager)) {
            systemService = null;
        }
        WindowManager windowManager2 = (WindowManager) systemService;
        if (windowManager2 != null) {
            Display defaultDisplay = windowManager2.getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(dm);
            }
            DisplayMetrics displayMetrics = dm;
            screenWidth = displayMetrics.widthPixels;
            screenHeight = displayMetrics.heightPixels;
        }
    }
}
