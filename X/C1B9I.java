package X;

import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9I, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9I extends DefaultItemAnimator {
    public final RecyclerView LJIIL;
    public final RecyclerView.ItemAnimator LJIILIIL;

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        super.runPendingAnimations();
        isRunning(new InterfaceC1362310lRi() { // from class: X.1B9J
            @Override // X.InterfaceC1362310lRi
            public final void LIZ() {
                C1B9I c1b9i = this.LIZ;
                c1b9i.LJIIL.setItemAnimator(c1b9i.LJIILIIL);
            }
        });
    }

    public C1B9I(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LJIIL = recyclerView;
        this.LJIILIIL = recyclerView.getItemAnimator();
        recyclerView.setItemAnimator(this);
    }
}
