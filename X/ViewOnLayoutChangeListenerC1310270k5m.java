package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewOnLayoutChangeListenerC1310270k5m implements View.OnLayoutChangeListener, View.OnAttachStateChangeListener {
    public final String a;
    public Function0<Boolean> b;
    public RecyclerView c;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void LIZIZ() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.removeOnLayoutChangeListener(this);
            recyclerView.removeOnAttachStateChangeListener(this);
        }
        this.c = null;
        this.b = null;
    }

    public ViewOnLayoutChangeListenerC1310270k5m(String TAG) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        this.a = TAG;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZIZ();
    }

    public final void LIZ(RecyclerView recyclerView, Function0<Boolean> onScrollBlock) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onScrollBlock, "onScrollBlock");
        LIZIZ();
        this.c = recyclerView;
        this.b = onScrollBlock;
        recyclerView.addOnLayoutChangeListener(this);
        recyclerView.addOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Boolean boolInvoke;
        Function0<Boolean> function0 = this.b;
        if (function0 != null) {
            boolInvoke = function0.invoke();
        } else {
            boolInvoke = null;
        }
        if (Intrinsics.areEqual(boolInvoke, Boolean.TRUE)) {
            C1310040k5P.LIZ(this.a, "onLayoutChange need reset");
            LIZIZ();
        }
    }
}
