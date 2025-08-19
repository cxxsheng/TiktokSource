package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.AbstractC1443570nYm;
import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C05F3;
import X.C0PRG;
import X.C0PS8;
import X.C0PU0;
import X.C0PV1;
import X.C0PV5;
import X.C0PVZ;
import X.C0PWB;
import X.C0PWP;
import X.C0XNL;
import X.C1621630sBy;
import X.C269950AbG;
import X.C297850BfA;
import X.C668970Q5s;
import X.C909610ZfY;
import X.InterfaceC1162704Zy;
import X.InterfaceC649050PRc;
import X.InterfaceC649360PSh;
import X.InterfaceC649440PSp;
import X.InterfaceC649820PUb;
import X.InterfaceC650530PWu;
import X.InterfaceC659110PmU;
import Y.ACListenerS46S0110000_15;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui.KtvRoomChallengeViewWrapper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMvSingerInfoView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvMvControlAreaWidget extends MiddlewareRoomWidget implements View.OnClickListener {
    public final KtvRoomViewModel a;
    public final KtvContext b;
    public final InterfaceC649440PSp c;
    public View d;
    public TextView e;
    public KtvMvSingerInfoView f;
    public TextView g;
    public TextView h;
    public View i;
    public View j;
    public ImageView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f6765m;
    public ImageView n;
    public View o;
    public ImageView p;
    public final CompositeDisposable q;
    public final C0PV5 r;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3da1;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean isAnchor() {
        C0PV5 c0pv5 = this.r;
        if (c0pv5 == null || !c0pv5.isAnchor()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        if (!this.q.isDisposed()) {
            this.q.dispose();
        }
        InterfaceC649440PSp interfaceC649440PSp = this.c;
        if (interfaceC649440PSp != null) {
            interfaceC649440PSp.onDestroy();
        }
        super.onDestroy();
    }

    public final boolean th() {
        KtvModeOrderSongDataContext.f.getClass();
        InterfaceC659110PmU interfaceC659110PmULJ = KtvModeOrderSongDataContext.Companion.LJ();
        if (interfaceC659110PmULJ != null && interfaceC659110PmULJ.Im()) {
            return true;
        }
        return false;
    }

    public final void Kg() {
        View view = null;
        if (th()) {
            View view2 = this.i;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mKtvDressYellowDot");
            } else {
                view = view2;
            }
            view.setVisibility(0);
        } else {
            View view3 = this.i;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mKtvDressYellowDot");
            } else {
                view = view3;
            }
            view.setVisibility(8);
        }
        xh(C269950AbG.LJ(this.b));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Disposable disposableSubscribe;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Disposable disposableSubscribe2;
        NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData;
        NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData2;
        super.onCreate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n1h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n1f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = textView;
        C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> value = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderSongBtn");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 627)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n1k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        KtvMvSingerInfoView ktvMvSingerInfoView = (KtvMvSingerInfoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = ktvMvSingerInfoView;
        if (ktvMvSingerInfoView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerInfoView");
            ktvMvSingerInfoView = null;
        }
        ktvMvSingerInfoView.setKtvContext(this.b);
        KtvMvSingerInfoView ktvMvSingerInfoView2 = this.f;
        if (ktvMvSingerInfoView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerInfoView");
            ktvMvSingerInfoView2 = null;
        }
        ktvMvSingerInfoView2.D1(this, this.a, this.q);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n1w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n1s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.nzq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.nx0);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n0__res_0x7f0a5dbf);
        this.p = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n09);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n3h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n1n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.k = imageView2;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerOriginBtn");
            imageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n1p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.l = imageView3;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerStopBtn");
            imageView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n1l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        ImageView imageView4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.f6765m = imageView4;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerNextBtn");
            imageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.n1q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        ImageView imageView5 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.n = imageView5;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerToneBtn");
            imageView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, this);
        RxUtilKt.LIZIZ(this.b.gl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 626), 280)), this.q);
        if (isAnchor() || KtvUtilsKt.LJ()) {
            ImageView imageView6 = this.k;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerOriginBtn");
                imageView6 = null;
            }
            imageView6.setVisibility(8);
        }
        KtvRoomViewModel ktvRoomViewModel = this.a;
        if (ktvRoomViewModel != null && (nextLiveData2 = ktvRoomViewModel.k) != null) {
            nextLiveData2.observe(this, new AObjectS153S0100000_15(this, 167));
        }
        KtvRoomViewModel ktvRoomViewModel2 = this.a;
        if (ktvRoomViewModel2 != null && (nextLiveData = ktvRoomViewModel2.k) != null) {
            value = nextLiveData.getValue();
        }
        Lg(value);
        if (!isAnchor() && (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe2 = observableObserveCurrentUserAttr.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 628), 280))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.q);
        }
        Observable<AbstractC1443570nYm<Long>> observableOnValueChanged = this.b.hl1().onValueChanged();
        if (observableOnValueChanged != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 629), 280))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.q);
        }
        Kg();
        if (C668970Q5s.LJIILJJIL() && !(this.b.h.a instanceof C0PV1)) {
            uh(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, KtvMvControlAreaWidget.class.getName());
            Ig(this, view);
        }
    }

    public final void Jg(boolean z) {
        Activity activity = C0PS8.LIZ.get();
        if (activity == null) {
            activity = this.context;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(activity, 0);
        builder.LIZ.LIZ = 7;
        builder.LJI(R.string.__res_0x7f119e79);
        builder.LIZIZ(1, R.string.__res_0x7f119ea0, new DialogInterface.OnClickListener() { // from class: X.0PSq
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZIZ(0, R.string.__res_0x7f119ea1, new ACListenerS46S0110000_15(z, this, 0));
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJ = false;
        c297850BfA.LJIIJJI = false;
        builder.LJII();
    }

    public final void uh(boolean z) {
        int i;
        TextView textView = this.e;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderSongBtn");
            textView = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        if (z) {
            View view = this.i;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mKtvDressYellowDot");
                view = null;
            }
            view.setAlpha(1.0f);
            TextView textView3 = this.h;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
            } else {
                textView2 = textView3;
            }
            textView2.setAlpha(1.0f);
            return;
        }
        View view2 = this.i;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mKtvDressYellowDot");
            view2 = null;
        }
        view2.setAlpha(0.0f);
        TextView textView4 = this.h;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
        } else {
            textView2 = textView4;
        }
        textView2.setAlpha(0.0f);
    }

    public final void wh(boolean z) {
        int i;
        MusicPanel musicPanelLIZIZ;
        C0PVZ curState;
        if (z) {
            i = R.drawable.__res_0x7f086e01;
        } else {
            i = R.drawable.__res_0x7f086e00;
        }
        ImageView imageView = this.k;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerOriginBtn");
            imageView = null;
        }
        imageView.setImageResource(i);
        KtvRoomViewModel ktvRoomViewModel = this.a;
        if (ktvRoomViewModel != null && (curState = ktvRoomViewModel.getCurState()) != null) {
            musicPanelLIZIZ = curState.LIZIZ();
        } else {
            musicPanelLIZIZ = null;
        }
        if (!z && musicPanelLIZIZ != null && !com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIZI(musicPanelLIZIZ)) {
            ImageView imageView3 = this.k;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerOriginBtn");
            } else {
                imageView2 = imageView3;
            }
            imageView2.setAlpha(0.5f);
            return;
        }
        ImageView imageView4 = this.k;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerOriginBtn");
        } else {
            imageView2 = imageView4;
        }
        imageView2.setAlpha(1.0f);
    }

    public final void xh(int i) {
        TextView textView = null;
        if (th()) {
            TextView textView2 = this.h;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        if (i > 0) {
            String strValueOf = String.valueOf(i);
            if (i > 99) {
                strValueOf = "99+";
            }
            TextView textView3 = this.h;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
                textView3 = null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.h;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
            } else {
                textView = textView4;
            }
            textView.setText(strValueOf);
            return;
        }
        TextView textView5 = this.h;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
            textView5 = null;
        }
        textView5.setText("0");
        TextView textView6 = this.h;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
        } else {
            textView = textView6;
        }
        textView.setVisibility(8);
    }

    public final void vh(boolean z) {
        KtvContext.L1.getClass();
        boolean zFl1 = C0PWP.LJI().Fl1();
        ImageView imageView = null;
        if (z) {
            KtvMvSingerInfoView ktvMvSingerInfoView = this.f;
            if (ktvMvSingerInfoView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerInfoView");
                ktvMvSingerInfoView = null;
            }
            ktvMvSingerInfoView.setSingingInfoVisibility(false);
        } else {
            KtvMvSingerInfoView ktvMvSingerInfoView2 = this.f;
            if (ktvMvSingerInfoView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerInfoView");
                ktvMvSingerInfoView2 = null;
            }
            ktvMvSingerInfoView2.setSingingInfoVisibility(true);
        }
        if (zFl1) {
            if (z) {
                ImageView imageView2 = this.l;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSingerStopBtn");
                    imageView2 = null;
                }
                imageView2.setVisibility(8);
                ImageView imageView3 = this.f6765m;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSingerNextBtn");
                    imageView3 = null;
                }
                imageView3.setVisibility(8);
                ImageView imageView4 = this.k;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSingerOriginBtn");
                } else {
                    imageView = imageView4;
                }
                imageView.setVisibility(8);
                return;
            }
            ImageView imageView5 = this.l;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerStopBtn");
                imageView5 = null;
            }
            imageView5.setVisibility(0);
            ImageView imageView6 = this.f6765m;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerNextBtn");
                imageView6 = null;
            }
            imageView6.setVisibility(0);
            if (!isAnchor() && !KtvUtilsKt.LJ()) {
                ImageView imageView7 = this.k;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSingerOriginBtn");
                } else {
                    imageView = imageView7;
                }
                imageView.setVisibility(0);
                return;
            }
            ImageView imageView8 = this.k;
            if (imageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerOriginBtn");
            } else {
                imageView = imageView8;
            }
            imageView.setVisibility(8);
            return;
        }
        if (!isAnchor() && !KtvUtilsKt.LJ()) {
            return;
        }
        if (z) {
            ImageView imageView9 = this.p;
            if (imageView9 != null) {
                imageView9.setVisibility(8);
            }
        } else {
            ImageView imageView10 = this.p;
            if (imageView10 != null) {
                imageView10.setVisibility(0);
            }
        }
        ImageView imageView11 = this.k;
        if (imageView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerOriginBtn");
        } else {
            imageView = imageView11;
        }
        imageView.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg(X.C909610ZfY<? extends X.C0PVZ, ? extends X.AbstractC650090PVc, ? extends X.AbstractC650250PVs> r13) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvMvControlAreaWidget.Lg(X.0ZfY):void");
    }

    public static void Ig(KtvMvControlAreaWidget ktvMvControlAreaWidget, View view) {
        C0PVZ curState;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl1;
        InterfaceC649820PUb value;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value2;
        C0PVZ curState2;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl12;
        InterfaceC649820PUb value3;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl12;
        InterfaceC649360PSh value4;
        MusicPanel musicPanelLIZIZ;
        boolean z;
        boolean zLJIJJLI;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl13;
        InterfaceC649820PUb value5;
        int i;
        C0PVZ curState3;
        ktvMvControlAreaWidget.getClass();
        String simpleName = null;
        if (view != null) {
            Integer numValueOf = Integer.valueOf(view.getId());
            boolean zLJIJJLI2 = false;
            if (numValueOf != null) {
                if (numValueOf.intValue() == R.id.n1n) {
                    KtvRoomViewModel ktvRoomViewModel = ktvMvControlAreaWidget.a;
                    if (ktvRoomViewModel != null && (curState3 = ktvRoomViewModel.getCurState()) != null) {
                        musicPanelLIZIZ = curState3.LIZIZ();
                    } else {
                        musicPanelLIZIZ = null;
                    }
                    InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
                    if (interfaceC650530PWuLIZLLL != null && interfaceC650530PWuLIZLLL.LJIJJLI()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (KtvUtilsKt.LJIIIIZZ(musicPanelLIZIZ)) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f114fb5));
                    } else if (musicPanelLIZIZ != null && !com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIZI(musicPanelLIZIZ)) {
                        if (z) {
                            i = R.string.__res_0x7f119e80;
                        } else {
                            i = R.string.__res_0x7f119e82;
                        }
                        ToastUtil.centerToast(i);
                    } else {
                        KtvContext ktvContext = ktvMvControlAreaWidget.b;
                        if (ktvContext != null && (interfaceC1162704ZyVl13 = ktvContext.vl1()) != null && (value5 = interfaceC1162704ZyVl13.getValue()) != null) {
                            value5.uB(true ^ z);
                        }
                        InterfaceC649050PRc value6 = ktvMvControlAreaWidget.b.tl1().getValue();
                        if (value6 != null) {
                            InterfaceC650530PWu interfaceC650530PWuLIZLLL2 = KSongTuningPanelHelperKt.LIZLLL();
                            if (interfaceC650530PWuLIZLLL2 != null) {
                                zLJIJJLI = interfaceC650530PWuLIZLLL2.LJIJJLI();
                            } else {
                                zLJIJJLI = false;
                            }
                            value6.LIZLLL(zLJIJJLI);
                        }
                        InterfaceC650530PWu interfaceC650530PWuLIZLLL3 = KSongTuningPanelHelperKt.LIZLLL();
                        if (interfaceC650530PWuLIZLLL3 != null) {
                            zLJIJJLI2 = interfaceC650530PWuLIZLLL3.LJIJJLI();
                        }
                        ktvMvControlAreaWidget.wh(zLJIJJLI2);
                    }
                } else if (numValueOf.intValue() == R.id.n1p) {
                    KtvContext ktvContext2 = ktvMvControlAreaWidget.b;
                    if (ktvContext2 != null && (interfaceC1162704ZyOl12 = ktvContext2.ol1()) != null && (value4 = interfaceC1162704ZyOl12.getValue()) != null) {
                        curState2 = value4.getCurState();
                    } else {
                        curState2 = null;
                    }
                    boolean z2 = curState2 instanceof C0PWB;
                    KtvContext ktvContext3 = ktvMvControlAreaWidget.b;
                    if (ktvContext3 != null && (interfaceC1162704ZyVl12 = ktvContext3.vl1()) != null && (value3 = interfaceC1162704ZyVl12.getValue()) != null) {
                        value3.n5(!z2);
                    }
                } else if (numValueOf.intValue() == R.id.n1l) {
                    ktvMvControlAreaWidget.Jg(true);
                } else if (numValueOf.intValue() == R.id.n1q) {
                    ktvMvControlAreaWidget.b.zl1().LIZ(new C0PU0("control", true, null));
                    C0PRG.LIZIZ.getClass();
                    C0PRG.LJJIIJZLJL("half_mv");
                } else if (numValueOf.intValue() == R.id.n0__res_0x7f0a5dbf) {
                    KtvContext ktvContext4 = ktvMvControlAreaWidget.b;
                    if (ktvContext4 != null && (interfaceC1162704ZyOl1 = ktvContext4.ol1()) != null && (value2 = interfaceC1162704ZyOl1.getValue()) != null) {
                        curState = value2.getCurState();
                    } else {
                        curState = null;
                    }
                    boolean z3 = curState instanceof C0PWB;
                    KtvContext ktvContext5 = ktvMvControlAreaWidget.b;
                    if (ktvContext5 != null && (interfaceC1162704ZyVl1 = ktvContext5.vl1()) != null && (value = interfaceC1162704ZyVl1.getValue()) != null) {
                        value.n5(!z3);
                    }
                } else if (numValueOf.intValue() == R.id.n09) {
                    ktvMvControlAreaWidget.Jg(false);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(ktvMvControlAreaWidget.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.w.KtvMvControlAreaWidget", "com_bytedance_android_livesdk_ktvimpl_ktvroom_widget_KtvMvControlAreaWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public KtvMvControlAreaWidget(KtvRoomViewModel ktvRoomViewModel, KtvContext ktvContext, KtvRoomChallengeViewWrapper ktvRoomChallengeViewWrapper) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        this.a = ktvRoomViewModel;
        this.b = ktvContext;
        this.c = ktvRoomChallengeViewWrapper;
        this.q = new CompositeDisposable();
        this.r = ktvContext.fl1().getValue();
    }
}
