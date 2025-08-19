package X;

import androidx.compose.ui.graphics.vector.GroupComponent;
import androidx.compose.ui.graphics.vector.PathComponent;

/* renamed from: X.0FAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390030FAw {
    public static final void LIZ(GroupComponent groupComponent, C390040FAx c390040FAx) {
        int size = c390040FAx.j.size();
        for (int i = 0; i < size; i++) {
            C0FB7 c0fb7 = c390040FAx.j.get(i);
            if (c0fb7 instanceof C0FB0) {
                PathComponent pathComponent = new PathComponent();
                C0FB0 c0fb0 = (C0FB0) c0fb7;
                pathComponent.LIZLLL = c0fb0.b;
                pathComponent.LJIILIIL = true;
                pathComponent.LIZJ();
                pathComponent.LJIJ.LJI(c0fb0.c);
                pathComponent.LIZJ();
                pathComponent.LIZJ();
                pathComponent.LIZIZ = c0fb0.d;
                pathComponent.LIZJ();
                pathComponent.LIZJ = c0fb0.e;
                pathComponent.LIZJ();
                pathComponent.LJI = c0fb0.f;
                pathComponent.LIZJ();
                pathComponent.LJ = c0fb0.g;
                pathComponent.LIZJ();
                pathComponent.LJFF = c0fb0.h;
                pathComponent.LJIILJJIL = true;
                pathComponent.LIZJ();
                pathComponent.LJII = c0fb0.i;
                pathComponent.LJIILJJIL = true;
                pathComponent.LIZJ();
                pathComponent.LJIIIIZZ = c0fb0.j;
                pathComponent.LJIILJJIL = true;
                pathComponent.LIZJ();
                pathComponent.LJIIIZ = c0fb0.k;
                pathComponent.LJIILJJIL = true;
                pathComponent.LIZJ();
                pathComponent.LJIIJ = c0fb0.l;
                pathComponent.LJIILL = true;
                pathComponent.LIZJ();
                pathComponent.LJIIJJI = c0fb0.f1539m;
                pathComponent.LJIILL = true;
                pathComponent.LIZJ();
                pathComponent.LJIIL = c0fb0.n;
                pathComponent.LJIILL = true;
                pathComponent.LIZJ();
                groupComponent.LJ(i, pathComponent);
            } else if (c0fb7 instanceof C390040FAx) {
                GroupComponent groupComponent2 = new GroupComponent();
                C390040FAx c390040FAx2 = (C390040FAx) c0fb7;
                groupComponent2.LJIIJ = c390040FAx2.a;
                groupComponent2.LIZJ();
                groupComponent2.LJIIJJI = c390040FAx2.b;
                groupComponent2.LJIJ = true;
                groupComponent2.LIZJ();
                groupComponent2.LJIILJJIL = c390040FAx2.e;
                groupComponent2.LJIJ = true;
                groupComponent2.LIZJ();
                groupComponent2.LJIILL = c390040FAx2.f;
                groupComponent2.LJIJ = true;
                groupComponent2.LIZJ();
                groupComponent2.LJIILLIIL = c390040FAx2.g;
                groupComponent2.LJIJ = true;
                groupComponent2.LIZJ();
                groupComponent2.LJIIZILJ = c390040FAx2.h;
                groupComponent2.LJIJ = true;
                groupComponent2.LIZJ();
                groupComponent2.LJIIL = c390040FAx2.c;
                groupComponent2.LJIJ = true;
                groupComponent2.LIZJ();
                groupComponent2.LJIILIIL = c390040FAx2.d;
                groupComponent2.LJIJ = true;
                groupComponent2.LIZJ();
                groupComponent2.LJFF = c390040FAx2.i;
                groupComponent2.LJI = true;
                groupComponent2.LIZJ();
                LIZ(groupComponent2, c390040FAx2);
                groupComponent.LJ(i, groupComponent2);
            }
        }
    }
}
