package androidx.compose.foundation.lazy.staggeredgrid;

import X.C0F2L;
import X.C0F2N;
import X.C0F5S;
import X.C0FTM;
import X.C1IOV;
import X.C387640F1r;
import X.C387680F1v;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.ComposerImpl;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS23S0202000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LazyStaggeredGridItemProviderImpl implements C0F2L {
    public final LazyStaggeredGridState LIZ;
    public final C387640F1r LIZIZ;
    public final C0F2N LIZJ;

    @Override // X.C0F2L
    public final C0F2N LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0F2L
    public final C387680F1v LJ() {
        return this.LIZIZ.LIZIZ;
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    @Override // X.C0F2J
    public final int getItemCount() {
        return this.LIZIZ.LJFF().LIZIZ;
    }

    @Override // X.C0F2J
    public final int LIZIZ(Object obj) {
        return this.LIZJ.LIZIZ(obj);
    }

    @Override // X.C0F2J
    public final Object LIZJ(int i) {
        return this.LIZIZ.LJ(i);
    }

    @Override // X.C0F2J
    public final Object getKey(int i) {
        Object key = this.LIZJ.getKey(i);
        if (key == null) {
            return this.LIZIZ.LJI(i);
        }
        return key;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyStaggeredGridItemProviderImpl)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZIZ, ((LazyStaggeredGridItemProviderImpl) obj).LIZIZ);
    }

    public LazyStaggeredGridItemProviderImpl(LazyStaggeredGridState lazyStaggeredGridState, C387640F1r c387640F1r, NearestRangeKeyIndexMap nearestRangeKeyIndexMap) {
        this.LIZ = lazyStaggeredGridState;
        this.LIZIZ = c387640F1r;
        this.LIZJ = nearestRangeKeyIndexMap;
    }

    @Override // X.C0F2J
    public final void LJFF(int i, Object obj, C0F5S c0f5s, int i2) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(89098518);
        LazyLayoutPinnableItemKt.LIZ(obj, i, this.LIZ.LJIJI, C0FTM.LIZIZ(composerImplLJIJJLI, 608834466, new ALambdaS198S0101000_8(this, i, 5)), composerImplLJIJJLI, ((i2 << 3) & 112) | 3592);
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS23S0202000_8(this, i, obj, i2, 2);
        }
    }
}
