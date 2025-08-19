package X;

import X.C0FSH;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSC, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FSC<D extends C0FSH> extends RecyclerView.ViewHolder {
    public abstract void h2(D d);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FSC(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
