package X;

import Y.ASListenerS16S0100000_26;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215270hcY implements InterfaceC19450710wY {
    public RecyclerView LIZ;
    public Function1<? super Integer, Unit> LIZIZ;

    @Override // X.InterfaceC19450710wY
    public final void clear() {
        this.LIZIZ = null;
        this.LIZ = null;
    }

    @Override // X.InterfaceC19450710wY
    public final void LJ(boolean z) {
        RecyclerView recyclerView;
        if (z && (recyclerView = this.LIZ) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new RunnableC1215260hcX(this), 300L);
        }
    }

    @Override // X.InterfaceC19450710wY
    public final void LIZ(RecyclerView rv, Function1<? super Integer, Unit> onItemExposeListener) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(onItemExposeListener, "onItemExposeListener");
        this.LIZIZ = onItemExposeListener;
        this.LIZ = rv;
        rv.addOnScrollListener(new ASListenerS16S0100000_26(this, 5));
    }
}
