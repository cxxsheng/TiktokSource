package com.bytedance.android.anya.internal;

import X.AbstractC21112917cy;
import X.C21117517di;
import X.InterfaceC1479650oUy;
import X.InterfaceC21112017cp;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.DiffContext;
import com.bytedance.android.anya.MVIState;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class DelegatingMVIBindingImpl<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh, VIEW extends BaseMVIView<STATE, ACTION>> implements InterfaceC21112017cp<STATE, ACTION> {
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public boolean LIZIZ;
    public final InterfaceC21112017cp<?, ACTION> LIZJ;
    public final VIEW LIZLLL;
    public STATE LJ;
    public final Function1<DelegatingMVIBindingImpl<STATE, ACTION, VIEW>, Unit> LJFF;

    @Override // X.InterfaceC21112017cp
    public final DiffContext LIZLLL() {
        return this.LIZJ.LIZLLL();
    }

    @Override // X.InterfaceC1459600nyd
    public final void unbind() {
        if (!this.LIZIZ) {
            return;
        }
        this.LIZIZ = false;
        this.LIZLLL.LJIIIZ();
        this.LJ = null;
        this.LIZ.clear();
    }

    public final void LJFF() {
        if (this.LIZIZ) {
            return;
        }
        this.LJFF.invoke(this);
        VIEW view = this.LIZLLL;
        STATE state = this.LJ;
        if (state == null) {
            Intrinsics.throwNpe();
        }
        view.LJII(state, this);
        this.LIZ.add(this.LIZJ.LIZJ(new DelegatingMVIBindingImpl$bind$1(this.LIZLLL)));
        this.LIZIZ = true;
    }

    @Override // X.InterfaceC21112017cp
    public final void LIZ(ACTION action) {
        this.LIZJ.LIZ(action);
    }

    @Override // X.InterfaceC21112017cp
    public final void LIZIZ(Map<C21117517di<?, ?>, ? extends AbstractC21112917cy<?, ?>> map) {
        this.LIZJ.LIZIZ(map);
    }

    @Override // X.InterfaceC21112017cp
    public final void LJ(Map<C21117517di<?, ?>, ? extends AbstractC21112917cy<?, ?>> map) {
        this.LIZJ.LJ(map);
    }

    @Override // X.InterfaceC21112017cp
    public final Disposable LIZJ(Function1<? super InterfaceC1479650oUy, Boolean> function1) {
        Disposable disposableLIZJ = this.LIZJ.LIZJ(function1);
        this.LIZ.add(disposableLIZJ);
        return disposableLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DelegatingMVIBindingImpl(InterfaceC21112017cp<?, ACTION> interfaceC21112017cp, VIEW view, STATE state, Function1<? super DelegatingMVIBindingImpl<STATE, ACTION, VIEW>, Unit> function1) {
        this.LIZJ = interfaceC21112017cp;
        this.LIZLLL = view;
        this.LJ = state;
        this.LJFF = function1;
    }
}
