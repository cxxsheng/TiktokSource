package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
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
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiBottomViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiModeViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointMusicController;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickerPointMusicViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoTitleBarViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* renamed from: X.1AME, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AME extends AbstractC693030R0g implements BaseJediView {
    public C1AM3 a;
    public C1AMI b;
    public CutVideoStickPointMusicController c;
    public final C1AMG d = new C1AMG();
    public AVMusic e;
    public CutVideoStickerPointMusicViewModel f;
    public CutVideoListViewModel g;
    public CutVideoMultiModeViewModel h;
    public CutVideoMultiBottomViewModel i;
    public C1AMF j;
    public CutVideoTitleBarViewModel k;
    public CutVideoViewModel l;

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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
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

    public final C1AM3 LLJJIJIIJIL() {
        C1AM3 c1am3 = this.a;
        if (c1am3 != null) {
            return c1am3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stickPointController");
        return null;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        CutVideoStickPointMusicController cutVideoStickPointMusicController = null;
        QmiHandler.removeCallbacksAndMessages2(this.d.LIZLLL, null);
        CutVideoStickPointMusicController cutVideoStickPointMusicController2 = this.c;
        if (cutVideoStickPointMusicController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
        } else {
            cutVideoStickPointMusicController = cutVideoStickPointMusicController2;
        }
        cutVideoStickPointMusicController.getClass();
        CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
        C1879590yu2.LJI(cutVideoStickPointMusicController.LIZJ);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity).LIZ(CutVideoStickerPointMusicViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.f = (CutVideoStickerPointMusicViewModel) jediViewModelLIZ;
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ((FragmentActivity) activity2).LIZ(CutVideoListViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        this.g = (CutVideoListViewModel) jediViewModelLIZ2;
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ3 = C1AO0.LIZ((FragmentActivity) activity3).LIZ(CutVideoMultiModeViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ3, "get(...)");
        this.h = (CutVideoMultiModeViewModel) jediViewModelLIZ3;
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ4 = C1AO0.LIZ((FragmentActivity) activity4).LIZ(CutVideoMultiBottomViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ4, "get(...)");
        this.i = (CutVideoMultiBottomViewModel) jediViewModelLIZ4;
        Activity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ5 = C1AO0.LIZ((FragmentActivity) activity5).LIZ(CutVideoTitleBarViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ5, "get(...)");
        this.k = (CutVideoTitleBarViewModel) jediViewModelLIZ5;
        Activity activity6 = getActivity();
        Intrinsics.checkNotNull(activity6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ6 = C1AO0.LIZ((FragmentActivity) activity6).LIZ(CutVideoViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ6, "get(...)");
        this.l = (CutVideoViewModel) jediViewModelLIZ6;
        CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel = this.f;
        CutVideoMultiBottomViewModel cutVideoMultiBottomViewModel = null;
        if (cutVideoStickerPointMusicViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            cutVideoStickerPointMusicViewModel = null;
        }
        subscribeEvent(cutVideoStickerPointMusicViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointMusicScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoStickerPointMusicState) obj).getStartMusicEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 131));
        CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel2 = this.f;
        if (cutVideoStickerPointMusicViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            cutVideoStickerPointMusicViewModel2 = null;
        }
        subscribeEvent(cutVideoStickerPointMusicViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointMusicScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoStickerPointMusicState) obj).getShowAnimateEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 132));
        CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel3 = this.f;
        if (cutVideoStickerPointMusicViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            cutVideoStickerPointMusicViewModel3 = null;
        }
        subscribeEvent(cutVideoStickerPointMusicViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointMusicScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoStickerPointMusicState) obj).getDismissAnimateEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 133));
        CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel4 = this.f;
        if (cutVideoStickerPointMusicViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            cutVideoStickerPointMusicViewModel4 = null;
        }
        subscribeEvent(cutVideoStickerPointMusicViewModel4, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointMusicScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoStickerPointMusicState) obj).getMusicDialogVisibleEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 134));
        CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel5 = this.f;
        if (cutVideoStickerPointMusicViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            cutVideoStickerPointMusicViewModel5 = null;
        }
        selectNonNullSubscribe(cutVideoStickerPointMusicViewModel5, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointMusicScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoStickerPointMusicState) obj).getMusicViewVisible();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 130));
        CutVideoMultiBottomViewModel cutVideoMultiBottomViewModel2 = this.i;
        if (cutVideoMultiBottomViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiBottomViewModel");
        } else {
            cutVideoMultiBottomViewModel = cutVideoMultiBottomViewModel2;
        }
        ((LiveData) cutVideoMultiBottomViewModel.a.getValue()).observe(this, new C515270K2o(new ALambdaS930S0100000_46(this, 755)));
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
        KeyEvent.Callback callbackRequireViewById = requireViewById(R.id.rvc);
        Intrinsics.checkNotNull(callbackRequireViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.IStickPointMusicView");
        this.b = (C1AMI) callbackRequireViewById;
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        this.c = new CutVideoStickPointMusicController(activityRequireActivity);
        C1AMI c1ami = this.b;
        CutVideoStickPointMusicController cutVideoStickPointMusicController = null;
        if (c1ami == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
            c1ami = null;
        }
        CutVideoStickPointMusicController cutVideoStickPointMusicController2 = this.c;
        if (cutVideoStickPointMusicController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
            cutVideoStickPointMusicController2 = null;
        }
        AbstractC2182261AMb abstractC2182261AMb = cutVideoStickPointMusicController2.LIZ;
        Intrinsics.checkNotNull(abstractC2182261AMb);
        c1ami.setRecyclerViewAdapter(abstractC2182261AMb);
        C1AMI c1ami2 = this.b;
        if (c1ami2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
            c1ami2 = null;
        }
        CutVideoStickPointMusicController cutVideoStickPointMusicController3 = this.c;
        if (cutVideoStickPointMusicController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
            cutVideoStickPointMusicController3 = null;
        }
        c1ami2.setCollectMusicCallback(cutVideoStickPointMusicController3.LJIILJJIL);
        this.j = new C1AMF(this);
        CutVideoStickPointMusicController cutVideoStickPointMusicController4 = this.c;
        if (cutVideoStickPointMusicController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
            cutVideoStickPointMusicController4 = null;
        }
        C1AMF c1amf = this.j;
        if (c1amf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            c1amf = null;
        }
        cutVideoStickPointMusicController4.LJII(c1amf);
        C1AMI c1ami3 = this.b;
        if (c1ami3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
            c1ami3 = null;
        }
        c1ami3.setStickPointMusicListener(new C05GO() { // from class: X.1AMA
            @Override // X.C05GO
            public final void LIZIZ(View retryView) {
                Intrinsics.checkNotNullParameter(retryView, "retryView");
                CutVideoStickPointMusicController cutVideoStickPointMusicController5 = this.LIZ.c;
                C1AMF c1amf2 = null;
                if (cutVideoStickPointMusicController5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
                    cutVideoStickPointMusicController5 = null;
                }
                cutVideoStickPointMusicController5.LJ();
                C1AMF c1amf3 = this.LIZ.j;
                if (c1amf3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                } else {
                    c1amf2 = c1amf3;
                }
                c1amf2.getClass();
            }

            @Override // X.C05GO
            public final void LIZ(View segView) {
                Intrinsics.checkNotNullParameter(segView, "segView");
                C1AMF c1amf2 = this.LIZ.j;
                CutVideoListViewModel cutVideoListViewModel = null;
                if (c1amf2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listener");
                    c1amf2 = null;
                }
                c1amf2.getClass();
                StickPointMobEventHelper.LJ();
                CutVideoListViewModel cutVideoListViewModel2 = c1amf2.LIZ.g;
                if (cutVideoListViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                    cutVideoListViewModel2 = null;
                }
                cutVideoListViewModel2.getClass();
                cutVideoListViewModel2.setState(new ALambdaS49S0010000_46(true, 16));
                CutVideoTitleBarViewModel cutVideoTitleBarViewModel = c1amf2.LIZ.k;
                if (cutVideoTitleBarViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
                    cutVideoTitleBarViewModel = null;
                }
                cutVideoTitleBarViewModel.getClass();
                cutVideoTitleBarViewModel.setState(new ALambdaS26S0010000_16(false, 24));
                CutVideoMultiModeViewModel cutVideoMultiModeViewModel = c1amf2.LIZ.h;
                if (cutVideoMultiModeViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMultiModeViewModel");
                    cutVideoMultiModeViewModel = null;
                }
                cutVideoMultiModeViewModel.getClass();
                cutVideoMultiModeViewModel.setState(new ALambdaS26S0010000_16(true, 20));
                CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel = c1amf2.LIZ.f;
                if (cutVideoStickerPointMusicViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                    cutVideoStickerPointMusicViewModel = null;
                }
                cutVideoStickerPointMusicViewModel.getClass();
                cutVideoStickerPointMusicViewModel.setState(new ALambdaS49S0010000_46(true, 26));
                CutVideoListViewModel cutVideoListViewModel3 = c1amf2.LIZ.g;
                if (cutVideoListViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                } else {
                    cutVideoListViewModel = cutVideoListViewModel3;
                }
                cutVideoListViewModel.getClass();
                cutVideoListViewModel.setState(new ALambdaS49S0010000_46(true, 22));
                Scene parentScene = c1amf2.LIZ.getParentScene();
                Intrinsics.checkNotNull(parentScene, "null cannot be cast to non-null type com.bytedance.scene.group.GroupScene");
                C1382280lxv.LJ((AbstractC2274651Dts) parentScene, "CutVideoListScene");
                Scene parentScene2 = c1amf2.LIZ.getParentScene();
                Intrinsics.checkNotNull(parentScene2, "null cannot be cast to non-null type com.bytedance.scene.group.GroupScene");
                C1382280lxv.LJ((AbstractC2274651Dts) parentScene2, "CutVideoBottomBarScene");
                Scene parentScene3 = c1amf2.LIZ.getParentScene();
                Intrinsics.checkNotNull(parentScene3, "null cannot be cast to non-null type com.bytedance.scene.group.GroupScene");
                C1382280lxv.LJ((AbstractC2274651Dts) parentScene3, "CutVideoEditScene");
            }
        });
        C1AM3 c1am3LLJJIJIIJIL = LLJJIJIIJIL();
        CutVideoStickPointMusicController cutVideoStickPointMusicController5 = this.c;
        if (cutVideoStickPointMusicController5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
        } else {
            cutVideoStickPointMusicController = cutVideoStickPointMusicController5;
        }
        c1am3LLJJIJIIJIL.getClass();
        Intrinsics.checkNotNullParameter(cutVideoStickPointMusicController, "<set-?>");
        c1am3LLJJIJIIJIL.LIZ = cutVideoStickPointMusicController;
        this.d.LIZIZ(getActivity());
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        boolean zIsLogin;
        T tValueOf;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T tValueOf2 = 0;
        if (zIsLogin) {
            tValueOf = Integer.valueOf(R.layout.__res_0x7f0d2da4);
        } else {
            tValueOf = 0;
        }
        c420420GTt.LIZIZ = tValueOf;
        if (!zIsLogin) {
            tValueOf2 = Integer.valueOf(R.layout.__res_0x7f0d2da5);
        }
        c420420GTt.LIZJ = tValueOf2;
        Object objLIZ = c420420GTt.LIZ();
        Intrinsics.checkNotNull(objLIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, ((Number) objLIZ).intValue(), container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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
