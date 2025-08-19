package com.alipay.sdk.app;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.s.a;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes21.dex */
public class H5OpenAuthActivity extends H5PayActivity {
    public boolean i = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    public void a() {
    }

    public boolean com_alipay_sdk_app_H5OpenAuthActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_alipay_sdk_app_H5OpenAuthActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_alipay_sdk_app_H5OpenAuthActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_alipay_sdk_app_H5OpenAuthActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_alipay_sdk_app_H5OpenAuthActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_alipay_sdk_app_H5OpenAuthActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_alipay_sdk_app_H5OpenAuthActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    public void onStop() {
        com_alipay_sdk_app_H5OpenAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    public void onDestroy() {
        if (this.i) {
            try {
                a aVarA = a.C0032a.a(getIntent());
                if (aVarA != null) {
                    com.alipay.sdk.m.k.a.b(this, aVarA, "", aVarA.d);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }

    public static void com_alipay_sdk_app_H5OpenAuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(H5OpenAuthActivity h5OpenAuthActivity) {
        h5OpenAuthActivity.com_alipay_sdk_app_H5OpenAuthActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(h5OpenAuthActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_alipay_sdk_app_H5OpenAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(H5OpenAuthActivity h5OpenAuthActivity) {
        com_alipay_sdk_app_H5OpenAuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(h5OpenAuthActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(h5OpenAuthActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_alipay_sdk_app_H5OpenAuthActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(H5OpenAuthActivity h5OpenAuthActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(h5OpenAuthActivity);
        h5OpenAuthActivity.com_alipay_sdk_app_H5OpenAuthActivity__onResume$___twin___();
    }

    public static void com_alipay_sdk_app_H5OpenAuthActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(H5OpenAuthActivity h5OpenAuthActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(h5OpenAuthActivity);
        h5OpenAuthActivity.com_alipay_sdk_app_H5OpenAuthActivity__onStart$___twin___();
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        String string;
        Uri data;
        try {
            a aVarA = a.C0032a.a(intent);
            try {
                AppJumpProxy.startActivity((Activity) this, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_app_H5OpenAuthActivity_startActivity_android_app_Activity_startActivity"));
                if (intent != null && (data = intent.getData()) != null && data.toString().startsWith("alipays://platformapi/startapp")) {
                    finish();
                }
            } catch (Throwable th) {
                if (intent != null && intent.getData() != null) {
                    string = intent.getData().toString();
                } else {
                    string = "null";
                }
                if (aVarA != null) {
                    com.alipay.sdk.m.k.a.a(aVarA, "biz", "StartActivityEx", th, string);
                }
                this.i = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    public static boolean com_alipay_sdk_app_H5OpenAuthActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(H5OpenAuthActivity h5OpenAuthActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), h5OpenAuthActivity.getClass().getName(), null);
        }
        return h5OpenAuthActivity.com_alipay_sdk_app_H5OpenAuthActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
