package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664190Pug extends RecyclerView.ViewHolder {
    public final C663830Pu6<C663070Pss> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664190Pug(C663830Pu6<C663070Pss> layer) {
        super(layer.LJJJJJL());
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.a = layer;
        Context context = layer.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layer.LIZJ(context);
    }
}
