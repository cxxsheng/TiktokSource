package X;

import X.C0XNL;
import X.C1AM2;
import X.C1DRD;
import Y.ACListenerS531S0100000_2;
import Y.ACListenerS82S0100000_46;
import Y.AObjectS154S0100000_16;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.internal.CheckableImageButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoSpeedViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* renamed from: X.1AM2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AM2 extends AbstractC693030R0g implements BaseJediView {
    public C1AM3 a;
    public VECutVideoPresenter b;
    public C1AL9 c;
    public TextView d;
    public ImageView e;
    public CheckableImageButton f;
    public ImageView g;
    public CutVideoBottomBarViewModel h;
    public CutVideoViewModel i;
    public VideoEditViewModel j;
    public CutVideoListViewModel k;
    public CutVideoSpeedViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public CutMultiVideoViewModel f4570m;
    public CutVideoEditViewModel n;

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final C1AL9 LLJJIJIIJIL() {
        C1AL9 c1al9 = this.c;
        if (c1al9 != null) {
            return c1al9;
        }
        Intrinsics.throwUninitializedPropertyAccessException("previewEditCallback");
        return null;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity).LIZ(CutVideoBottomBarViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.h = (CutVideoBottomBarViewModel) jediViewModelLIZ;
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ((FragmentActivity) activity2).LIZ(CutVideoViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        this.i = (CutVideoViewModel) jediViewModelLIZ2;
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.j = (VideoEditViewModel) ViewModelProviders.of((FragmentActivity) activity3).get(VideoEditViewModel.class);
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ3 = C1AO0.LIZ((FragmentActivity) activity4).LIZ(CutVideoListViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ3, "get(...)");
        this.k = (CutVideoListViewModel) jediViewModelLIZ3;
        Activity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ4 = C1AO0.LIZ((FragmentActivity) activity5).LIZ(CutVideoSpeedViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ4, "get(...)");
        this.l = (CutVideoSpeedViewModel) jediViewModelLIZ4;
        Activity activity6 = getActivity();
        Intrinsics.checkNotNull(activity6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f4570m = (CutMultiVideoViewModel) ViewModelProviders.of((FragmentActivity) activity6).get(CutMultiVideoViewModel.class);
        Activity activity7 = getActivity();
        Intrinsics.checkNotNull(activity7, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ5 = C1AO0.LIZ((FragmentActivity) activity7).LIZ(CutVideoEditViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ5, "get(...)");
        this.n = (CutVideoEditViewModel) jediViewModelLIZ5;
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel = this.h;
        ImageView imageView = null;
        if (cutVideoBottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel = null;
        }
        selectNonNullSubscribe(cutVideoBottomBarViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoBottomBarState) obj).getSelectTime();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 105));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel2 = this.h;
        if (cutVideoBottomBarViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel2 = null;
        }
        selectNonNullSubscribe(cutVideoBottomBarViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoBottomBarState) obj).getSpeedVisible();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 106));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel3 = this.h;
        if (cutVideoBottomBarViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel3 = null;
        }
        selectNonNullSubscribe(cutVideoBottomBarViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoBottomBarState) obj).getSpeedChecked();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 107));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel4 = this.h;
        if (cutVideoBottomBarViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel4 = null;
        }
        selectNonNullSubscribe(cutVideoBottomBarViewModel4, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoBottomBarState) obj).getRotateVisible();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 108));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel5 = this.h;
        if (cutVideoBottomBarViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel5 = null;
        }
        selectNonNullSubscribe(cutVideoBottomBarViewModel5, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoBottomBarState) obj).getDeleteVisible();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 101));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel6 = this.h;
        if (cutVideoBottomBarViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel6 = null;
        }
        selectNonNullSubscribe(cutVideoBottomBarViewModel6, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoBottomBarState) obj).getSpeedEnable();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 102));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel7 = this.h;
        if (cutVideoBottomBarViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel7 = null;
        }
        selectNonNullSubscribe(cutVideoBottomBarViewModel7, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoBottomBarState) obj).getRotateEnable();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 103));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel8 = this.h;
        if (cutVideoBottomBarViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel8 = null;
        }
        selectNonNullSubscribe(cutVideoBottomBarViewModel8, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoBottomBarState) obj).getDeleteEnable();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 104));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel9 = this.h;
        if (cutVideoBottomBarViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel9 = null;
        }
        ((LiveData) cutVideoBottomBarViewModel9.a.getValue()).observe(this, new AObjectS154S0100000_16(this, 13));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel10 = this.h;
        if (cutVideoBottomBarViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel10 = null;
        }
        ((LiveData) cutVideoBottomBarViewModel10.b.getValue()).observe(this, new AObjectS182S0100000_46(this, 201));
        CutVideoViewModel cutVideoViewModel = this.i;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (!cutVideoViewModel.fl1()) {
            ImageView imageView2 = this.e;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRotate");
                imageView2 = null;
            }
            boolean z = false;
            imageView2.setVisibility(0);
            VideoEditViewModel videoEditViewModel = this.j;
            if (videoEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel = null;
            }
            if (videoEditViewModel.Zk1()) {
                VideoEditViewModel videoEditViewModel2 = this.j;
                if (videoEditViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                    videoEditViewModel2 = null;
                }
                VideoSegment videoSegment = videoEditViewModel2.bl1().get(0);
                CutVideoBottomBarViewModel cutVideoBottomBarViewModel11 = this.h;
                if (cutVideoBottomBarViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
                    cutVideoBottomBarViewModel11 = null;
                }
                CutVideoViewModel cutVideoViewModel2 = this.i;
                if (cutVideoViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                    cutVideoViewModel2 = null;
                }
                if (!cutVideoViewModel2.dl1().LIZJ && !cutVideoViewModel2.dl1().LJIIJ && cutVideoViewModel2.dl1().LJIIJJI == null && C1ALL.LIZ(videoSegment)) {
                    z = true;
                }
                cutVideoBottomBarViewModel11.getClass();
                cutVideoBottomBarViewModel11.setState(new ALambdaS49S0010000_46(z, 12));
            }
        }
        ImageView imageView3 = this.g;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDelete");
            imageView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarScene$initListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, CutVideoBottomBarScene$initListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(CutVideoBottomBarScene$initListener$1 cutVideoBottomBarScene$initListener$1, View view) {
                C1AM2 c1am2 = cutVideoBottomBarScene$initListener$1.a;
                ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(c1am2, 967);
                Activity activity8 = c1am2.getActivity();
                String simpleName = null;
                if (activity8 != null) {
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZ = activity8.getString(R.string.__res_0x7f11233c);
                    c1drd.LIZ(activity8.getString(R.string.__res_0x7f115eb2), null);
                    c1drd.LIZIZ(activity8.getString(R.string.__res_0x7f11230c), new ACListenerS531S0100000_2(aLambdaS877S0100000_46, 34));
                    CreativeStyleDialogFactory.LIZ(activity8, 1203, c1drd).show();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(cutVideoBottomBarScene$initListener$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sce.CutVideoBottomBarScene$initListener$1", "com_ss_android_ugc_aweme_shortvideo_cut_scene_CutVideoBottomBarScene$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        CheckableImageButton checkableImageButton = this.f;
        if (checkableImageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSpeed");
            checkableImageButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkableImageButton, new ACListenerS82S0100000_46(this, 43));
        ImageView imageView4 = this.e;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRotate");
        } else {
            imageView = imageView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS82S0100000_46(this, 44));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id._1k3_res_0x7f0ab37c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.d = (TextView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.mh6);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.e = (ImageView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.mid);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.f = (CheckableImageButton) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.mg1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.g = (ImageView) viewRequireViewById4;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d99, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
