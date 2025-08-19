package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Puk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664230Puk extends RecyclerView.ViewHolder {
    public final C663830Pu6<AbstractC664820Pvh> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664230Puk(C663830Pu6<AbstractC664820Pvh> layer) {
        super(layer.LJJJJJL());
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.a = layer;
        Context context = layer.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layer.LIZJ(context);
    }
}
