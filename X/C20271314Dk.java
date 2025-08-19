package X;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20271314Dk implements InterfaceC1914290zo0 {
    public final /* synthetic */ C1180380giH LIZ;

    @Override // X.InterfaceC1914290zo0
    public final void clearCache() {
        this.LIZ.LJFF();
    }

    public C20271314Dk(C1180380giH c1180380giH) {
        this.LIZ = c1180380giH;
    }

    @Override // X.InterfaceC1914290zo0
    public final View LIZ(int i) {
        return this.LIZ.LIZ(i);
    }

    public final void LIZJ(int i) {
        C673850QOm c673850QOmLJ = this.LIZ.LJ();
        c673850QOmLJ.LIZ(i, 1);
        c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
    }

    @Override // X.InterfaceC1914290zo0
    public final void LIZIZ(List<Integer> optimizeList) {
        Intrinsics.checkNotNullParameter(optimizeList, "optimizeList");
        C673850QOm c673850QOmLJ = this.LIZ.LJ();
        Iterator<T> it = optimizeList.iterator();
        while (it.hasNext()) {
            c673850QOmLJ.LIZ(((Number) it.next()).intValue(), 1);
        }
        c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
    }
}
