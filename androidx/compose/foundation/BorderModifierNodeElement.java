package androidx.compose.foundation;

import X.AbstractC389240F7v;
import X.C0F22;
import X.C0FK7;
import X.C386750EzG;
import X.InterfaceC388400F4p;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class BorderModifierNodeElement extends AbstractC389240F7v<BorderModifierNode> {
    public final float LIZIZ;
    public final C0F22 LIZJ;
    public final InterfaceC388400F4p LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return C386750EzG.LIZIZ(this.LIZIZ, borderModifierNodeElement.LIZIZ) && Intrinsics.areEqual(this.LIZJ, borderModifierNodeElement.LIZJ) && Intrinsics.areEqual(this.LIZLLL, borderModifierNodeElement.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BorderModifierNodeElement(width=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZIZ));
        sb.append(", brush=");
        sb.append(this.LIZJ);
        sb.append(", shape=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new BorderModifierNode(this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public final int hashCode() {
        return (((Float.floatToIntBits(this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        BorderModifierNode borderModifierNode = (BorderModifierNode) c0fk7;
        float f = this.LIZIZ;
        if (!C386750EzG.LIZIZ(borderModifierNode.q, f)) {
            borderModifierNode.q = f;
            borderModifierNode.f5060t.LJLJI();
        }
        C0F22 c0f22 = this.LIZJ;
        if (!Intrinsics.areEqual(borderModifierNode.r, c0f22)) {
            borderModifierNode.r = c0f22;
            borderModifierNode.f5060t.LJLJI();
        }
        InterfaceC388400F4p interfaceC388400F4p = this.LIZLLL;
        if (!Intrinsics.areEqual(borderModifierNode.s, interfaceC388400F4p)) {
            borderModifierNode.s = interfaceC388400F4p;
            borderModifierNode.f5060t.LJLJI();
        }
    }

    public BorderModifierNodeElement(float f, C0F22 c0f22, InterfaceC388400F4p interfaceC388400F4p) {
        this.LIZIZ = f;
        this.LIZJ = c0f22;
        this.LIZLLL = interfaceC388400F4p;
    }
}
