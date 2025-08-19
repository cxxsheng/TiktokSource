package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DW9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DW9 implements View.OnAttachStateChangeListener {
    public final Function1<RecyclerView, Unit> a;
    public final Function1<RecyclerView, Unit> b;
    public RecyclerView c;

    public C0DW9() {
        this(null);
    }

    public C0DW9(Object obj) {
        this.a = null;
        this.b = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = null;
        Function1<RecyclerView, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(v);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = (RecyclerView) v;
        Function1<RecyclerView, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(v);
        }
    }
}
