package com.bytedance.android.ecom.arch.slice.action.utils;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DecorViewHelper {
    public static final DecorViewHelper INSTANCE = new DecorViewHelper();

    public final View decorView(Activity activity) {
        Window window = activity.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "activity.window.decorView");
        return viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
    }

    public final void hideLoading(IActionLoadingView iActionLoadingView) {
        View androidView;
        if (iActionLoadingView != null && (androidView = iActionLoadingView.getAndroidView()) != null) {
            iActionLoadingView.hideLoading();
            ViewParent parent = androidView.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, androidView);
            }
        }
    }

    public final void showLoading(Activity activity, IActionLoadingView iActionLoadingView) {
        View androidView;
        FrameLayout.LayoutParams layoutParams;
        if (iActionLoadingView != null && (androidView = iActionLoadingView.getAndroidView()) != null) {
            iActionLoadingView.showLoading();
            if (androidView.getLayoutParams() != null) {
                layoutParams = new FrameLayout.LayoutParams(androidView.getLayoutParams());
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            layoutParams.gravity = 17;
            View viewDecorView = INSTANCE.decorView(activity);
            if (!(viewDecorView instanceof FrameLayout)) {
                viewDecorView = null;
            }
            ViewGroup viewGroup = (ViewGroup) viewDecorView;
            if (viewGroup != null && androidView.getParent() == null) {
                viewGroup.addView(androidView, layoutParams);
            }
        }
    }

    public final void setTag(Activity activity, int i, Object obj) {
        decorView(activity).setTag(i, obj);
    }
}
