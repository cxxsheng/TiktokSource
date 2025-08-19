package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use PreloadAdapter")
/* renamed from: X.0k1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1307730k1g extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public InterfaceC1230500i17 a;

    public abstract Boolean LLLLIL();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        InterfaceC1230500i17 interfaceC1230500i17;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!Intrinsics.areEqual(LLLLIL(), Boolean.FALSE) && (interfaceC1230500i17 = this.a) != null) {
            interfaceC1230500i17.LIZ(holder);
        }
    }
}
