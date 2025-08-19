package com.bytedance.android.ec.hybrid.card.scan;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECLynxCardDebugActivity extends AppCompatActivity {
    public static final Companion Companion = new Companion();
    public final ECLynxCard a = new ECLynxCard();
    public FrameLayout b;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.a.release();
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.sca.ECLynxCardDebugActivity", "com_bytedance_android_ec_hybrid_card_scan_ECLynxCardDebugActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.hy.car.sca.ECLynxCardDebugActivity", "com_bytedance_android_ec_hybrid_card_scan_ECLynxCardDebugActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ECLynxCardDebugActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        this.b = frameLayout;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
        String stringExtra = getIntent().getStringExtra("lynxScheme");
        if (stringExtra != null) {
            Uri uri = Uri.parse(stringExtra);
            String queryParameter = uri.getQueryParameter("url");
            String queryParameter2 = uri.getQueryParameter("data");
            if (!TextUtils.isEmpty(queryParameter)) {
                HashMap<String, String> queryMap = UriUtilKt.getQueryMap(uri);
                if (queryMap != null) {
                    for (Map.Entry<String, String> entry : queryMap.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "data") && !Intrinsics.areEqual(entry.getKey(), "url")) {
                            StringBuilder sb = StringBuilderCache.get();
                            Intrinsics.checkNotNull(queryParameter);
                            sb.append(queryParameter);
                            sb.append('&');
                            sb.append(entry.getKey());
                            sb.append('=');
                            sb.append(entry.getValue());
                            queryParameter = StringBuilderCache.release(sb);
                        }
                    }
                }
                Intrinsics.checkNotNull(queryParameter);
                FrameLayout frameLayout2 = this.b;
                Intrinsics.checkNotNull(frameLayout2);
                ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(this, queryParameter, frameLayout2);
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                builder.initData(queryParameter2);
                builder.lifecycle(new IECLynxCardLifeCycle() { // from class: X.0Mz5
                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onRealSuccess() {
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void useCache(String cache) {
                        Intrinsics.checkNotNullParameter(cache, "cache");
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onDestroy() {
                        IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onFirstScreen() {
                        IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onLoadStart() {
                        IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onLoadSuccess() {
                        IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onRuntimeReady() {
                        IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void createViewDuration(long j) {
                        IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onCreateKitViewEnd(long j) {
                        IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onPreCreateView(boolean z) {
                        IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onReceivedError(LynxServiceError lynxServiceError) {
                        IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onTimingSetup(Map<String, ? extends Object> map) {
                        IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                        IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                        IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onTransDataTime(long j, long j2) {
                        IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                    }

                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                    public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, type, num, str);
                    }
                });
                this.a.load(builder.build());
                return;
            }
            return;
        }
        finish();
    }

    public static final class Companion {
        public final void start(Context context, String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intent intent = new Intent(context, (Class<?>) ECLynxCardDebugActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("lynxScheme", url);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECLynxCardDebugActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
