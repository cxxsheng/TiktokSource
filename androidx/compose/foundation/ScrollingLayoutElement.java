package androidx.compose.foundation;

import X.AbstractC389240F7v;
import X.C0FK7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ScrollingLayoutElement extends AbstractC389240F7v<ScrollingLayoutNode> {
    public final ScrollState LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new ScrollingLayoutNode(this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public final int hashCode() {
        int i;
        int iHashCode = this.LIZIZ.hashCode() * 31;
        int i2 = 1231;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (iHashCode + i) * 31;
        if (!this.LIZLLL) {
            i2 = 1237;
        }
        return i3 + i2;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        ScrollingLayoutNode scrollingLayoutNode = (ScrollingLayoutNode) c0fk7;
        scrollingLayoutNode.n = this.LIZIZ;
        scrollingLayoutNode.o = this.LIZJ;
        scrollingLayoutNode.p = this.LIZLLL;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        if (!Intrinsics.areEqual(this.LIZIZ, scrollingLayoutElement.LIZIZ) || this.LIZJ != scrollingLayoutElement.LIZJ || this.LIZLLL != scrollingLayoutElement.LIZLLL) {
            return false;
        }
        return true;
    }

    public ScrollingLayoutElement(ScrollState scrollState, boolean z, boolean z2) {
        this.LIZIZ = scrollState;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
