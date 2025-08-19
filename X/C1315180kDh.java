package X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0kDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315180kDh {
    public static void LIZ(RecyclerView recyclerView, InterfaceC1017920cUF interfaceC1017920cUF) {
        LIZIZ(recyclerView, interfaceC1017920cUF, 2, true);
    }

    public static void LIZIZ(RecyclerView recyclerView, InterfaceC1017920cUF interfaceC1017920cUF, int i, boolean z) {
        if (z) {
            recyclerView.addOnScrollListener(new C1363380lTR(C840820Wrt.LIZJ()));
        }
        C1017930cUG c1017930cUG = new C1017930cUG(recyclerView, interfaceC1017920cUF);
        c1017930cUG.LJI = i;
        recyclerView.setOnFlingListener(c1017930cUG);
    }
}
