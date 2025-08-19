package androidx.compose.foundation.lazy.grid;

import X.C0F2K;
import X.C0F2N;
import X.C0F5S;
import X.C0FTM;
import X.C1IOV;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.ComposerImpl;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS23S0202000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LazyGridItemProviderImpl implements C0F2K {
    public final LazyGridState LIZ;
    public final LazyGridIntervalContent LIZIZ;
    public final C0F2N LIZJ;

    @Override // X.C0F2K
    public final C0F2N LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0F2K
    public final LazyGridSpanLayoutProvider LJI() {
        return this.LIZIZ.LIZ;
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
        if (!(obj instanceof LazyGridItemProviderImpl)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZIZ, ((LazyGridItemProviderImpl) obj).LIZIZ);
    }

    public LazyGridItemProviderImpl(LazyGridState lazyGridState, LazyGridIntervalContent lazyGridIntervalContent, NearestRangeKeyIndexMap nearestRangeKeyIndexMap) {
        this.LIZ = lazyGridState;
        this.LIZIZ = lazyGridIntervalContent;
        this.LIZJ = nearestRangeKeyIndexMap;
    }

    @Override // X.C0F2J
    public final void LJFF(int i, Object obj, C0F5S c0f5s, int i2) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1493551140);
        LazyLayoutPinnableItemKt.LIZ(obj, i, this.LIZ.LJIJ, C0FTM.LIZIZ(composerImplLJIJJLI, 726189336, new ALambdaS198S0101000_8(this, i, 3)), composerImplLJIJJLI, ((i2 << 3) & 112) | 3592);
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS23S0202000_8(this, i, obj, i2, 1);
        }
    }
}
