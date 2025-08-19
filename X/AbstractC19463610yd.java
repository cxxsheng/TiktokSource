package X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19463610yd<T> extends RecyclerView.ViewHolder {
    public final LifecycleOwner a;
    public final C19460210y5 b;
    public final RecyclerView.Adapter<? extends RecyclerView.ViewHolder> c;
    public final C19460710yA<C19463010yX> d;

    public void h2() {
    }

    public void i2() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19463610yd(View view, LifecycleOwner lifecycleOwner, C19460210y5 pageParams, RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = lifecycleOwner;
        this.b = pageParams;
        this.c = adapter;
        this.d = new C19460710yA<>(lifecycleOwner, pageParams, adapter);
    }
}
