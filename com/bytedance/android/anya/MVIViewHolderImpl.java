package com.bytedance.android.anya;

import X.C21111217ch;
import X.InterfaceC21112017cp;
import X.InterfaceC289520BGh;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.DelegatingMVIBindingImpl;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS927S0100000_43;

/* loaded from: classes39.dex */
public final class MVIViewHolderImpl<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> extends RecyclerView.ViewHolder {
    public final DelegatingMVIBindingImpl<STATE, ACTION, BaseMVIListItem<STATE, ACTION>> a;
    public boolean b;
    public final BaseMVIListItem<STATE, ACTION> c;

    public final void h2(STATE state) {
        this.c.LJIIJ = state;
        DelegatingMVIBindingImpl<STATE, ACTION, BaseMVIListItem<STATE, ACTION>> delegatingMVIBindingImpl = this.a;
        delegatingMVIBindingImpl.LJ = state;
        delegatingMVIBindingImpl.LJFF();
        try {
            this.c.LIZJ(new C21111217ch<>(state, this.a.LIZLLL(), this.b));
        } finally {
            this.b = false;
        }
    }

    public MVIViewHolderImpl(BaseMVIView<?, ?> baseMVIView, BaseMVIListItem<STATE, ACTION> baseMVIListItem) {
        super(baseMVIListItem.LJIIIZ);
        this.c = baseMVIListItem;
        InterfaceC21112017cp<?, ACTION> interfaceC21112017cp = baseMVIView.LIZIZ;
        if (interfaceC21112017cp != null) {
            this.a = new DelegatingMVIBindingImpl<>(interfaceC21112017cp, baseMVIListItem, baseMVIListItem.LJIIJ, new ALambdaS927S0100000_43(this, 12));
            this.b = true;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.MVIBindingExt<*, ACTION>");
    }
}
