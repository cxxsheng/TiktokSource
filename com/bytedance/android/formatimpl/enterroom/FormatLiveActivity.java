package com.bytedance.android.formatimpl.enterroom;

import X.C071K;
import X.C071L;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC1297250jkm;
import X.InterfaceC1297260jkn;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.im.service.event.ShowHalfChatEvent;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class FormatLiveActivity extends AmeActivity {
    public static final /* synthetic */ int f = 0;
    public Fragment a;
    public InterfaceC1297250jkm b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(0));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(2));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(3));

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarBgColor() {
        return 0;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC1297260jkn interfaceC1297260jkn;
        ActivityResultCaller activityResultCaller = this.a;
        if ((activityResultCaller instanceof InterfaceC1297260jkn) && (interfaceC1297260jkn = (InterfaceC1297260jkn) activityResultCaller) != null && interfaceC1297260jkn.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.for11.ent12.FormatLiveActivity", "com_bytedance_android_formatimpl_enterroom_FormatLiveActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.for11.ent12.FormatLiveActivity", "com_bytedance_android_formatimpl_enterroom_FormatLiveActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(ShowHalfChatEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1297250jkm interfaceC1297250jkm = this.b;
        if (interfaceC1297250jkm != null) {
            interfaceC1297250jkm.mute();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(CloseHalfChatEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1297250jkm interfaceC1297250jkm = this.b;
        if (interfaceC1297250jkm != null) {
            interfaceC1297250jkm.unMute();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        InterfaceC1297250jkm interfaceC1297250jkmCreateFormatLiveFragment;
        Bundle extras;
        Intent intent;
        String name = FormatLiveActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (bundle != null && (intent = getIntent()) != null) {
            intent.putExtra("enter_click_time", 0L);
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1235);
        IInnerLiveFloatWindowService iInnerLiveFloatWindowService = (IInnerLiveFloatWindowService) this.d.getValue();
        if (iInnerLiveFloatWindowService != null && iInnerLiveFloatWindowService.floatWindowIsShowing()) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJJLI = ((ILiveHostOuterService) this.e.getValue()).LJJLI();
        boolean zLIZLLL = ((ILiveHostOuterService) this.e.getValue()).LIZLLL();
        if (!z && !zLJJLI && !zLIZLLL) {
            if (bundle == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                IFormatSDKService iFormatSDKService = (IFormatSDKService) this.c.getValue();
                Fragment fragmentSelf = null;
                if (iFormatSDKService != null) {
                    Intent intent2 = getIntent();
                    if (intent2 != null) {
                        extras = intent2.getExtras();
                    } else {
                        extras = null;
                    }
                    interfaceC1297250jkmCreateFormatLiveFragment = iFormatSDKService.createFormatLiveFragment(extras);
                } else {
                    interfaceC1297250jkmCreateFormatLiveFragment = null;
                }
                this.b = interfaceC1297250jkmCreateFormatLiveFragment;
                if (interfaceC1297250jkmCreateFormatLiveFragment != null) {
                    fragmentSelf = interfaceC1297250jkmCreateFormatLiveFragment.self();
                }
                this.a = fragmentSelf;
                if (fragmentSelf != null) {
                    fragmentTransactionBeginTransaction.add(R.id.hkp, fragmentSelf);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("liveFragment ");
                sb.append(this.a);
                ALogger.d("FormatLiveActivity", StringBuilderCache.release(sb));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            C071L c071l = C071K.LIZJ;
            c071l.LIZ();
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
            Window window = getWindow();
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            getWindow().setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), ViewCompat.MEASURED_STATE_MASK);
            EventBusWrapper.register(this);
            return;
        }
        DuxToast.showText(this, "当前正在通话中，请稍后再试");
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FormatLiveActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
