package androidx.compose.foundation.lazy;

import X.C0F10;
import X.C0F2N;
import X.C0F5S;
import X.C0FTM;
import X.C1IOV;
import X.C387650F1s;
import X.InterfaceC387440F0x;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.ComposerImpl;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS23S0202000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LazyListItemProviderImpl implements InterfaceC387440F0x {
    public final LazyListState LIZ;
    public final C387650F1s LIZIZ;
    public final C0F10 LIZJ;
    public final C0F2N LIZLLL;

    @Override // X.InterfaceC387440F0x
    public final C0F2N LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC387440F0x
    public final C0F10 LJII() {
        return this.LIZJ;
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    @Override // X.InterfaceC387440F0x
    public final List<Integer> LIZLLL() {
        this.LIZIZ.getClass();
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C0F2J
    public final int getItemCount() {
        return this.LIZIZ.LJFF().LIZIZ;
    }

    @Override // X.C0F2J
    public final int LIZIZ(Object obj) {
        return this.LIZLLL.LIZIZ(obj);
    }

    @Override // X.C0F2J
    public final Object LIZJ(int i) {
        return this.LIZIZ.LJ(i);
    }

    @Override // X.C0F2J
    public final Object getKey(int i) {
        Object key = this.LIZLLL.getKey(i);
        if (key == null) {
            return this.LIZIZ.LJI(i);
        }
        return key;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyListItemProviderImpl)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZIZ, ((LazyListItemProviderImpl) obj).LIZIZ);
    }

    public LazyListItemProviderImpl(LazyListState lazyListState, C387650F1s c387650F1s, C0F10 c0f10, NearestRangeKeyIndexMap nearestRangeKeyIndexMap) {
        this.LIZ = lazyListState;
        this.LIZIZ = c387650F1s;
        this.LIZJ = c0f10;
        this.LIZLLL = nearestRangeKeyIndexMap;
    }

    @Override // X.C0F2J
    public final void LJFF(int i, Object obj, C0F5S c0f5s, int i2) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-462424778);
        LazyLayoutPinnableItemKt.LIZ(obj, i, this.LIZ.LJIJI, C0FTM.LIZIZ(composerImplLJIJJLI, -824725566, new ALambdaS198S0101000_8(this, i, 2)), composerImplLJIJJLI, ((i2 << 3) & 112) | 3592);
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS23S0202000_8(this, i, obj, i2, 0);
        }
    }
}
