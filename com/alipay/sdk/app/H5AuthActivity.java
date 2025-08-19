package com.alipay.sdk.app;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes3.dex */
public class H5AuthActivity extends H5PayActivity {
    public boolean com_alipay_sdk_app_H5AuthActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_alipay_sdk_app_H5AuthActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_alipay_sdk_app_H5AuthActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_alipay_sdk_app_H5AuthActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_alipay_sdk_app_H5AuthActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_alipay_sdk_app_H5AuthActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_alipay_sdk_app_H5AuthActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    public void onStop() {
        com_alipay_sdk_app_H5AuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // com.alipay.sdk.app.H5PayActivity
    public void a() {
        Object obj = AuthTask.c;
        synchronized (obj) {
            try {
                obj.notify();
            } catch (Exception unused) {
            }
        }
    }

    public static void com_alipay_sdk_app_H5AuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(H5AuthActivity h5AuthActivity) {
        h5AuthActivity.com_alipay_sdk_app_H5AuthActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(h5AuthActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_alipay_sdk_app_H5AuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(H5AuthActivity h5AuthActivity) {
        com_alipay_sdk_app_H5AuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(h5AuthActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(h5AuthActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_alipay_sdk_app_H5AuthActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(H5AuthActivity h5AuthActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(h5AuthActivity);
        h5AuthActivity.com_alipay_sdk_app_H5AuthActivity__onResume$___twin___();
    }

    public static void com_alipay_sdk_app_H5AuthActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(H5AuthActivity h5AuthActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(h5AuthActivity);
        h5AuthActivity.com_alipay_sdk_app_H5AuthActivity__onStart$___twin___();
    }

    public static boolean com_alipay_sdk_app_H5AuthActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(H5AuthActivity h5AuthActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), h5AuthActivity.getClass().getName(), null);
        }
        return h5AuthActivity.com_alipay_sdk_app_H5AuthActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
