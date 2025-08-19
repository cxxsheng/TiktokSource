package com.bytedance.android.gamecp_business_impl.service.strategy.fragment;

import X.C1059430dZC;
import X.C1076400e0Z;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2333821GGz;
import X.InterfaceC1059440dZD;
import X.InterfaceC1060330dae;
import Y.ADListenerS710S0100000_24;
import Y.AObjectS162S0100000_24;
import Y.AObjectS66S0200000_4;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.gamecp_business_impl.service.strategy.fragment.StrategyDialogActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class StrategyDialogActivity extends FragmentActivity {
    public InterfaceC1060330dae a;
    public boolean b;
    public StrategyDialogFragment d;
    public HashMap<String, String> f;
    public boolean g;
    public String c = "strategy_comment";
    public String e = "";

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.a = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        StrategyDialogFragment strategyDialogFragment;
        super.onAttachedToWindow();
        String str = this.c;
        if (Intrinsics.areEqual(str, "strategy_comment")) {
            InterfaceC1060330dae interfaceC1060330dae = this.a;
            if (interfaceC1060330dae != null) {
                interfaceC1060330dae.LIZJ();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "strategy_share") || (strategyDialogFragment = this.d) == null) {
            return;
        }
        strategyDialogFragment.show(getSupportFragmentManager(), "StrategyDialogFragment");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.str.fra.StrategyDialogActivity", "com_bytedance_android_gamecp_business_impl_service_strategy_fragment_StrategyDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.str.fra.StrategyDialogActivity", "com_bytedance_android_gamecp_business_impl_service_strategy_fragment_StrategyDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Aweme aweme;
        AwemeStatistics statistics;
        String name = StrategyDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        window.setSoftInputMode(48);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 256 | 1024);
            if (getIntent().hasExtra("status_bar_is_light_mode")) {
                if (getIntent().getBooleanExtra("status_bar_is_light_mode", true)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 8192);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) & (-8193));
                }
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0168);
        String stringExtra = getIntent().getStringExtra("strategy_action_type");
        if (stringExtra == null) {
            stringExtra = "strategy_comment";
        }
        this.c = stringExtra;
        this.e = getIntent().getStringExtra("enter_from");
        this.f = (HashMap) getIntent().getSerializableExtra("trace_map");
        this.g = getIntent().getBooleanExtra("support_mix", false);
        String str = this.c;
        if (Intrinsics.areEqual(str, "strategy_comment")) {
            Serializable serializableExtra = getIntent().getSerializableExtra("strategy_item_aweme_model");
            Long lValueOf = null;
            if (serializableExtra instanceof Aweme) {
                aweme = (Aweme) serializableExtra;
                if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                    lValueOf = Long.valueOf(statistics.getCommentCount());
                }
            } else {
                aweme = null;
            }
            C2333821GGz.LJ().LJIIIIZZ(aweme, 0);
            CommentService.LIZ.getClass();
            C1059430dZC c1059430dZCLLJJIII = CommentServiceImpl.LLLL().LLJJIII(this, aweme, "", CommentListScene.GAME);
            this.a = c1059430dZCLLJJIII;
            if (c1059430dZCLLJJIII != null) {
                c1059430dZCLLJJIII.LIZLLL(new InterfaceC1059440dZD() { // from class: X.0e0X
                    @Override // X.InterfaceC1059440dZD
                    public final void LIZ(VideoCommentPageParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Map<String, Object> mobExtra = param.getMobExtra();
                        HashMap<String, String> map = this.LIZ.f;
                        if (map != null) {
                            mobExtra.putAll(map);
                        }
                        param.setEnterFrom(this.LIZ.e);
                        StrategyDialogActivity strategyDialogActivity = this.LIZ;
                        if (strategyDialogActivity.g) {
                            param.setPreviousPage(strategyDialogActivity.e);
                        }
                    }
                });
            }
            InterfaceC1060330dae interfaceC1060330dae = this.a;
            if (interfaceC1060330dae != null) {
                interfaceC1060330dae.LIZIZ(this, new AObjectS162S0100000_24(this, 140));
            }
            InterfaceC1060330dae interfaceC1060330dae2 = this.a;
            if (interfaceC1060330dae2 != null) {
                interfaceC1060330dae2.LIZ(this, new AObjectS66S0200000_4(aweme, lValueOf, 24));
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "strategy_share")) {
            return;
        }
        C1076400e0Z c1076400e0Z = StrategyDialogFragment.Companion;
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("strategy_item_aweme_model", getIntent().getSerializableExtra("strategy_item_aweme_model"));
        c1076400e0Z.getClass();
        StrategyDialogFragment strategyDialogFragment = new StrategyDialogFragment();
        strategyDialogFragment.setArguments(bundle2);
        this.d = strategyDialogFragment;
        strategyDialogFragment.setOnDismissListener(new ADListenerS710S0100000_24(this, 16));
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), StrategyDialogActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
