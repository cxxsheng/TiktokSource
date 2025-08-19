package X;

import Y.AObjectS166S0100000_29;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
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
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.views.ComposerBeautyViewImpl;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* renamed from: X.0mEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392790mEs extends Scene implements BaseJediView, InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f3307m;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public Function1<? super Boolean, Unit> e;
    public final C1392800mEt f;
    public final Lazy g;
    public TextView h;
    public final C1392770mEq i;
    public final Lazy j;
    public InterfaceC1392830mEw k;
    public final Function1<C1393100mFN, Unit> l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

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

    public final InterfaceC690940Qwj LLJJIJIIJIL() {
        return (InterfaceC690940Qwj) this.b.getValue(this, f3307m[0]);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1392790mEs.class, "beautyApi", "getBeautyApi()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1392790mEs.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1392790mEs.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        f3307m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        if (getActivity() instanceof C0GX3) {
            ComponentCallbacks2 activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) activity).LJJIJIIJIL((C0GR3) this.g.getValue());
        } else {
            C0GX3 c0gx3 = (C0GX3) this.a.LJIILIIL(null, C0GX3.class);
            if (c0gx3 != null) {
                c0gx3.LJJIJIIJIL((C0GR3) this.g.getValue());
            }
        }
        ((C0R1H) this.c.getValue(this, f3307m[1])).gR(new C704130Rcu(true, false, false));
        InterfaceC1392830mEw interfaceC1392830mEw = this.k;
        if (interfaceC1392830mEw != null) {
            interfaceC1392830mEw.hide();
        }
        this.k = null;
        this.i.LIZ.l0().getEffectController().LJJJI();
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        InterfaceC1392830mEw interfaceC1392830mEwLIZ;
        super.onActivityCreated(bundle);
        BeautyContext beautyContext = BeautyContext.INSTANCE;
        beautyContext.setSupportSeekClear(this.f.LJFF);
        beautyContext.setToastImpl(new InterfaceC1366660lYj() { // from class: X.0mEv
            @Override // X.InterfaceC1366660lYj
            public final void LIZ(Context context, String msg) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1773190w8Q.LIZJ(CukaieToast.LJ, context, msg).LIZ();
            }
        });
        beautyContext.setDmtToastImpl(new ALambdaS966S0100000_29(this, 4));
        InterfaceC290650BKq interfaceC290650BKq = this.f.LIZJ;
        if (interfaceC290650BKq == null) {
            interfaceC290650BKq = new InterfaceC290650BKq() { // from class: X.0mF0
            };
        }
        beautyContext.setBeautyDialog(interfaceC290650BKq);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vnv);
        InterfaceC1392830mEw interfaceC1392830mEw = this.k;
        if (interfaceC1392830mEw == null) {
            Intrinsics.checkNotNull(viewGroup);
            Function3<? super InterfaceC1393240mFb, ? super C1393160mFT, ? super Function1<? super C1393100mFN, Unit>, ? extends InterfaceC1392850mEy> function3 = this.f.LJI;
            if (function3 != null) {
                InterfaceC1392850mEy interfaceC1392850mEyInvoke = function3.invoke(LLJJIJIIJIL().z5(), this.f.LIZIZ, this.l);
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                interfaceC1392830mEwLIZ = interfaceC1392850mEyInvoke.LIZ(activityRequireActivity, viewGroup, (InterfaceC1393770mGS) this.j.getValue(), beautyContext.enableQuickShootExperiment());
            } else if (beautyContext.getUseBeautyUiRefactor()) {
                C1393340mFl c1393340mFl = new C1393340mFl(LLJJIJIIJIL().z5(), this.f.LIZIZ, this.l);
                Activity activityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                interfaceC1392830mEwLIZ = c1393340mFl.LIZ(activityRequireActivity2, viewGroup, (InterfaceC1393770mGS) this.j.getValue(), beautyContext.enableQuickShootExperiment());
            } else {
                final InterfaceC1393240mFb interfaceC1393240mFbZ5 = LLJJIJIIJIL().z5();
                final C1393160mFT c1393160mFT = this.f.LIZIZ;
                final Function1<C1393100mFN, Unit> function1 = this.l;
                InterfaceC1392850mEy interfaceC1392850mEy = new InterfaceC1392850mEy(interfaceC1393240mFbZ5, c1393160mFT, function1) { // from class: X.0mFw
                    public final InterfaceC1393240mFb LIZ;
                    public final InterfaceC1393130mFQ LIZIZ;
                    public final C1393100mFN LIZJ;

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1393240mFbZ5, "source");
                        Intrinsics.checkNotNullParameter(function1, "configBuilder");
                        this.LIZ = interfaceC1393240mFbZ5;
                        this.LIZIZ = c1393160mFT;
                        C1393100mFN c1393100mFN = new C1393100mFN();
                        this.LIZJ = c1393100mFN;
                        function1.invoke(c1393100mFN);
                    }

                    @Override // X.InterfaceC1392850mEy
                    public final InterfaceC1392830mEw LIZ(Context context, ViewGroup container, InterfaceC1393770mGS listener, boolean z) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(container, "container");
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        C1393580mG9 c1393580mG9 = new C1393580mG9(context, container, this.LIZ);
                        c1393580mG9.LIZLLL = listener;
                        c1393580mG9.LJ = this.LIZIZ;
                        C1393100mFN c1393100mFN = this.LIZJ;
                        c1393100mFN.LIZIZ = z;
                        c1393580mG9.LJFF = c1393100mFN;
                        ComposerBeautyViewImpl composerBeautyViewImpl = new ComposerBeautyViewImpl(c1393580mG9.LIZ, c1393580mG9.LIZJ, c1393580mG9.LJFF);
                        composerBeautyViewImpl.setContainer(c1393580mG9.LIZIZ);
                        composerBeautyViewImpl.setBeautyViewListener(c1393580mG9.LIZLLL);
                        composerBeautyViewImpl.setBeautyBuried(c1393580mG9.LJ);
                        return composerBeautyViewImpl;
                    }
                };
                Activity activityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity3, "requireActivity(...)");
                interfaceC1392830mEwLIZ = interfaceC1392850mEy.LIZ(activityRequireActivity3, viewGroup, (InterfaceC1393770mGS) this.j.getValue(), beautyContext.enableQuickShootExperiment());
            }
            this.k = interfaceC1392830mEwLIZ;
        } else {
            Intrinsics.checkNotNull(viewGroup);
            interfaceC1392830mEw.setContainer(viewGroup);
        }
        InterfaceC1392830mEw interfaceC1392830mEw2 = this.k;
        if (interfaceC1392830mEw2 != null) {
            interfaceC1392830mEw2.show();
        }
        C1392770mEq c1392770mEq = this.i;
        c1392770mEq.getClass();
        c1392770mEq.LIZIZ.z5().LJJI().safeObserve(this, new AObjectS166S0100000_29(c1392770mEq, 30));
        if (getActivity() instanceof C0GX3) {
            ComponentCallbacks2 activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) activity).LJJLIL((C0GR3) this.g.getValue());
        } else {
            C0GX3 c0gx3 = (C0GX3) this.a.LJIILIIL(null, C0GX3.class);
            if (c0gx3 == null) {
                return;
            }
            c0gx3.LJJLIL((C0GR3) this.g.getValue());
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public C1392790mEs(Function1 function1, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC690940Qwj.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.c = c680150QfKLIZ;
        this.d = C680170QfM.LIZIZ(diContainer, C0R03.class);
        C1392800mEt c1392800mEt = new C1392800mEt(null);
        this.f = c1392800mEt;
        if (function1 != null) {
            function1.invoke(c1392800mEt);
        }
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 60));
        this.i = new C1392770mEq((InterfaceC687550QrG) c680150QfKLIZ.getValue(this, f3307m[1]), LLJJIJIIJIL(), new ALambdaS913S0100000_29(this, 40));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 61));
        this.l = new ALambdaS913S0100000_29(this, 39);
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
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0mEx] */
    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d443a, container, false);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1ub_res_0x7f0ab4f6);
        final C1392770mEq c1392770mEq = this.i;
        c1392770mEq.LIZ.l0().getEffectController().LJJIII(new InterfaceC1392900mF3() { // from class: X.0mEx
            @Override // X.InterfaceC1392900mF3
            public final void LIZ(C802102y0[] c802102y0Arr) {
                C1392770mEq c1392770mEq2 = c1392770mEq;
                c1392770mEq2.getClass();
                if (System.currentTimeMillis() - c1392770mEq2.LJFF >= 1000) {
                    c1392770mEq2.LJFF = System.currentTimeMillis();
                    c1392770mEq.getClass();
                }
            }
        });
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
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
