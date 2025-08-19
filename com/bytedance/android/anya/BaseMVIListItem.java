package com.bytedance.android.anya;

import X.InterfaceC289520BGh;
import android.view.View;
import com.bytedance.android.anya.MVIState;
import kotlin.jvm.internal.FunctionReference;

/* loaded from: classes39.dex */
public abstract class BaseMVIListItem<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> extends BaseMVIView<STATE, ACTION> {
    public FunctionReference LJII = new BaseMVIListItem$getLayoutPosition$1(this);
    public FunctionReference LJIIIIZZ = new BaseMVIListItem$getAdapterPosition$1(this);
    public final View LJIIIZ;
    public STATE LJIIJ;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJFF() {
        this.LJII = new BaseMVIListItem$internalDetach$1(this);
        this.LJIIIIZZ = new BaseMVIListItem$internalDetach$2(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.FunctionReference] */
    public final int LJIILL() {
        return ((Number) this.LJIIIIZZ.invoke()).intValue();
    }

    public BaseMVIListItem(View view, STATE state) {
        this.LJIIIZ = view;
        this.LJIIJ = state;
    }
}
