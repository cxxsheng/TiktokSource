package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1700000uEN extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public InterfaceC1697870uAw a;

    public abstract Boolean LLLLIL();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        InterfaceC1697870uAw interfaceC1697870uAw;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!Intrinsics.areEqual(LLLLIL(), Boolean.FALSE) && (interfaceC1697870uAw = this.a) != null) {
            interfaceC1697870uAw.LIZ(holder);
        }
    }
}
