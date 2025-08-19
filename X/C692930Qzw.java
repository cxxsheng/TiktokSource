package X;

import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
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
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.bottom.BottomTabManager;
import com.ss.android.ugc.gamora.recorder.bottom.RecordBottomTabScene;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* renamed from: X.0Qzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692930Qzw extends LogicComponent<InterfaceC686230Qp8> implements BaseJediView, InterfaceC686230Qp8, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final List<InterfaceC687330Qqu> c;
    public final boolean d;
    public final C692930Qzw e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C694510R5y<C686210Qp6> h;
    public final C694510R5y i;
    public final BottomTabManager j;
    public final C694510R5y<Boolean> k;
    public final DistinctMutableLiveState<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<Integer> f2055m;
    public final C694510R5y<Integer> n;
    public final RecordBottomTabScene o;
    public boolean p;
    public final Lazy q;

    public C692930Qzw() {
        throw null;
    }

    @Override // X.InterfaceC686230Qp8
    public final void LJJIIJ(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final void Q6(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final boolean Qg() {
        return false;
    }

    @Override // X.InterfaceC686230Qp8
    public final void Z4(Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.InterfaceC686230Qp8
    public final boolean c5() {
        return false;
    }

    @Override // X.InterfaceC686230Qp8
    public final void k7(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final void n7(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final String t8() {
        return "";
    }

    @Override // X.InterfaceC686230Qp8
    public final C694510R5y R0() {
        return this.i;
    }

    @Override // X.InterfaceC686230Qp8
    public final BottomTabManager fp() {
        return this.j;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC686230Qp8
    public final String P1() {
        return this.j.LIZLLL();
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

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.f.getValue(this, r[1]);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final InterfaceC692890Qzs t0() {
        return (InterfaceC692890Qzs) this.g.getValue(this, r[2]);
    }

    @Override // X.InterfaceC686230Qp8
    public final int xg() {
        return ((ArrayList) this.j.d).size();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C692930Qzw.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C692930Qzw.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C692930Qzw.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C692930Qzw.class, "planCUiApiComponent", "getPlanCUiApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C692930Qzw.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl5);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        Object obj;
        Object next;
        super.onCreate();
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((InterfaceC687330Qqu) it.next()).initialize();
        }
        this.j.LJFF(this.c, this.h);
        ArrayList arrayList = (ArrayList) this.j.d;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C687430Qr4 c687430Qr4 = (C687430Qr4) it2.next();
            AbstractC687310Qqs abstractC687310Qqs = c687430Qr4.LIZIZ;
            if (abstractC687310Qqs != null) {
                AbstractC2274651Dts abstractC2274651Dts = this.a;
                Intrinsics.checkNotNull(abstractC687310Qqs);
                AbstractC687310Qqs abstractC687310Qqs2 = c687430Qr4.LIZIZ;
                Intrinsics.checkNotNull(abstractC687310Qqs2);
                C1382280lxv.LIZ(abstractC2274651Dts, R.id.von, abstractC687310Qqs, abstractC687310Qqs2.getTag());
            }
        }
        this.a.add(R.id.von, this.o, "RecordBottomTabScene");
        AbstractC2274651Dts abstractC2274651Dts2 = this.a;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C687430Qr4 c687430Qr42 = (C687430Qr4) it3.next();
            c687430Qr42.LIZJ.observe(C0GY5.LIZIZ(abstractC2274651Dts2), new AObjectS350S0200000_16(abstractC2274651Dts2, c687430Qr42, 8));
        }
        this.k.observe(abstractC2274651Dts2, new AObjectS286S0100000_16(abstractC2274651Dts2, 52));
        Iterator it4 = arrayList.iterator();
        while (true) {
            obj = null;
            if (it4.hasNext()) {
                next = it4.next();
                if (((C687430Qr4) next).LIZ.LIZLLL) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C687430Qr4 c687430Qr43 = (C687430Qr4) next;
        if (c687430Qr43 != null) {
            s0(abstractC2274651Dts2, c687430Qr43, true);
        }
        AbstractC2274651Dts abstractC2274651Dts3 = this.a;
        if (!this.p) {
            this.p = true;
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                if (((C687430Qr4) next2).LIZ.LIZLLL) {
                    obj = next2;
                    break;
                }
            }
            C687430Qr4 c687430Qr44 = (C687430Qr4) obj;
            if (c687430Qr44 != null) {
                s0(abstractC2274651Dts3, c687430Qr44, false);
                this.j.LJIIIIZZ();
            }
        }
        this.i.observe(this, new AObjectS286S0100000_16(this, 55));
        t0().DS0().LIZJ(this, new AObjectS286S0100000_16(this, 56));
        t0().XG().observe(this, new AObjectS286S0100000_16(this, 57));
        this.f2055m.observe(this, new AObjectS286S0100000_16(this, 58));
        this.n.observe(this, new AObjectS286S0100000_16(this, 59));
        t0().yj1().observe(this, new AObjectS286S0100000_16(this, 60));
        t0().ff1().observe(this, new AObjectS286S0100000_16(this, 61));
        getCameraApiComponent().Vd1().observe(this, new AObjectS286S0100000_16(this, 53));
        getCameraApiComponent().Eb1().observe(this, new AObjectS286S0100000_16(this, 54));
    }

    @Override // X.InterfaceC686230Qp8
    public final void LLLLILI(int i) {
        this.l.LJFF(Integer.valueOf(i));
    }

    @Override // X.InterfaceC686230Qp8
    public final View f5(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.j.LIZIZ(tag);
    }

    @Override // X.InterfaceC686230Qp8
    public final void LJJJLIIL(boolean z) {
        Boolean boolValueOf;
        C694510R5y<Boolean> c694510R5y = this.k;
        if (this.d) {
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = Boolean.FALSE;
        }
        c694510R5y.LJI(boolValueOf);
    }

    @Override // X.InterfaceC686230Qp8
    public final void LLZZZIL(C0R57 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((C694440R5r) this.q.getValue()).onEvent(event);
    }

    @Override // X.InterfaceC686230Qp8
    public final void E6(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        BottomTabManager.LJII(this.j, tag, false, i, 2);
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

    public final void s0(AbstractC2274651Dts abstractC2274651Dts, C687430Qr4 c687430Qr4, boolean z) {
        Scene sceneFindSceneByTag = abstractC2274651Dts.findSceneByTag("RecordBottomTabScene");
        Intrinsics.checkNotNull(sceneFindSceneByTag);
        AbstractC687270Qqo abstractC687270Qqo = (AbstractC687270Qqo) sceneFindSceneByTag;
        int iLLJJIJIIJIL = abstractC687270Qqo.LLJJIJIIJIL(c687430Qr4.LIZ.LIZIZ);
        if (iLLJJIJIIJIL >= 0) {
            abstractC687270Qqo.LLJJIJIL(iLLJJIJIIJIL, z);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    public C692930Qzw(AbstractC2274651Dts parentScene, ObjectContainer diContainer, List bottoms) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bottoms, "bottoms");
        this.a = parentScene;
        this.b = diContainer;
        this.c = bottoms;
        this.d = true;
        this.e = this;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        C680150QfK c680150QfKLIZ2 = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        C680150QfK c680150QfKLIZ3 = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        C694510R5y<C686210Qp6> c694510R5y = new C694510R5y<>();
        this.h = c694510R5y;
        this.i = c694510R5y;
        KProperty<?>[] kPropertyArr = r;
        BottomTabManager bottomTabManager = new BottomTabManager((FragmentActivity) c680150QfKLIZ3.getValue(this, kPropertyArr[4]), diContainer, (C687340Qqv) null, 12);
        this.j = bottomTabManager;
        this.k = new C694510R5y<>();
        this.l = new DistinctMutableLiveState<>(null);
        this.f2055m = new C694510R5y<>();
        this.n = new C694510R5y<>();
        new C694510R5y();
        this.o = new RecordBottomTabScene((ShortVideoContext) c680150QfKLIZ.getValue(this, kPropertyArr[0]), bottomTabManager, ((InterfaceC684500QmL) c680150QfKLIZ2.getValue(this, kPropertyArr[3])).rw(), new C694510R5y(), new C694510R5y());
        this.q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 280));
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
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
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
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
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
