package androidx.compose.ui.draw;

import X.AbstractC389240F7v;
import X.C0F24;
import X.C0F4O;
import X.C0FD9;
import X.C0FG0;
import X.C0FK2;
import X.C0FK7;
import X.C387000Ezf;
import androidx.compose.ui.graphics.painter.Painter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PainterElement extends AbstractC389240F7v<PainterNode> {
    public final Painter LIZIZ;
    public final boolean LIZJ;
    public final C0F24 LIZLLL;
    public final C0F4O LJ;
    public final float LJFF;
    public final C0FD9 LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return Intrinsics.areEqual(this.LIZIZ, painterElement.LIZIZ) && this.LIZJ == painterElement.LIZJ && Intrinsics.areEqual(this.LIZLLL, painterElement.LIZLLL) && Intrinsics.areEqual(this.LJ, painterElement.LJ) && Float.compare(this.LJFF, painterElement.LJFF) == 0 && Intrinsics.areEqual(this.LJI, painterElement.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZIZ.hashCode() * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + Float.floatToIntBits(this.LJFF)) * 31;
        C0FD9 c0fd9 = this.LJI;
        return iHashCode + (c0fd9 == null ? 0 : c0fd9.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PainterElement(painter=");
        sb.append(this.LIZIZ);
        sb.append(", sizeToIntrinsics=");
        sb.append(this.LIZJ);
        sb.append(", alignment=");
        sb.append(this.LIZLLL);
        sb.append(", contentScale=");
        sb.append(this.LJ);
        sb.append(", alpha=");
        sb.append(this.LJFF);
        sb.append(", colorFilter=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new PainterNode(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        boolean z;
        PainterNode painterNode = (PainterNode) c0fk7;
        boolean z2 = painterNode.o;
        boolean z3 = this.LIZJ;
        if (z2 != z3 || (z3 && !C387000Ezf.LIZ(painterNode.n.LJII(), this.LIZIZ.LJII()))) {
            z = true;
        } else {
            z = false;
        }
        painterNode.n = this.LIZIZ;
        painterNode.o = this.LIZJ;
        painterNode.p = this.LIZLLL;
        painterNode.q = this.LJ;
        painterNode.r = this.LJFF;
        painterNode.s = this.LJI;
        if (z) {
            C0FK2.LJ(painterNode).LJJIJ();
        }
        C0FG0.LIZ(painterNode);
    }

    public PainterElement(Painter painter, boolean z, C0F24 c0f24, C0F4O c0f4o, float f, C0FD9 c0fd9) {
        this.LIZIZ = painter;
        this.LIZJ = z;
        this.LIZLLL = c0f24;
        this.LJ = c0f4o;
        this.LJFF = f;
        this.LJI = c0fd9;
    }
}
