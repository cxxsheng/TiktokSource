package X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1EcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289291EcO implements InterfaceC2289531Ecm {
    public final /* synthetic */ RecyclerView LIZ;

    public C2289291EcO(RecyclerView recyclerView) {
        this.LIZ = recyclerView;
    }

    public final void LIZ(C2289281EcN c2289281EcN) {
        int i = c2289281EcN.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 8) {
                        RecyclerView recyclerView = this.LIZ;
                        recyclerView.mLayout.onItemsMoved(recyclerView, c2289281EcN.LIZIZ, c2289281EcN.LIZLLL, 1);
                        return;
                    }
                    return;
                }
                RecyclerView recyclerView2 = this.LIZ;
                recyclerView2.mLayout.onItemsUpdated(recyclerView2, c2289281EcN.LIZIZ, c2289281EcN.LIZLLL, c2289281EcN.LIZJ);
                return;
            }
            RecyclerView recyclerView3 = this.LIZ;
            recyclerView3.mLayout.onItemsRemoved(recyclerView3, c2289281EcN.LIZIZ, c2289281EcN.LIZLLL);
            return;
        }
        RecyclerView recyclerView4 = this.LIZ;
        recyclerView4.mLayout.onItemsAdded(recyclerView4, c2289281EcN.LIZIZ, c2289281EcN.LIZLLL);
    }
}
