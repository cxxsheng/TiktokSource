package X;

import Y.ACListenerS82S0100000_46;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiBottomViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoSpeedViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* renamed from: X.1AM1, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AM1 extends AbstractC693030R0g implements BaseJediView {
    public C1AL4 a;
    public VECutVideoPresenter b;
    public SurfaceView c;
    public ImageView d;
    public FrameLayout e;
    public FrameLayout f;
    public VEVideoCutterViewModel g;
    public CutMultiVideoViewModel h;
    public VideoEditViewModel i;
    public CutVideoViewModel j;
    public CutVideoPreviewViewModel k;
    public CutVideoMultiBottomViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public CutVideoSpeedViewModel f4569m;
    public float n;
    public float o;
    public int p;
    public final TransmitHandler q;
    public final RunnableC2181771AKe r;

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

    public final SurfaceView LLJJIJIL() {
        SurfaceView surfaceView = this.c;
        if (surfaceView != null) {
            return surfaceView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoSurface");
        return null;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacks2(this.q, this.r);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1AKe] */
    public C1AM1() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "CutVideoPreviewScene_<init>_handler");
        this.q = transmitHandler;
        this.r = new Runnable() { // from class: X.1AKe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VECutVideoPresenter vECutVideoPresenter = this.a.b;
                VideoEditViewModel videoEditViewModel = null;
                if (vECutVideoPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    vECutVideoPresenter = null;
                }
                C1ALG c1alg = vECutVideoPresenter.f12379m;
                if (c1alg != null) {
                    long jLIZ = c1alg.LIZ();
                    if (jLIZ > 0) {
                        CutMultiVideoViewModel cutMultiVideoViewModel = this.a.h;
                        if (cutMultiVideoViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
                            cutMultiVideoViewModel = null;
                        }
                        VideoEditViewModel videoEditViewModel2 = this.a.i;
                        if (videoEditViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel2 = null;
                        }
                        List<VideoSegment> listFl1 = videoEditViewModel2.fl1();
                        VideoEditViewModel videoEditViewModel3 = this.a.i;
                        if (videoEditViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                        } else {
                            videoEditViewModel = videoEditViewModel3;
                        }
                        cutMultiVideoViewModel.Yk1(videoEditViewModel.el1(), jLIZ, listFl1);
                    }
                }
                this.a.q.postDelayed(this, 30L);
            }
        };
    }

    public final float LLJJIJIIJIL(int i) {
        FrameLayout frameLayout = this.e;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
            frameLayout = null;
        }
        Intrinsics.checkNotNull(frameLayout.getContext());
        return ((i - ((int) C693020R0f.LIZ(r1, 32.0f))) / 2) + r1.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0708b2);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.h = (CutMultiVideoViewModel) ViewModelProviders.of((FragmentActivity) activity).get(CutMultiVideoViewModel.class);
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.i = (VideoEditViewModel) ViewModelProviders.of((FragmentActivity) activity2).get(VideoEditViewModel.class);
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.g = (VEVideoCutterViewModel) ViewModelProviders.of((FragmentActivity) activity3).get(VEVideoCutterViewModel.class);
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity4).LIZ(CutVideoPreviewViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.k = (CutVideoPreviewViewModel) jediViewModelLIZ;
        Activity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ((FragmentActivity) activity5).LIZ(CutVideoMultiBottomViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        this.l = (CutVideoMultiBottomViewModel) jediViewModelLIZ2;
        Activity activity6 = getActivity();
        Intrinsics.checkNotNull(activity6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ3 = C1AO0.LIZ((FragmentActivity) activity6).LIZ(CutVideoSpeedViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ3, "get(...)");
        this.f4569m = (CutVideoSpeedViewModel) jediViewModelLIZ3;
        VEVideoCutterViewModel vEVideoCutterViewModel = this.g;
        FrameLayout frameLayout = null;
        VideoEditViewModel videoEditViewModel = null;
        if (vEVideoCutterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
            vEVideoCutterViewModel = null;
        }
        ((LiveData) vEVideoCutterViewModel.a.getValue()).observe(this, new AObjectS182S0100000_46(this, 205));
        CutVideoPreviewViewModel cutVideoPreviewViewModel = this.k;
        if (cutVideoPreviewViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            cutVideoPreviewViewModel = null;
        }
        subscribeEvent(cutVideoPreviewViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewScene$initObserver$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoPreviewState) obj).getRestartProgress();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 124));
        CutVideoPreviewViewModel cutVideoPreviewViewModel2 = this.k;
        if (cutVideoPreviewViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            cutVideoPreviewViewModel2 = null;
        }
        selectNonNullSubscribe(cutVideoPreviewViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewScene$initObserver$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoPreviewState) obj).getSurfaceEnable();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 125));
        CutVideoPreviewViewModel cutVideoPreviewViewModel3 = this.k;
        if (cutVideoPreviewViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            cutVideoPreviewViewModel3 = null;
        }
        subscribeEvent(cutVideoPreviewViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewScene$initObserver$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoPreviewState) obj).getResetSurfaceSizeEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 126));
        CutVideoPreviewViewModel cutVideoPreviewViewModel4 = this.k;
        if (cutVideoPreviewViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            cutVideoPreviewViewModel4 = null;
        }
        ((LiveData) cutVideoPreviewViewModel4.a.getValue()).observe(this, new AObjectS182S0100000_46(this, 208));
        CutVideoPreviewViewModel cutVideoPreviewViewModel5 = this.k;
        if (cutVideoPreviewViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            cutVideoPreviewViewModel5 = null;
        }
        ((LiveData) cutVideoPreviewViewModel5.b.getValue()).observe(this, new AObjectS182S0100000_46(this, 211));
        CutVideoMultiBottomViewModel cutVideoMultiBottomViewModel = this.l;
        if (cutVideoMultiBottomViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiBottomViewModel");
            cutVideoMultiBottomViewModel = null;
        }
        ((LiveData) cutVideoMultiBottomViewModel.a.getValue()).observe(this, new AObjectS182S0100000_46(this, 203));
        CutVideoPreviewViewModel cutVideoPreviewViewModel6 = this.k;
        if (cutVideoPreviewViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            cutVideoPreviewViewModel6 = null;
        }
        subscribeEvent(cutVideoPreviewViewModel6, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoPreviewState) obj).getUpdateBottomMarginEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 122));
        CutVideoPreviewViewModel cutVideoPreviewViewModel7 = this.k;
        if (cutVideoPreviewViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            cutVideoPreviewViewModel7 = null;
        }
        subscribeEvent(cutVideoPreviewViewModel7, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoPreviewState) obj).getUpdateVEDisplayEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 123));
        CutVideoViewModel cutVideoViewModel = this.j;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (!cutVideoViewModel.fl1()) {
            VideoEditViewModel videoEditViewModel2 = this.i;
            if (videoEditViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel2 = null;
            }
            if (videoEditViewModel2.Zk1()) {
                VideoEditViewModel videoEditViewModel3 = this.i;
                if (videoEditViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                } else {
                    videoEditViewModel = videoEditViewModel3;
                }
                VideoSegment videoSegment = videoEditViewModel.bl1().get(0);
                AVScreenAdaptPresenter.LIZ.LIZJ(Math.min(videoSegment.g, videoSegment.h), Math.max(videoSegment.g, videoSegment.h), LLJJIJIL());
            }
        } else {
            CutVideoViewModel cutVideoViewModel2 = this.j;
            if (cutVideoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel2 = null;
            }
            if (cutVideoViewModel2.cl1()) {
                FrameLayout frameLayout2 = this.f;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoControlLayout");
                    frameLayout2 = null;
                }
                ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin += C706770RhA.LJIILIIL(getActivity());
                FrameLayout frameLayout3 = this.f;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoControlLayout");
                    frameLayout3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams2);
                FrameLayout frameLayout4 = this.e;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
                    frameLayout4 = null;
                }
                ViewGroup.LayoutParams layoutParams3 = frameLayout4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                layoutParams4.topMargin += C706770RhA.LJIILIIL(getActivity());
                FrameLayout frameLayout5 = this.e;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
                    frameLayout5 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout5, layoutParams4);
            }
            FrameLayout frameLayout6 = this.e;
            if (frameLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
            } else {
                frameLayout = frameLayout6;
            }
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.1ALA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CutVideoSpeedViewModel cutVideoSpeedViewModel = this.a.f4569m;
                    FrameLayout frameLayout7 = null;
                    if (cutVideoSpeedViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
                        cutVideoSpeedViewModel = null;
                    }
                    C1AM1 c1am1 = this.a;
                    FrameLayout frameLayout8 = c1am1.e;
                    if (frameLayout8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoLayout");
                    } else {
                        frameLayout7 = frameLayout8;
                    }
                    ViewGroup.LayoutParams layoutParams5 = frameLayout7.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((LiveData) cutVideoSpeedViewModel.c.getValue()).setValue(Float.valueOf(c1am1.LLJJIJIIJIL(((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin)));
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJJIJIL(), new ACListenerS82S0100000_46(this, 45));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id._4bc_res_0x7f0ac4e0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        SurfaceView surfaceView = (SurfaceView) viewRequireViewById;
        Intrinsics.checkNotNullParameter(surfaceView, "<set-?>");
        this.c = surfaceView;
        View viewRequireViewById2 = requireViewById(R.id.mht);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.d = (ImageView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.e = (FrameLayout) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._4dy_res_0x7f0ac547);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.f = (FrameLayout) viewRequireViewById4;
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity).LIZ(CutVideoViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        CutVideoViewModel cutVideoViewModel = (CutVideoViewModel) jediViewModelLIZ;
        this.j = cutVideoViewModel;
        CutVideoViewModel cutVideoViewModel2 = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.fl1()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            marginLayoutParams.topMargin = (int) C693020R0f.LIZ(activityRequireActivity, 56.0f);
            CutVideoViewModel cutVideoViewModel3 = this.j;
            if (cutVideoViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            } else {
                cutVideoViewModel2 = cutVideoViewModel3;
            }
            if (cutVideoViewModel2.cl1()) {
                String str = C1900810zSG.LIZ;
                marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a69);
            } else {
                marginLayoutParams.topMargin += C706770RhA.LJIILIIL(getActivity());
                Activity activityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                marginLayoutParams.bottomMargin = (int) C693020R0f.LIZ(activityRequireActivity2, 270.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2da0, container, false);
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
