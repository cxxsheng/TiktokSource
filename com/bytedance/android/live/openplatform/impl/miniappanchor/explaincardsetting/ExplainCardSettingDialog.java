package com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting;

import X.C0BEL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1459460nyP;
import X.C1469280oEF;
import X.C1469650oEq;
import X.C1470280oFr;
import X.C1471530oHs;
import X.C1471950oIY;
import X.C1473370oKq;
import X.C1480860oWv;
import X.C639570Ow4;
import X.InterfaceC1469380oEP;
import X.InterfaceC1471410oHg;
import X.InterfaceC1621510sBm;
import Y.ACListenerS15S0001000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS554S0100000_30;
import Y.ACListenerS67S0100000_30;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class ExplainCardSettingDialog extends FragmentActivity {
    public C1459460nyP e;
    public boolean g;
    public InterfaceC1469380oEP i;
    public boolean j;
    public final /* synthetic */ C639570Ow4 a = new C639570Ow4();
    public Map<Integer, View> b = new LinkedHashMap();
    public final int c = 750;
    public final int d = 751;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 590));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 589));

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        a4();
    }

    public final InterfaceC1469380oEP X3() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.i;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    public final ExplainCardSettingViewModel Y3() {
        return (ExplainCardSettingViewModel) this.f.getValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.a.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingDialog$jumpToGallery$1] */
    public final void Z3() {
        this.e = new C1459460nyP(this, this.c, this.d, new InterfaceC1471410oHg() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingDialog$jumpToGallery$1
            @Override // X.InterfaceC1471410oHg
            public final void onCanceled() {
            }

            @Override // X.InterfaceC1471410oHg
            public final void LIZ(String str) {
                if (str == null) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a938);
                    return;
                }
                if (!((Dialog) this.LIZ.h.getValue()).isShowing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) this.LIZ.h.getValue());
                }
                ExplainCardSettingDialog explainCardSettingDialog = this.LIZ;
                C1471950oIY.LIZIZ(explainCardSettingDialog, str, new ALambdaS914S0100000_30(this.LIZ, 881), new ALambdaS967S0100000_30(explainCardSettingDialog, 82), false);
            }
        });
        C1480860oWv.LJIILJJIL(this, null);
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

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.exp8.ExplainCardSettingDialog", "com_bytedance_android_live_openplatform_impl_miniappanchor_explaincardsetting_ExplainCardSettingDialog_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.o.im.min6.exp8.ExplainCardSettingDialog", "com_bytedance_android_live_openplatform_impl_miniappanchor_explaincardsetting_ExplainCardSettingDialog_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        ILiveMiniAppService iLiveMiniAppService;
        if (this.g) {
            return;
        }
        this.g = true;
        if (!Y3().fl1() && (iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class)) != null) {
            iLiveMiniAppService.setMiniAppActivityStatue(false);
        }
        if (this.j) {
            RxBus.LIZJ().LIZ(new C1471530oHs());
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.root);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.slide_out_bottom);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0oHa
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                KtExtensionKt.LJ(this.a._$_findCachedViewById(R.id.root), Boolean.FALSE);
                ExplainCardSettingDialog explainCardSettingDialog = this.a;
                explainCardSettingDialog.j = false;
                super/*android.app.Activity*/.finish();
            }
        });
        view_$_findCachedViewById.startAnimation(animationLoadAnimation);
    }

    public final void a4() {
        int i;
        String str;
        String schema;
        String strLIZIZ = null;
        if (((Boolean) Y3().f6025m.getValue()).booleanValue()) {
            ExplainCardSettingViewModel explainCardSettingViewModelY3 = Y3();
            ExplainCardSettingsInfo explainCardSettingsInfo = explainCardSettingViewModelY3.k;
            if (explainCardSettingsInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originExplainCardSettingsInfo");
                explainCardSettingsInfo = null;
            }
            ExplainCardSettingsInfo explainCardSettingsInfo2 = explainCardSettingViewModelY3.j;
            if (explainCardSettingsInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo2 = null;
            }
            if (!(!Intrinsics.areEqual(explainCardSettingsInfo, explainCardSettingsInfo2))) {
                finish();
                return;
            }
        }
        ExplainCardSettingViewModel explainCardSettingViewModelY32 = Y3();
        OpenPlatformContext openPlatformContextLIZ = explainCardSettingViewModelY32.bl1().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ExplainCardSettingsInfo explainCardSettingsInfo3 = explainCardSettingViewModelY32.j;
            if (explainCardSettingsInfo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo3 = null;
            }
            ShelfMicroAppInfo shelfMicroAppInfoLJFF = explainCardSettingsInfo3.LJFF();
            if (shelfMicroAppInfoLJFF == null || (str = shelfMicroAppInfoLJFF.a) == null) {
                str = "";
            }
            ExplainCardSettingsInfo explainCardSettingsInfo4 = explainCardSettingViewModelY32.j;
            if (explainCardSettingsInfo4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo4 = null;
            }
            ShelfCardInfo shelfCardInfo = explainCardSettingsInfo4.b;
            if (shelfCardInfo != null && (schema = shelfCardInfo.getSchema()) != null) {
                strLIZIZ = C1469650oEq.LIZIZ(schema);
            }
            anchorMiniAppAppLogContextService.reportGiveUpRemainder(str, strLIZIZ);
        }
        if (Y3().fl1() && !((Boolean) Y3().f6025m.getValue()).booleanValue()) {
            i = R.string.__res_0x7f11a691;
        } else {
            OpenPlatformContext openPlatformContextLIZ2 = X3().LIZ();
            if (openPlatformContextLIZ2 != null && ((AnchorShelfContextService) openPlatformContextLIZ2.LIZIZ(AnchorShelfContextService.class)).isMounted()) {
                i = R.string.__res_0x7f11a68f;
            } else {
                i = R.string.__res_0x7f11a690;
            }
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(this, 4);
        builder.LIZ.LIZLLL = getString(i);
        builder.LIZJ(1, getString(R.string.__res_0x7f11a687), new DialogInterface.OnClickListener() { // from class: X.0oHd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZJ(0, getString(R.string.__res_0x7f11a68a), new ACListenerS554S0100000_30(this, 55));
        builder.LIZLLL(0, true);
        builder.LJII();
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            a4();
        }
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        ExplainCardSettingsInfo explainCardSettingsInfo;
        if (intent != null && (explainCardSettingsInfo = (ExplainCardSettingsInfo) intent.getParcelableExtra("explain_card_info")) != null) {
            Y3().dl1(explainCardSettingsInfo);
        }
        super.onNewIntent(intent);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewFindViewById = this.b.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.b.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ExplainCardSettingDialog.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.i = interfaceC1469380oEP;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3973);
        getWindow().setGravity(80);
        getWindow().setLayout(-1, -2);
        overridePendingTransition(R.anim.slide_in_bottom, 0);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        ExplainCardSettingsInfo explainCardSettingsInfo = (ExplainCardSettingsInfo) intent.getParcelableExtra("explain_card_info");
        if (explainCardSettingsInfo != null) {
            Y3().dl1(explainCardSettingsInfo);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 466));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 467));
        ((C0BEL) Y3().i.getValue()).LIZ(this, new ALambdaS914S0100000_30(this, 876));
        Y3().al1().LIZ(this, new ALambdaS914S0100000_30(this, 877));
        ((C0BEL) Y3().d.getValue()).LIZ(this, new ALambdaS914S0100000_30(this, 878));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yn1), new ACListenerS67S0100000_30(this, 29));
        ((C0BEL) Y3().e.getValue()).LIZ(this, new ALambdaS914S0100000_30(this, 879));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fc6), new ACListenerS67S0100000_30(this, 30));
        ((C0BEL) Y3().f.getValue()).LIZ(this, new ALambdaS914S0100000_30(this, 880));
        ((C0BEL) Y3().g.getValue()).LIZ(this, new ALambdaS914S0100000_30(this, 875));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0qa_res_0x7f0aadf6), new ACListenerS67S0100000_30(this, 27));
        if (Y3().fl1()) {
            _$_findCachedViewById(R.id.x_j_res_0x7f0a9eb3).setVisibility(8);
        }
        int coexistComponent = X3().getCoexistComponent();
        if (coexistComponent != 0) {
            _$_findCachedViewById(R.id.x_j_res_0x7f0a9eb3).setAlpha(0.4f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.x_j_res_0x7f0a9eb3), new ACListenerS15S0001000_2(coexistComponent, 2));
            _$_findCachedViewById(R.id.f9g).setEnabled(false);
        }
        ((C0BEL) Y3().h.getValue()).LIZ(this, new ALambdaS914S0100000_30(this, 874));
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) _$_findCachedViewById(R.id.f9g);
        if (liveSwitchButton != null) {
            liveSwitchButton.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0oHG
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton2, boolean z) {
                    long j;
                    ExplainCardSettingViewModel explainCardSettingViewModelY3 = this.a.Y3();
                    explainCardSettingViewModelY3.gl1((C0BEL) explainCardSettingViewModelY3.h.getValue(), Boolean.valueOf(z));
                    ExplainCardSettingsInfo explainCardSettingsInfo2 = explainCardSettingViewModelY3.j;
                    ShelfCardInfo shelfCardInfoLJFF = null;
                    if (explainCardSettingsInfo2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                        explainCardSettingsInfo2 = null;
                    }
                    ExplainCardSettingsInfo explainCardSettingsInfo3 = explainCardSettingViewModelY3.j;
                    if (explainCardSettingsInfo3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                        explainCardSettingsInfo3 = null;
                    }
                    ShelfCardInfo shelfCardInfo = explainCardSettingsInfo3.b;
                    if (shelfCardInfo != null) {
                        if (z) {
                            j = 1;
                        } else {
                            j = 0;
                        }
                        shelfCardInfoLJFF = ShelfCardInfo.LJFF(shelfCardInfo, null, null, null, null, false, null, j, 0, null, null, null, 0, null, null, null, null, null, 0, 0, -8193, 7);
                    }
                    explainCardSettingViewModelY3.j = ExplainCardSettingsInfo.LIZ(explainCardSettingsInfo2, shelfCardInfoLJFF);
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cne), new ACListenerS67S0100000_30(this, 28));
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.root), new Runnable() { // from class: X.0oFb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OpenPlatformContext openPlatformContextLIZ = this.a.X3().LIZ();
                if (openPlatformContextLIZ != null) {
                    final C1470070oFW c1470070oFW = (C1470070oFW) openPlatformContextLIZ.LIZIZ(C1470070oFW.class);
                    C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD_SETTING_DIALOG);
                    c1470080oFXLIZIZ.LIZIZ();
                    C1470080oFX.LIZ(c1470080oFXLIZIZ, new InterfaceC1470130oFc<C1470080oFX>() { // from class: X.0oFZ
                        @Override // X.InterfaceC1470130oFc
                        public final void onFailure() {
                        }

                        @Override // X.InterfaceC1470130oFc
                        public final void LIZ(C1470080oFX timeline) {
                            String str;
                            Intrinsics.checkNotNullParameter(timeline, "timeline");
                            long jLIZLLL = timeline.LIZLLL("finish", "start");
                            long jLIZLLL2 = timeline.LIZLLL("view_created", "start");
                            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                            Pair[] pairArr = new Pair[5];
                            pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
                            if (c1470070oFW.getOpenPlatformContext().LJ()) {
                                str = "in_live";
                            } else {
                                str = "before_live";
                            }
                            pairArr[1] = TuplesKt.to("live_status", str);
                            pairArr[2] = TuplesKt.to("click_source", timeline.LJIIIIZZ(""));
                            pairArr[3] = TuplesKt.to("duration", String.valueOf(jLIZLLL));
                            pairArr[4] = TuplesKt.to("ui_init_duration", String.valueOf(jLIZLLL2));
                            iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_entrance_explain_setting_fp_cost", false, MapsKt__MapsKt.mutableMapOf(pairArr), Room.class);
                        }
                    });
                }
            }
        });
        C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD_SETTING_DIALOG).LJIIL(null, "view_created");
        ExplainCardSettingViewModel explainCardSettingViewModelY3 = Y3();
        explainCardSettingViewModelY3.getClass();
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1470280oFr.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        Disposable disposableLJFF = KtExtensionKt.LJFF(observableLIZIZ, new ALambdaS914S0100000_30(explainCardSettingViewModelY3, 885));
        Intrinsics.checkNotNullParameter(disposableLJFF, "<this>");
        explainCardSettingViewModelY3.a.LIZ(disposableLJFF);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root), new View.OnClickListener() { // from class: X.04eh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1192004eh.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1192004eh viewOnClickListenerC1192004eh, View view) {
                String simpleName;
                viewOnClickListenerC1192004eh.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1192004eh.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.ExplainCardSettingDialog$onCreate$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_explaincardsetting_ExplainCardSettingDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        OpenPlatformContext openPlatformContextLIZ = X3().LIZ();
        if (openPlatformContextLIZ != null) {
            ((AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportExplainCardSettingShow();
        }
        OpenPlatformContext openPlatformContextLIZ2 = X3().LIZ();
        if (openPlatformContextLIZ2 != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
            String strZk1 = Y3().Zk1();
            if (strZk1 == null) {
                strZk1 = "";
            }
            anchorMiniAppAppLogContextService.reportAnchorExplainCardSettingsShow(strZk1);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ExplainCardSettingDialog.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0104  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r14, int r15, android.content.Intent r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingDialog.onActivityResult(int, int, android.content.Intent):void");
    }
}
