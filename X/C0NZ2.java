package X;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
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
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NZ2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NZ2 extends ECShopBasePresenter implements ByteXGenericLifecycleObserver {
    public ImmersionBar A;
    public Boolean B;
    public C0NZ6 C;
    public View D;
    public final IECPlayerHostService r;
    public Float s;

    /* renamed from: t, reason: collision with root package name */
    public CoordinatorLayout f1855t;
    public View u;
    public ViewGroup v;
    public View w;
    public ViewGroup x;
    public View y;
    public boolean z;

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
        Boolean bool = this.B;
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
        if (Intrinsics.areEqual(this.B, Boolean.FALSE) && !C0() && (iECPlayerHostService = this.r) != null) {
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
            ImmersionBar immersionBar = this.A;
            if (immersionBar != null) {
                immersionBar.destroy();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.pre.ECShopCroppedStyleRootPresenterV2", "ounbi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.A = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Boolean boolValueOf;
        IECPlayerHostService iECPlayerHostService;
        Boolean bool = this.B;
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
        if (this.B == null) {
            IECPlayerHostService iECPlayerHostService = this.r;
            if (iECPlayerHostService != null) {
                boolValueOf = Boolean.valueOf(iECPlayerHostService.isPlaying());
            } else {
                boolValueOf = null;
            }
            this.B = Boolean.valueOf(C337620D5h.LJIIIIZZ(boolValueOf));
        }
    }

    public final void M0() {
        GradientDrawable gradientDrawable;
        Integer value = d0().x2.getValue();
        boolean z = false;
        if (value != null && value.intValue() != 0) {
            float fS0 = s0();
            float fR0 = r0(0.5f);
            z0();
            if (T()) {
                w0();
            }
            I0();
            Integer value2 = d0().I4.getValue();
            if (value2 != null) {
                value2.intValue();
            }
            boolean zB0 = B0();
            float f = 1 - fS0;
            int i = 857085987;
            int i2 = 4;
            Unit unit = null;
            if (this.w == null) {
                View view = new View(getQContext().context());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(32), C357840Dtj.LIZIZ(4));
                layoutParams.gravity = 49;
                layoutParams.topMargin = C357840Dtj.LIZIZ(7);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(857085987);
                gradientDrawable2.setCornerRadius(DimensUtilKt.getDpFloat(4));
                int i3 = C363000E4x.LIZ;
                view.setBackground(gradientDrawable2);
                ViewGroup viewGroup = this.v;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoGroupAreaContainer");
                    viewGroup = null;
                }
                viewGroup.addView(view);
                this.w = view;
            }
            View view2 = this.w;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slideIndicator");
                view2 = null;
            }
            Drawable background = view2.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                if (zB0) {
                    i = -1;
                }
                gradientDrawable.setColor(i);
            }
            View view3 = this.w;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slideIndicator");
                view3 = null;
            }
            view3.setAlpha(f);
            if (this.y == null) {
                ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(getQContext().context());
                ViewGroup viewGroup2 = this.x;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tipsContainer");
                    viewGroup2 = null;
                }
                View view4 = shoppingAsyncInflater.getView(R.layout.__res_0x7f0d0ead, viewGroup2, false);
                GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -1526726656});
                gradientDrawable3.setGradientType(0);
                C363000E4x.LJ(view4, gradientDrawable3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new View.OnClickListener() { // from class: X.04f9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        ViewEventTracker.onViewClick(view5);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view5);
                        } else {
                            OperateMonitor.onClick(view5, ViewOnClickListenerC1194804f9.class.getName());
                            LIZ(this, view5);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1194804f9 viewOnClickListenerC1194804f9, View view5) {
                        String simpleName;
                        viewOnClickListenerC1194804f9.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1194804f9.toString());
                                sb.append(',');
                                if (view5 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view5.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopCroppedStyleRootPresenterV2$adjustInfoGroupAndSlideElements$2$2", "com_bytedance_android_shopping_store_home_presenter_ECShopCroppedStyleRootPresenterV2$adjustInfoGroupAndSlideElements$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                ViewGroup viewGroup3 = this.x;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tipsContainer");
                    viewGroup3 = null;
                }
                viewGroup3.addView(view4);
                this.y = view4;
            }
            View view5 = this.y;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slideTips");
                view5 = null;
            }
            view5.setAlpha(f);
            View view6 = this.y;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slideTips");
                view6 = null;
            }
            if (fS0 < 1.0f) {
                i2 = 0;
            }
            view6.setVisibility(i2);
            try {
                if (d0().f.getStatusBarDarkFont()) {
                    ImmersionBar immersionBar = this.A;
                    if (immersionBar != null) {
                        immersionBar.statusBarDarkFont(!zB0);
                        immersionBar.init();
                        unit = Unit.INSTANCE;
                    }
                } else {
                    ImmersionBar immersionBar2 = this.A;
                    if (immersionBar2 != null) {
                        if (fR0 > 0.0f && !zB0) {
                            z = true;
                        }
                        immersionBar2.statusBarDarkFont(z);
                        immersionBar2.init();
                        unit = Unit.INSTANCE;
                    }
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.pre.ECShopCroppedStyleRootPresenterV2", "adjigrandslele", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public C0NZ2(Fragment fragment) {
        super(fragment);
        this.r = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostPlayerService();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01f1 A[PHI: r0
      0x01f1: PHI (r0v49 java.lang.Object) = (r0v42 java.lang.Object), (r0v51 java.lang.Object) binds: [B:73:0x0223, B:60:0x01ef] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NZ2.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
