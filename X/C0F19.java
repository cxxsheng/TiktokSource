package X;

import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState;
import java.util.List;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0F19, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F19 {
    public final LazyStaggeredGridState LIZ;
    public final List<Integer> LIZIZ;
    public final C0F2L LIZJ;
    public final C0F2W LIZLLL;
    public final long LJ;
    public final boolean LJFF;
    public final C0F2Y LJI;
    public final int LJII;
    public final long LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;
    public final CoroutineScope LJIILIIL;
    public final C0F1D LJIILJJIL;
    public final LazyStaggeredGridLaneInfo LJIILL;
    public final int LJIILLIIL;

    public final long LIZ(C0F2L c0f2l, int i, int i2) {
        int i3;
        if (c0f2l.LJ().LIZ(i)) {
            i3 = this.LJIILLIIL;
            i2 = 0;
        } else {
            i3 = 1;
        }
        return C387980F2z.LIZ(i2, i3);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0F1D] */
    public C0F19(LazyStaggeredGridState lazyStaggeredGridState, List list, final C0F2L c0f2l, final C0F2W c0f2w, long j, final boolean z, final C0F2Y c0f2y, int i, long j2, int i2, int i3, boolean z2, int i4, CoroutineScope coroutineScope) {
        this.LIZ = lazyStaggeredGridState;
        this.LIZIZ = list;
        this.LIZJ = c0f2l;
        this.LIZLLL = c0f2w;
        this.LJ = j;
        this.LJFF = z;
        this.LJI = c0f2y;
        this.LJII = i;
        this.LJIIIIZZ = j2;
        this.LJIIIZ = i2;
        this.LJIIJ = i3;
        this.LJIIJJI = z2;
        this.LJIIL = i4;
        this.LJIILIIL = coroutineScope;
        this.LJIILJJIL = new C0F1C(z, c0f2l, c0f2y, c0f2w) { // from class: X.0F1D
            @Override // X.C0F1C
            public final C0F16 LIZ(int i5, int i6, int i7, Object obj, Object obj2, List<? extends C0FCX> list2) {
                C0F19 c0f19 = this.LJ;
                return new C0F16(i5, obj, list2, c0f19.LJFF, c0f19.LJIIL, i6, i7, c0f19.LJIIIZ, c0f19.LJIIJ, obj2, c0f19.LIZ.LJIJJ);
            }
        };
        this.LJIILL = lazyStaggeredGridState.LIZJ;
        this.LJIILLIIL = c0f2w.LIZIZ.length;
    }
}
