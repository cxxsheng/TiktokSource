package X;

import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1B9E, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9E extends DefaultItemAnimator {
    public final RecyclerView.ItemAnimator LJIIL;
    public final /* synthetic */ RecyclerView LJIILIIL;

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        super.runPendingAnimations();
        final RecyclerView recyclerView = this.LJIILIIL;
        isRunning(new InterfaceC1362310lRi() { // from class: X.1B9H
            @Override // X.InterfaceC1362310lRi
            public final void LIZ() {
                recyclerView.setItemAnimator(this.LJIIL);
            }
        });
    }

    public C1B9E(RecyclerView recyclerView) {
        this.LJIILIIL = recyclerView;
        this.LJIIL = recyclerView.getItemAnimator();
        recyclerView.setItemAnimator(this);
    }
}
