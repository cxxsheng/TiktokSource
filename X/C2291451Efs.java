package X;

import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Efs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2291451Efs extends DefaultItemAnimator {
    public final RecyclerView LJIIL;
    public final RecyclerView.ItemAnimator LJIILIIL;

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        super.runPendingAnimations();
        isRunning(new InterfaceC1362310lRi() { // from class: X.1Efu
            @Override // X.InterfaceC1362310lRi
            public final void LIZ() {
                C2291451Efs c2291451Efs = this.LIZ;
                c2291451Efs.LJIIL.setItemAnimator(c2291451Efs.LJIILIIL);
            }
        });
    }

    public C2291451Efs(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LJIIL = recyclerView;
        this.LJIILIIL = recyclerView.getItemAnimator();
        recyclerView.setItemAnimator(this);
    }
}
