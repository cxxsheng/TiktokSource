package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Puf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664180Puf extends RecyclerView.ViewHolder implements InterfaceC659280Pml<C664550PvG> {
    public final C663830Pu6<C664550PvG> a;

    @Override // X.InterfaceC659280Pml
    public final C663830Pu6<C664550PvG> LJJJJJL() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664180Puf(C663830Pu6<C664550PvG> layer) {
        super(layer.LJJJJJL());
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.a = layer;
        Context context = layer.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layer.LIZJ(context);
    }
}
