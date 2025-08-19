package X;

import Y.ACListenerS41S0100000_3;
import Y.AObjectS14S0100001_14;
import Y.AObjectS152S0100000_14;
import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.core.utils.StatusBarFontTool;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NZ3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NZ3 extends ECShopBasePresenter implements ByteXGenericLifecycleObserver {
    public Boolean A;
    public View B;
    public final IECPlayerHostService r;
    public Float s;

    /* renamed from: t, reason: collision with root package name */
    public CoordinatorLayout f1856t;
    public View u;
    public ViewGroup v;
    public View w;
    public View x;
    public boolean y;
    public ImmersionBar z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void Q0() {
        Boolean bool = this.A;
        if (bool == null) {
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (isFullScreen()) {
                IECPlayerHostService iECPlayerHostService = this.r;
                if (iECPlayerHostService != null) {
                    iECPlayerHostService.pauseVideoPlaying();
                    return;
                }
                return;
            }
            IECPlayerHostService iECPlayerHostService2 = this.r;
            if (iECPlayerHostService2 != null) {
                iECPlayerHostService2.recoverVideo();
            }
            IECPlayerHostService iECPlayerHostService3 = this.r;
            if (iECPlayerHostService3 == null) {
                return;
            }
            iECPlayerHostService3.recoverAudio();
            return;
        }
        IECPlayerHostService iECPlayerHostService4 = this.r;
        if (iECPlayerHostService4 == null) {
            return;
        }
        iECPlayerHostService4.pauseVideoPlaying();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        IECPlayerHostService iECPlayerHostService;
        if (Intrinsics.areEqual(this.A, Boolean.FALSE) && !C0() && (iECPlayerHostService = this.r) != null) {
            iECPlayerHostService.interruptResumePlayerOnResume(true, getQContext().context());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (!isFullScreen() && !C0()) {
            d0().p2.LJII(false);
        }
        boolean statusBarDarkFont = d0().f.getStatusBarDarkFont();
        Activity activityO0 = o0();
        StatusBarFontTool.INSTANCE.trySetStatusBar(activityO0, activityO0.getWindow(), statusBarDarkFont);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Unit unit;
        super.onUnBind();
        d0().p2.LIZJ(false);
        try {
            ImmersionBar immersionBar = this.z;
            if (immersionBar != null) {
                immersionBar.destroy();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.pre.ecs23", "ounbi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.z = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Boolean boolValueOf;
        IECPlayerHostService iECPlayerHostService;
        Boolean bool = this.A;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            if (Intrinsics.areEqual(d0().l4.getValue(), bool2)) {
                IECPlayerHostService iECPlayerHostService2 = this.r;
                if (iECPlayerHostService2 != null) {
                    iECPlayerHostService2.tryPlayCurrentAweme();
                }
            } else {
                IECPlayerHostService iECPlayerHostService3 = this.r;
                if (iECPlayerHostService3 != null) {
                    iECPlayerHostService3.interruptResumePlayerOnResume(false, getQContext().context());
                }
            }
            IECPlayerHostService iECPlayerHostService4 = this.r;
            if (iECPlayerHostService4 != null) {
                boolValueOf = Boolean.valueOf(iECPlayerHostService4.isPlaying());
            } else {
                boolValueOf = null;
            }
            if (!C337620D5h.LJIIIIZZ(boolValueOf) && (iECPlayerHostService = this.r) != null) {
                iECPlayerHostService.recoverVideo();
            }
            IECPlayerHostService iECPlayerHostService5 = this.r;
            if (iECPlayerHostService5 != null) {
                iECPlayerHostService5.recoverAudio();
            }
        }
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            iAdapterService.cancelMuteLiveRoom();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Boolean boolValueOf;
        if (!isFullScreen()) {
            d0().p2.LIZJ(true);
        } else {
            C602640Ndb c602640Ndb = d0().p2;
            if (c602640Ndb.LJFF()) {
                C602640Ndb.LJIIIZ(c602640Ndb, true, false, 2);
            } else {
                c602640Ndb.LIZJ(true);
            }
        }
        Q0();
        if (isFullScreen()) {
            d0().p2.LJII(true);
        } else {
            d0().p2.LIZ();
        }
        if (this.A == null) {
            IECPlayerHostService iECPlayerHostService = this.r;
            if (iECPlayerHostService != null) {
                boolValueOf = Boolean.valueOf(iECPlayerHostService.isPlaying());
            } else {
                boolValueOf = null;
            }
            this.A = Boolean.valueOf(C337620D5h.LJIIIIZZ(boolValueOf));
        }
    }

    public final void M0() {
        int i;
        float fS0 = s0();
        float fR0 = r0(0.5f);
        boolean zB0 = B0();
        boolean z = true;
        float f = 1 - fS0;
        Unit unit = null;
        if (this.w == null) {
            ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(getQContext().context());
            ViewGroup viewGroup = this.v;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipsContainer");
                viewGroup = null;
            }
            View view = shoppingAsyncInflater.getView(R.layout.__res_0x7f0d0ead, viewGroup, false);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -1526726656});
            gradientDrawable.setGradientType(0);
            C363000E4x.LJ(view, gradientDrawable);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04fA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1194904fA.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1194904fA viewOnClickListenerC1194904fA, View view2) {
                    String simpleName;
                    viewOnClickListenerC1194904fA.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1194904fA.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopCroppedStyleRooterpresenterWhite$adjustInfoGroupAndSlideElements$1$2", "com_bytedance_android_shopping_store_home_presenter_ECShopCroppedStyleRooterpresenterWhite$adjustInfoGroupAndSlideElements$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            ViewGroup viewGroup2 = this.v;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipsContainer");
                viewGroup2 = null;
            }
            viewGroup2.addView(view);
            this.w = view;
        }
        View view2 = this.w;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slideTips");
            view2 = null;
        }
        view2.setAlpha(f);
        View view3 = this.w;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slideTips");
            view3 = null;
        }
        if (fS0 >= 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        view3.setVisibility(i);
        try {
            if (d0().f.getStatusBarDarkFont()) {
                ImmersionBar immersionBar = this.z;
                if (immersionBar != null) {
                    if (zB0) {
                        z = false;
                    }
                    immersionBar.statusBarDarkFont(z);
                    immersionBar.init();
                    unit = Unit.INSTANCE;
                }
            } else {
                ImmersionBar immersionBar2 = this.z;
                if (immersionBar2 != null) {
                    if (fR0 <= 0.0f || zB0) {
                        z = false;
                    }
                    immersionBar2.statusBarDarkFont(z);
                    immersionBar2.init();
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.pre.ecs23", "adjigrandslele", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public C0NZ3(Fragment fragment) {
        super(fragment);
        this.r = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostPlayerService();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        DialogFragment dialogFragment;
        Object objCreateFailure;
        if (!e0()) {
            return;
        }
        Fragment parentFragment = this.a;
        CoordinatorLayout coordinatorLayout = null;
        if (parentFragment instanceof InterfaceC603750NfO) {
            if (parentFragment != null) {
                parentFragment = parentFragment.getParentFragment();
            } else {
                parentFragment = null;
            }
        }
        if ((parentFragment instanceof DialogFragment) && (dialogFragment = (DialogFragment) parentFragment) != null) {
            try {
                objCreateFailure = ImmersionBar.with(dialogFragment);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.pre.ecs23", "obi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            this.z = (ImmersionBar) objCreateFailure;
        }
        this.f1856t = (CoordinatorLayout) getQuery().find(R.id.g83).view();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_w_res_0x7f0a32c5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getQuery().find(R.id.g_x_res_0x7f0a32c6).view();
        view.setAlpha(0.0f);
        this.u = view;
        this.x = getQuery().find(R.id.g_m).view();
        this.v = (ViewGroup) getQuery().find(R.id.g_k).view();
        d0().x1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 71), false);
        SharedUtils.Companion companion = SharedUtils.Companion;
        float screen_height = (companion.getSCREEN_HEIGHT() - companion.getPREFERRED_DIALOG_HEIGHT()) + C357840Dtj.LIZIZ(16);
        View view2 = this.x;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topbarView");
            view2 = null;
        }
        view2.setY(screen_height);
        d0().x1.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS14S0100001_14(this, screen_height, 5), false);
        getQuery().find(R.id.g___res_0x7f0a32d3).gone();
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 198), false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g2__res_0x7f0a3196);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C0DU9.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, ((((Number) this.o.getValue()).intValue() - companion.getPREFERRED_DIALOG_HEIGHT()) - C357840Dtj.LIZIZ(16)) - C357840Dtj.LIZIZ(80));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS41S0100000_3(this, 253));
        }
        M0();
        d0().k4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 199), false);
        if (!D0()) {
            CoordinatorLayout coordinatorLayout2 = this.f1856t;
            if (coordinatorLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinatorLayout");
            } else {
                coordinatorLayout = coordinatorLayout2;
            }
            C0DU9.LJ(coordinatorLayout, false, 0, 0, 0, 0);
        }
        d0().f7289t.LIZIZ(i0(), new AObjectS152S0100000_14(this, CameraPositionSearchWaitTime.DEFAULT), false);
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 201), false);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 202), false);
        E0().addObserver(this);
    }
}
