package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14CV, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C14CV<V extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<V> {
    public InterfaceC1230500i17 a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(V holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        InterfaceC1230500i17 interfaceC1230500i17 = this.a;
        if (interfaceC1230500i17 != null) {
            interfaceC1230500i17.LIZ(holder);
        }
    }
}
