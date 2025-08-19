package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZH, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0WZH extends RecyclerView.ViewHolder {
    public abstract void bindData(int i);

    public abstract void h2();

    public abstract void i2();

    public abstract void j2();

    public abstract void k2();

    public abstract void l2();

    public abstract void m2(boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WZH(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
