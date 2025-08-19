package com.bytedance.android.anya;

import X.AbstractC1651150sxa;
import X.AbstractC21113017cz;
import X.AbstractC21115417dN;
import X.C1651970syu;
import X.C1996007l5;
import X.C21102717bK;
import X.C21102817bL;
import X.C21108117cC;
import X.C21109017cL;
import X.C21109317cO;
import X.C21109417cP;
import X.C21112317cs;
import X.C21112417ct;
import X.C21113617d5;
import X.C21113817d7;
import X.C21113917d8;
import X.C21114217dB;
import X.C21114317dC;
import X.C21114817dH;
import X.C21115117dK;
import X.C21115817dR;
import X.C21116117dU;
import X.C21116417dX;
import X.C21116517dY;
import X.C21117517di;
import X.C21118917dw;
import X.C21235617wl;
import X.InterfaceC1479650oUy;
import X.InterfaceC1642620sjp;
import X.InterfaceC21102317bG;
import X.InterfaceC21114017d9;
import X.InterfaceC21115717dQ;
import X.InterfaceC21119317e0;
import X.InterfaceC289520BGh;
import Y.AActionS418S0200000_43;
import com.bytedance.android.anya.MVIState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS161S0400000_43;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* loaded from: classes39.dex */
public abstract class BaseMVIViewModel<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> extends AbstractC1651150sxa {
    public final Scheduler b;
    public final Set<BaseMVIDataStore<?>> c;
    public final C21109017cL<STATE> d;
    public final Lazy e;
    public final Lazy f;
    public C21118917dw g;
    public final C1651970syu<STATE> h;
    public final C21102717bK<STATE> i;
    public final Set<Function1<C21113817d7, Unit>> j;
    public final C21235617wl<InterfaceC1479650oUy> k;
    public final C21102817bL<STATE> l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f5284m;
    public boolean n;
    public C21113917d8 o;
    public final Lazy p;

    public void LIZLLL(C21116517dY<STATE, InterfaceC21102317bG, ACTION> c21116517dY) {
    }

    public abstract STATE LJII(C1651970syu<STATE> c1651970syu);

    public final STATE LJIIJ() {
        return (STATE) this.f.getValue();
    }

    public InterfaceC21119317e0 LJIIJJI() {
        return null;
    }

    public int LJIILJJIL() {
        return 0;
    }

    @Deprecated(message = "consider using data layer.", replaceWith = @ReplaceWith(expression = "PickDataPropertyContext<STATE>.reduce(state: STATE)", imports = {}))
    public void LJJI(C21102717bK<STATE> c21102717bK, STATE state, ACTION action) {
    }

    public void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
    }

    public Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.c;
    }

    @Override // X.AbstractC1651150sxa
    public void LIZJ() {
        LJIIIZ().dispose();
    }

    public C21118917dw LJIIIZ() {
        C21118917dw c21118917dw = this.g;
        if (c21118917dw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_executor");
        }
        return c21118917dw;
    }

    public C21113917d8 LJIILIIL() {
        C21113917d8 c21113917d8 = this.o;
        if (c21113917d8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_tracer");
        }
        return c21113917d8;
    }

    public final void LJIJI() {
        if (!this.n) {
            LJIJJ();
            LJJ();
            this.n = true;
        }
    }

    public Sequence<Map.Entry<C21117517di<?, ?>, AbstractC21113017cz<?>>> LJJIJIIJIL() {
        return MapsKt___MapsKt.asSequence((Map) this.p.getValue());
    }

    public void LJJ() {
        Iterator<T> it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            LJIIIZ().LJIILIIL(new ALambdaS568S0200000_43((BaseMVIDataStore) it.next(), this, 3));
        }
    }

    public BaseMVIViewModel() {
        Scheduler schedulerComputation;
        if (C21112417ct.LIZJ) {
            schedulerComputation = Schedulers.io();
            Intrinsics.checkExpressionValueIsNotNull(schedulerComputation, "Schedulers.io()");
        } else {
            schedulerComputation = Schedulers.computation();
            Intrinsics.checkExpressionValueIsNotNull(schedulerComputation, "Schedulers.computation()");
        }
        this.b = schedulerComputation;
        this.c = SetsKt__SetsKt.emptySet();
        C21109017cL<STATE> c21109017cL = new C21109017cL<>();
        this.d = c21109017cL;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 9));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 8));
        C1651970syu<STATE> c1651970syu = new C1651970syu<>(c21109017cL);
        this.h = c1651970syu;
        this.i = new C21102717bK<>(c1651970syu);
        Intrinsics.checkExpressionValueIsNotNull(PublishSubject.create(), "PublishSubject.create()");
        this.j = Collections.synchronizedSet(new LinkedHashSet());
        this.k = new C21235617wl<>();
        this.l = (C21102817bL<STATE>) new Object() { // from class: X.17bL
        };
        this.f5284m = new CompositeDisposable();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 7));
    }

    public void LJIJJ() {
        Scheduler scheduler = this.b;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "this.javaClass.simpleName");
        this.g = new C21118917dw(scheduler, simpleName, LJIILJJIL(), LJIIJJI());
        this.o = new C21113917d8(this, CollectionsKt__CollectionsKt.emptyList());
        Iterator<T> it = LJIIIIZZ().iterator();
        while (it.hasNext()) {
            BaseMVIDataStore baseMVIDataStore = (BaseMVIDataStore) it.next();
            ALambdaS980S0100000_43 aLambdaS980S0100000_43 = new ALambdaS980S0100000_43(this, 3);
            ((ArrayList) baseMVIDataStore.b).add(aLambdaS980S0100000_43);
            Disposable disposableLIZ = Disposables.LIZ(new AActionS418S0200000_43(baseMVIDataStore, aLambdaS980S0100000_43, 0));
            Intrinsics.checkExpressionValueIsNotNull(disposableLIZ, "Disposables.fromAction {…cks -= internalCallback }");
            CompositeDisposable compositeDisposable = this.f5284m;
            TransmitHandler transmitHandler = C1996007l5.LIZ;
            compositeDisposable.add(disposableLIZ);
            C21114217dB c21114217dB = new C21114217dB(LJIIIZ(), new ALambdaS980S0100000_43(this, 4), new ALambdaS874S0100000_43(this, 6));
            ((ArrayList) baseMVIDataStore.c).add(c21114217dB);
            Disposable disposableLIZ2 = Disposables.LIZ(new AActionS418S0200000_43(baseMVIDataStore, c21114217dB, 1));
            Intrinsics.checkExpressionValueIsNotNull(disposableLIZ2, "Disposables.fromAction {…cks -= externalCallback }");
            this.f5284m.add(disposableLIZ2);
        }
    }

    public final void LJJIIJZLJL(InterfaceC1479650oUy interfaceC1479650oUy) {
        this.k.LIZIZ(interfaceC1479650oUy);
    }

    public boolean LJJIIZ(ACTION action) {
        return LJIIIIZZ().isEmpty();
    }

    public final void LJIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(' ');
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC21115717dQ interfaceC21115717dQ = C21112317cs.LIZ;
        if (interfaceC21115717dQ != null) {
            interfaceC21115717dQ.logD("ttlive_anya_vm", strRelease);
        }
    }

    public final void LJIIZILJ(ACTION action) {
        if (this.n) {
            C21113817d7 c21113817d7LJIIIZ = LJIILIIL().LJIIIZ(new C21115817dR(new C21115117dK(action)));
            LJIIIZ();
            LJIIIZ().LJIILIIL(new ALambdaS161S0400000_43(this, action, c21113817d7LJIIIZ, new C21113617d5(c21113817d7LJIIIZ, new ALambdaS568S0200000_43(this, c21113817d7LJIIIZ, 1)), 0));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" is not initialized");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public void LJJIIZI(C21113817d7 c21113817d7) {
        if (!LJIIJ().modifiedProperties.isEmpty()) {
            Set<Function1<C21113817d7, Unit>> diffConsumers = this.j;
            Intrinsics.checkExpressionValueIsNotNull(diffConsumers, "diffConsumers");
            Iterator<T> it = diffConsumers.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(c21113817d7);
            }
            c21113817d7.getClass();
            C21114817dH c21114817dHLIZ = C21114317dC.LIZ(c21113817d7.LIZLLL, true);
            Iterator it2 = c21113817d7.LIZ.iterator();
            while (it2.hasNext()) {
                ((InterfaceC21114017d9) it2.next()).LIZ(c21114817dHLIZ);
            }
        }
    }

    public void LJIJ(C21113617d5 c21113617d5, InterfaceC289520BGh interfaceC289520BGh) {
        LJIILL(c21113617d5, interfaceC289520BGh);
    }

    public void LJIILL(InterfaceC1642620sjp interfaceC1642620sjp, ACTION action) {
        if (LJJIIZ(action)) {
            LJIILLIIL(action, ((C21113617d5) interfaceC1642620sjp).LIZ);
        }
    }

    public final void LJJIJIIJI(STATE state, ACTION action) {
        Function4 function4;
        C21116417dX c21116417dX = (C21116417dX) this.e.getValue();
        C1651970syu<STATE> c1651970syu = this.h;
        if (!c21116417dX.LIZ.isEmpty()) {
            InterfaceC21102317bG businessState = state.toBusinessState(this.d);
            Map map = (Map) c21116417dX.LIZ.get(businessState.getClass());
            if (map != null && (function4 = (Function4) map.get(action.getClass())) != null) {
                function4.invoke(c1651970syu, state, businessState, action);
            }
        }
    }

    public final void LJIILLIIL(ACTION action, C21113817d7 c21113817d7) {
        C21102717bK<STATE> c21102717bK;
        C21108117cC c21108117cC = new C21108117cC(LJIIJ(), null);
        c21113817d7.LIZIZ++;
        C1651970syu<STATE> c1651970syu = this.h;
        LJJII(c1651970syu, c1651970syu.LJI(), action);
        int i = c21113817d7.LIZIZ - 1;
        c21113817d7.LIZIZ = i;
        if (i == 0 && !c21113817d7.LIZ.isEmpty() && !c21113817d7.LIZLLL.modifiedProperties.isEmpty()) {
            C21114817dH c21114817dHLIZ = C21114317dC.LIZ(c21113817d7.LIZLLL, false);
            Iterator it = c21113817d7.LIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC21114017d9) it.next()).LJIIIIZZ(c21114817dHLIZ);
            }
        }
        do {
            try {
                LJJIFFI(this.i, action, c21108117cC);
                c21113817d7.LIZJ++;
                c21102717bK = this.i;
            } catch (Throwable th) {
                this.i.LIZJ();
                c21113817d7.LJIIJ();
                throw th;
            }
        } while (c21102717bK.LIZIZ);
        c21102717bK.LIZJ();
        c21113817d7.LJIIJ();
    }

    public final void LJFF(C21116117dU c21116117dU, final Map<Object, ? extends C21109417cP<?>> map) {
        final Object obj = c21116117dU.LIZ;
        C21113817d7 c21113817d7LJIIIZ = LJIILIIL().LJIIIZ(new C21115817dR(new AbstractC21115417dN(obj, map) { // from class: X.17dF
            public final Object LIZ;
            public final Map<Object, C21109417cP<?>> LIZIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = obj;
                this.LIZIZ = map;
            }
        }));
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("consumeData source=");
            sb.append(c21116117dU.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getClass().getSimpleName());
            sb2.append(' ');
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            InterfaceC21115717dQ interfaceC21115717dQ = C21112317cs.LIZ;
            if (interfaceC21115717dQ != null) {
                interfaceC21115717dQ.logD("ttlive_anya_vm", strRelease2);
            }
            c21113817d7LJIIIZ.LJFF(this);
            LJJIIJ(new C21109317cO(LJIIIIZZ(), map, this.h), LJIIJ());
        } finally {
            c21113817d7LJIIIZ.LJIIJJI(map);
            C21118917dw c21118917dwLJIIIZ = LJIIIZ();
            ALambdaS568S0200000_43 aLambdaS568S0200000_43 = new ALambdaS568S0200000_43(this, c21113817d7LJIIIZ, 0);
            if (!c21118917dwLJIIIZ.i && !c21118917dwLJIIIZ.j) {
                c21118917dwLJIIIZ.LJIIJJI(aLambdaS568S0200000_43, true);
            }
        }
    }

    @Deprecated(message = "consider using data layer.", replaceWith = @ReplaceWith(expression = "PickDataPropertyContext<STATE>.reduce(state: STATE)", imports = {}))
    public void LJJII(C1651970syu<STATE> c1651970syu, STATE state, ACTION action) {
        LJJIJIIJI(state, action);
    }

    public void LJJIFFI(C21102717bK<STATE> c21102717bK, ACTION action, C21108117cC c21108117cC) {
        c21102717bK.LJ = c21108117cC;
        c21102717bK.LIZIZ = false;
        ((LinkedHashMap) c21102717bK.LIZJ).clear();
        try {
            LJJI(c21102717bK, LJIIJ(), action);
        } finally {
            c21102717bK.LIZLLL.putAll(c21102717bK.LIZJ);
        }
    }
}
