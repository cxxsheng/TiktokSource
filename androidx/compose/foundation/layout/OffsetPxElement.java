package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C387140Ezt;
import X.C387380F0r;
import X.InterfaceC371120Ea3;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class OffsetPxElement extends AbstractC389240F7v<OffsetPxNode> {
    public final Function1<InterfaceC371120Ea3, C387380F0r> LIZIZ;
    public final boolean LIZJ = true;
    public final Function1<C387140Ezt, Unit> LIZLLL;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new OffsetPxNode(this.LIZIZ, this.LIZJ);
    }

    public final int hashCode() {
        int i;
        int iHashCode = this.LIZIZ.hashCode() * 31;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iHashCode + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OffsetPxModifier(offset=");
        sb.append(this.LIZIZ);
        sb.append(", rtlAware=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        OffsetPxNode offsetPxNode = (OffsetPxNode) c0fk7;
        offsetPxNode.n = this.LIZIZ;
        offsetPxNode.o = this.LIZJ;
    }

    public final boolean equals(Object obj) {
        OffsetPxElement offsetPxElement;
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetPxElement) {
            offsetPxElement = (OffsetPxElement) obj;
        } else {
            offsetPxElement = null;
        }
        if (offsetPxElement != null && Intrinsics.areEqual(this.LIZIZ, offsetPxElement.LIZIZ) && this.LIZJ == offsetPxElement.LIZJ) {
            return true;
        }
        return false;
    }

    public OffsetPxElement(Function1 function1, Function1 function12) {
        this.LIZIZ = function1;
        this.LIZLLL = function12;
    }
}
