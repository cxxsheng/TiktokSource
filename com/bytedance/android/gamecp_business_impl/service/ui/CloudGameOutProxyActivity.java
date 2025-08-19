package com.bytedance.android.gamecp_business_impl.service.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1EWE;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class CloudGameOutProxyActivity extends AppCompatActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C1EWE.LIZIZ(4, "CloudGameOutProxyActivity", "onDestroy");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final boolean W3() {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, "请先阅读同意抖音隐私协议后，再启动云游戏", 0));
            C1EWE.LIZIZ(4, "CloudGameOutProxyActivity", "checkEnvironmentOk, user has not agreed privacy policy");
            return false;
        }
        if (TeenModeServiceImpl.LIZ().isTeenModeON()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, "当前处于未成年人模式下，无法启动云游戏", 0));
            C1EWE.LIZIZ(4, "CloudGameOutProxyActivity", "checkEnvironmentOk, user is in teen mode");
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.ui.clo15", "com_bytedance_android_gamecp_business_impl_service_ui_CloudGameOutProxyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.ui.clo15", "com_bytedance_android_gamecp_business_impl_service_ui_CloudGameOutProxyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(boolean z) {
        if (!isFinishing() && !isDestroyed()) {
            if (z) {
                finishAndRemoveTask();
            } else {
                finish();
            }
        }
    }

    public final void Z3(String str) {
        Intent intent = new Intent(this, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
        intent.setData(Uri.parse(str));
        DeepLinkServiceImpl.LIZ().deeplink(this, intent, DeepLinkEnv$FromScene.GCP_XPLAY_GAME);
    }

    public static boolean Y3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(HostProxy.getHostService().getHostContext().hostAppId());
        sb.append("://gamecp_xplay_game/play");
        return StringsKt__StringsJVMKt.startsWith$default(str, StringBuilderCache.release(sb), false, 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0088, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.net.Uri.parse(r6).getQueryParameter(com.xiaomi.mipush.sdk.Constants.APP_ID), "ttacffda4233d51d45") != false) goto L58;
     */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.ui.CloudGameOutProxyActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CloudGameOutProxyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
