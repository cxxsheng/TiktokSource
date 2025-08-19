package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZIY, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZIY implements View.OnAttachStateChangeListener {
    public final /* synthetic */ RecyclerView.ViewHolder a;
    public final /* synthetic */ View.OnLayoutChangeListener b;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.a.itemView.removeOnLayoutChangeListener(this.b);
        this.a.itemView.removeOnAttachStateChangeListener(this);
    }

    public C0ZIY(RecyclerView.ViewHolder viewHolder, C0ZIS c0zis) {
        this.a = viewHolder;
        this.b = c0zis;
    }
}
