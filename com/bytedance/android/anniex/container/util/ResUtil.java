package com.bytedance.android.anniex.container.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.BulletEnv;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ResUtil {
    public static final ResUtil INSTANCE = new ResUtil();

    public final int getScreenHeight() {
        return LIZIZ().heightPixels;
    }

    public final int getScreenWidth() {
        return LIZIZ().widthPixels;
    }

    public static Resources LJ() {
        Resources resources;
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application == null || (resources = application.getResources()) == null) {
            Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "getSystem()");
            return resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem;
        }
        return resources;
    }

    public static DisplayMetrics LIZIZ() {
        Context applicationContext;
        Resources resources;
        DisplayMetrics displayMetrics;
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application == null || (applicationContext = application.getApplicationContext()) == null || (resources = applicationContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            DisplayMetrics displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics2, "getSystem().displayMetrics");
            return displayMetrics2;
        }
        return displayMetrics;
    }

    public static int LIZLLL(FragmentActivity fragmentActivity) {
        return LIZJ(fragmentActivity).heightPixels;
    }

    public static int LIZ(float f) {
        return (int) ((f * LIZIZ().density) + 0.5f);
    }

    public final float px2Dp(int i) {
        return i / LIZIZ().density;
    }

    public static DisplayMetrics LIZJ(Context context) {
        WindowManager windowManager;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (context == null) {
            return displayMetrics;
        }
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
        } else {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            windowManager = (WindowManager) systemService;
        }
        if (windowManager == null) {
            return displayMetrics;
        }
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }
}
