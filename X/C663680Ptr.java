package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ptr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663680Ptr extends RecyclerView.ViewHolder implements InterfaceC659280Pml<AbstractC664820Pvh> {
    public final C663830Pu6<AbstractC664820Pvh> a;

    @Override // X.InterfaceC659280Pml
    public final C663830Pu6<AbstractC664820Pvh> LJJJJJL() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C663680Ptr(C663660Ptp layer) {
        super(layer.LJJJJJL());
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.a = layer;
        Context context = layer.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layer.LIZJ(context);
    }
}
