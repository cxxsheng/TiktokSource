package com.bytedance.android.gamecp.download.activity;

import X.C11XO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1303280juV;
import X.C19555011Vx;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes22.dex */
public class JumpKllkActivity extends TTDelegateActivity {
    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        AppDownloadUtils.safeFinish(this);
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.android.gamecp.download.activity.TTDelegateActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.do.act.JumpKllkActivity", "com_bytedance_android_gamecp_download_activity_JumpKllkActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.do.act.JumpKllkActivity", "com_bytedance_android_gamecp_download_activity_JumpKllkActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.gamecp.download.activity.TTDelegateActivity
    public final void LIZIZ() {
        Intent intent = getIntent();
        if (intent == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "handleIntent is null");
            AppDownloadUtils.safeFinish(this);
            return;
        }
        String stringExtra = intent.getStringExtra("p");
        long longExtra = intent.getLongExtra("id", 0L);
        if (TextUtils.isEmpty(stringExtra) || longExtra == 0) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "getPackage or id is null");
            AppDownloadUtils.safeFinish(this);
        }
        intent.getBooleanExtra("dl", false);
        intent.getStringExtra("bk");
        if (C11XO.LIZIZ().optInt("ab", 0) == 1) {
            return;
        }
        AppDownloadUtils.safeFinish(this);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
