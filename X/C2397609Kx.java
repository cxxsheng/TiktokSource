package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2397609Kx {
    public final List<C2397809Kz> LIZ = new ArrayList();
    public AbstractC2397309Ku LIZIZ;

    public final void LIZJ(RecyclerView.ViewHolder sophonViewHolder) {
        Intrinsics.checkNotNullParameter(sophonViewHolder, "sophonViewHolder");
        sophonViewHolder.getAdapterPosition();
        Iterator<C2397809Kz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public final void LIZLLL(int i) {
        for (C2397809Kz c2397809Kz : this.LIZ) {
            c2397809Kz.LIZLLL = -1;
            c2397809Kz.LJ = i;
        }
    }

    public final void LIZIZ(RecyclerView.ViewHolder sophonViewHolder) {
        AbstractC2397309Ku abstractC2397309Ku;
        Intrinsics.checkNotNullParameter(sophonViewHolder, "sophonViewHolder");
        int adapterPosition = sophonViewHolder.getAdapterPosition();
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            C2397809Kz c2397809Kz = (C2397809Kz) it.next();
            AbstractC2397309Ku abstractC2397309Ku2 = this.LIZIZ;
            if (abstractC2397309Ku2 == null) {
                if (adapterPosition >= c2397809Kz.LIZLLL) {
                    abstractC2397309Ku = C2397109Ks.LIZ;
                } else {
                    abstractC2397309Ku = C2397209Kt.LIZ;
                }
                c2397809Kz.LIZJ = abstractC2397309Ku;
                c2397809Kz.LIZLLL = adapterPosition;
                if (adapterPosition == c2397809Kz.LJ - c2397809Kz.LIZ.invoke().intValue() && Intrinsics.areEqual(c2397809Kz.LIZJ, C2397109Ks.LIZ)) {
                    c2397809Kz.LIZIZ.LLJZ();
                }
            } else {
                Intrinsics.checkNotNull(abstractC2397309Ku2);
                c2397809Kz.getClass();
                if (c2397809Kz.LJ - adapterPosition <= c2397809Kz.LIZ.invoke().intValue() && Intrinsics.areEqual(abstractC2397309Ku2, C2397209Kt.LIZ)) {
                    c2397809Kz.LIZIZ.LLJZ();
                }
            }
        }
    }

    public final void LIZ(Function0<Integer> range, C09L4 action) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(action, "action");
        ((ArrayList) this.LIZ).add(new C2397809Kz(range, action));
    }
}
