package com.bytedance.android.anya.internal;

import X.AbstractC21112917cy;
import X.AbstractC21113017cz;
import X.C21111217ch;
import X.C21112317cs;
import X.C21113917d8;
import X.C21114317dC;
import X.C21117517di;
import X.InterfaceC1479650oUy;
import X.InterfaceC21112017cp;
import X.InterfaceC21114117dA;
import X.InterfaceC21115717dQ;
import X.InterfaceC289520BGh;
import Y.AActionS415S0200000_32;
import Y.AActionS418S0200000_43;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.DiffContext;
import com.bytedance.android.anya.MVIState;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MVIBindingImpl<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> implements InterfaceC21112017cp<STATE, ACTION> {
    public C21113917d8 LIZLLL;
    public boolean LJ;
    public final BaseMVIView<STATE, ACTION> LJI;
    public final BaseMVIViewModel<STATE, ACTION> LJII;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final Map<C21117517di<?, ?>, AbstractC21113017cz<?>> LIZIZ = new LinkedHashMap();
    public final List<Function1<InterfaceC1479650oUy, Boolean>> LIZJ = new ArrayList();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(2));

    @Override // X.InterfaceC21112017cp
    public final DiffContext LIZLLL() {
        return (DiffContext) this.LJFF.getValue();
    }

    @Override // X.InterfaceC1459600nyd
    public final void unbind() {
        if (!this.LJ) {
            return;
        }
        this.LJ = false;
        this.LIZ.clear();
        this.LJI.LJIIIZ();
        this.LJI.LIZIZ = null;
        ((LinkedHashMap) this.LIZIZ).clear();
        C21113917d8 c21113917d8 = this.LIZLLL;
        if (c21113917d8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracer");
        }
        c21113917d8.LIZLLL(this);
    }

    public final void LJFF() {
        if (this.LJ) {
            return;
        }
        C21113917d8 c21113917d8 = this.LIZLLL;
        if (c21113917d8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracer");
        }
        MVIState mVIStateLJIIJ = this.LJII.LJIIJ();
        BaseMVIViewModel<STATE, ACTION> baseMVIViewModel = this.LJII;
        Iterator it = c21113917d8.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114117dA) it.next()).LJII(C21114317dC.LIZ(mVIStateLJIIJ, true), baseMVIViewModel);
        }
        CompositeDisposable compositeDisposable = this.LIZ;
        C21113917d8 c21113917d8LJIILIIL = this.LJII.LJIILIIL();
        C21113917d8 c21113917d82 = this.LIZLLL;
        if (c21113917d82 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracer");
        }
        c21113917d8LJIILIIL.LIZ.add(c21113917d82);
        Disposable disposableLIZ = Disposables.LIZ(new AActionS415S0200000_32(c21113917d8LJIILIIL, c21113917d82, 22));
        Intrinsics.checkExpressionValueIsNotNull(disposableLIZ, "Disposables.fromAction {…teners.remove(listener) }");
        compositeDisposable.add(disposableLIZ);
        for (Map.Entry<C21117517di<?, ?>, AbstractC21113017cz<?>> entry : this.LJII.LJJIJIIJIL()) {
            this.LIZIZ.put(entry.getKey(), entry.getValue());
        }
        ReentrantLock reentrantLock = this.LJII.LJIIIZ().b;
        reentrantLock.lock();
        try {
            this.LJI.LJII(this.LJII.LJIIJ(), this);
            this.LJI.LIZJ(new C21111217ch<>(this.LJII.LJIIJ(), (DiffContext) this.LJFF.getValue(), true));
            reentrantLock.unlock();
            ALambdaS927S0100000_43 aLambdaS927S0100000_43 = new ALambdaS927S0100000_43(this, 17);
            this.LJII.j.add(aLambdaS927S0100000_43);
            this.LIZ.addAll(Disposables.LIZ(new AActionS418S0200000_43(this, aLambdaS927S0100000_43, 3)), this.LJII.k.LIZ(new ALambdaS927S0100000_43(this, 15)));
            this.LJ = true;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // X.InterfaceC21112017cp
    public final void LIZ(ACTION action) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendAction ");
        sb.append(action);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC21115717dQ interfaceC21115717dQ = C21112317cs.LIZ;
        if (interfaceC21115717dQ != null) {
            interfaceC21115717dQ.logW("ttlive_anya", strRelease);
        }
        this.LJII.LJIIZILJ(action);
    }

    @Override // X.InterfaceC21112017cp
    public final Disposable LIZJ(Function1<? super InterfaceC1479650oUy, Boolean> function1) {
        ((ArrayList) this.LIZJ).add(function1);
        Disposable disposableLIZ = Disposables.LIZ(new AActionS418S0200000_43(this, function1, 2));
        Intrinsics.checkExpressionValueIsNotNull(disposableLIZ, "Disposables.fromAction {…emove(consumer)\n        }");
        return disposableLIZ;
    }

    @Override // X.InterfaceC21112017cp
    public final void LIZIZ(Map<C21117517di<?, ?>, ? extends AbstractC21112917cy<?, ?>> map) {
        for (Map.Entry<C21117517di<?, ?>, ? extends AbstractC21112917cy<?, ?>> entry : map.entrySet()) {
            C21117517di<?, ?> key = entry.getKey();
            AbstractC21112917cy<STATE, ? super AbstractC21113017cz<STATE>> abstractC21112917cy = (AbstractC21112917cy) entry.getValue();
            AbstractC21113017cz abstractC21113017cz = (AbstractC21113017cz) ((LinkedHashMap) this.LIZIZ).get(key);
            if (abstractC21113017cz != null) {
                if (abstractC21112917cy != 0) {
                    abstractC21113017cz.LIZ = abstractC21112917cy;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.MVIViewReflexComponent<com.bytedance.android.anya.MVIReflexState<*>, com.bytedance.android.anya.MVIViewModelReflexComponent<com.bytedance.android.anya.MVIReflexState<*>>>");
                }
            }
        }
    }

    @Override // X.InterfaceC21112017cp
    public final void LJ(Map<C21117517di<?, ?>, ? extends AbstractC21112917cy<?, ?>> map) {
        for (Map.Entry<C21117517di<?, ?>, ? extends AbstractC21112917cy<?, ?>> entry : map.entrySet()) {
            C21117517di<?, ?> key = entry.getKey();
            AbstractC21112917cy<?, ?> value = entry.getValue();
            AbstractC21113017cz abstractC21113017cz = (AbstractC21113017cz) ((LinkedHashMap) this.LIZIZ).get(key);
            if (abstractC21113017cz != null) {
                if (value != null) {
                    Intrinsics.areEqual(abstractC21113017cz.LIZ, value);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.MVIViewReflexComponent<com.bytedance.android.anya.MVIReflexState<*>, com.bytedance.android.anya.MVIViewModelReflexComponent<com.bytedance.android.anya.MVIReflexState<*>>>");
                }
            }
        }
    }

    public MVIBindingImpl(BaseMVIView<STATE, ACTION> baseMVIView, BaseMVIViewModel<STATE, ACTION> baseMVIViewModel) {
        this.LJI = baseMVIView;
        this.LJII = baseMVIViewModel;
    }
}
