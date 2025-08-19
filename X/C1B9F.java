package X;

import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9F, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9F extends DefaultItemAnimator {
    public final RecyclerView LJIIL;
    public final RecyclerView.ItemAnimator LJIILIIL;

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        super.runPendingAnimations();
        isRunning(new InterfaceC1362310lRi() { // from class: X.1B9G
            @Override // X.InterfaceC1362310lRi
            public final void LIZ() {
                C1B9F c1b9f = this.LIZ;
                c1b9f.LJIIL.setItemAnimator(c1b9f.LJIILIIL);
            }
        });
    }

    public C1B9F(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LJIIL = recyclerView;
        this.LJIILIIL = recyclerView.getItemAnimator();
        recyclerView.setItemAnimator(this);
    }
}
