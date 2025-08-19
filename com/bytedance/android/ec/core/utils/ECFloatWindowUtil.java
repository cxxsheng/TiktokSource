package com.bytedance.android.ec.core.utils;

import X.C0DYQ;
import android.app.Activity;
import android.content.Context;
import android.widget.RelativeLayout;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECFloatWindowUtil {
    static {
        new ECFloatWindowUtil();
    }

    @JvmStatic
    public static final void openLiveFloatWindow(Context context, String requestPageParam, FloatWindowScene scene) {
        IVideoFloatWindowAdapter liveWindowService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPageParam, "requestPageParam");
        Intrinsics.checkNotNullParameter(scene, "scene");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            Activity activity = PluginHelper.getActivity(context);
            FloatExtra floatExtra = new FloatExtra();
            if (C0DYQ.LIZ[scene.ordinal()] == 1) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(1, 1);
                layoutParams.addRule(10);
                layoutParams.addRule(11);
                layoutParams.topMargin = StatusBarUtils.getStatusBarHeight(context);
                floatExtra.setParams(layoutParams);
                floatExtra.setRequestPage(requestPageParam);
                liveWindowService.startShowFloatInNextLifecycle(activity, floatExtra);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
