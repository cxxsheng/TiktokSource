package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ptk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663610Ptk extends RecyclerView.ViewHolder implements InterfaceC659280Pml<C663570Ptg> {
    public final C663830Pu6<C663570Ptg> a;

    @Override // X.InterfaceC659280Pml
    public final C663830Pu6<C663570Ptg> LJJJJJL() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C663610Ptk(C663830Pu6<C663570Ptg> layer) {
        super(layer.LJJJJJL());
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.a = layer;
        Context context = layer.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layer.LIZJ(context);
    }
}
