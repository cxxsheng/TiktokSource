package androidx.compose.ui.graphics;

import X.AbstractC389240F7v;
import X.AbstractC389370F8i;
import X.C0F73;
import X.C0FBA;
import X.C0FK2;
import X.C0FK7;
import X.InterfaceC388400F4p;
import androidx.compose.ui.node.NodeCoordinator;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GraphicsLayerElement extends AbstractC389240F7v<SimpleGraphicsLayerModifier> {
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final float LJIIJ;
    public final long LJIIJJI;
    public final InterfaceC388400F4p LJIIL;
    public final boolean LJIILIIL;
    public final AbstractC389370F8i LJIILJJIL;
    public final long LJIILL;
    public final long LJIILLIIL;
    public final int LJIIZILJ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new SimpleGraphicsLayerModifier(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ);
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int iFloatToIntBits = ((((((((((((((((((Float.floatToIntBits(this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI)) * 31) + Float.floatToIntBits(this.LJII)) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31) + Float.floatToIntBits(this.LJIIIZ)) * 31) + Float.floatToIntBits(this.LJIIJ)) * 31;
        long j = this.LJIIJJI;
        int i2 = C0F73.LIZJ;
        int iHashCode2 = (((iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIL.hashCode()) * 31;
        if (this.LJIILIIL) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (iHashCode2 + i) * 31;
        AbstractC389370F8i abstractC389370F8i = this.LJIILJJIL;
        if (abstractC389370F8i == null) {
            iHashCode = 0;
        } else {
            iHashCode = abstractC389370F8i.hashCode();
        }
        int i4 = (i3 + iHashCode) * 31;
        long j2 = this.LJIILL;
        int i5 = C0FBA.LJIIIIZZ;
        return ((((i4 + ULong.m2052hashCodeimpl(j2)) * 31) + ULong.m2052hashCodeimpl(this.LJIILLIIL)) * 31) + this.LJIIZILJ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.LIZIZ);
        sb.append(", scaleY=");
        sb.append(this.LIZJ);
        sb.append(", alpha=");
        sb.append(this.LIZLLL);
        sb.append(", translationX=");
        sb.append(this.LJ);
        sb.append(", translationY=");
        sb.append(this.LJFF);
        sb.append(", shadowElevation=");
        sb.append(this.LJI);
        sb.append(", rotationX=");
        sb.append(this.LJII);
        sb.append(", rotationY=");
        sb.append(this.LJIIIIZZ);
        sb.append(", rotationZ=");
        sb.append(this.LJIIIZ);
        sb.append(", cameraDistance=");
        sb.append(this.LJIIJ);
        sb.append(", transformOrigin=");
        sb.append((Object) C0F73.LIZJ(this.LJIIJJI));
        sb.append(", shape=");
        sb.append(this.LJIIL);
        sb.append(", clip=");
        sb.append(this.LJIILIIL);
        sb.append(", renderEffect=");
        sb.append(this.LJIILJJIL);
        sb.append(", ambientShadowColor=");
        sb.append((Object) C0FBA.LJII(this.LJIILL));
        sb.append(", spotShadowColor=");
        sb.append((Object) C0FBA.LJII(this.LJIILLIIL));
        sb.append(", compositingStrategy=");
        int i = this.LJIIZILJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CompositingStrategy(value=");
        sb2.append(i);
        sb2.append(')');
        sb.append((Object) StringBuilderCache.release(sb2));
        sb.append(')');
        return sb.toString();
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        SimpleGraphicsLayerModifier simpleGraphicsLayerModifier = (SimpleGraphicsLayerModifier) c0fk7;
        simpleGraphicsLayerModifier.n = this.LIZIZ;
        simpleGraphicsLayerModifier.o = this.LIZJ;
        simpleGraphicsLayerModifier.p = this.LIZLLL;
        simpleGraphicsLayerModifier.q = this.LJ;
        simpleGraphicsLayerModifier.r = this.LJFF;
        simpleGraphicsLayerModifier.s = this.LJI;
        simpleGraphicsLayerModifier.f5068t = this.LJII;
        simpleGraphicsLayerModifier.u = this.LJIIIIZZ;
        simpleGraphicsLayerModifier.v = this.LJIIIZ;
        simpleGraphicsLayerModifier.w = this.LJIIJ;
        simpleGraphicsLayerModifier.x = this.LJIIJJI;
        simpleGraphicsLayerModifier.y = this.LJIIL;
        simpleGraphicsLayerModifier.z = this.LJIILIIL;
        simpleGraphicsLayerModifier.A = this.LJIILJJIL;
        simpleGraphicsLayerModifier.B = this.LJIILL;
        simpleGraphicsLayerModifier.C = this.LJIILLIIL;
        simpleGraphicsLayerModifier.D = this.LJIIZILJ;
        NodeCoordinator nodeCoordinator = C0FK2.LIZLLL(simpleGraphicsLayerModifier, 2).j;
        if (nodeCoordinator != null) {
            nodeCoordinator.LLIFFJFJJ(simpleGraphicsLayerModifier.E, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        if (Float.compare(this.LIZIZ, graphicsLayerElement.LIZIZ) != 0 || Float.compare(this.LIZJ, graphicsLayerElement.LIZJ) != 0 || Float.compare(this.LIZLLL, graphicsLayerElement.LIZLLL) != 0 || Float.compare(this.LJ, graphicsLayerElement.LJ) != 0 || Float.compare(this.LJFF, graphicsLayerElement.LJFF) != 0 || Float.compare(this.LJI, graphicsLayerElement.LJI) != 0 || Float.compare(this.LJII, graphicsLayerElement.LJII) != 0 || Float.compare(this.LJIIIIZZ, graphicsLayerElement.LJIIIIZZ) != 0 || Float.compare(this.LJIIIZ, graphicsLayerElement.LJIIIZ) != 0 || Float.compare(this.LJIIJ, graphicsLayerElement.LJIIJ) != 0) {
            return false;
        }
        long j = this.LJIIJJI;
        long j2 = graphicsLayerElement.LJIIJJI;
        int i = C0F73.LIZJ;
        if (j != j2 || !Intrinsics.areEqual(this.LJIIL, graphicsLayerElement.LJIIL) || this.LJIILIIL != graphicsLayerElement.LJIILIIL || !Intrinsics.areEqual(this.LJIILJJIL, graphicsLayerElement.LJIILJJIL)) {
            return false;
        }
        long j3 = this.LJIILL;
        long j4 = graphicsLayerElement.LJIILL;
        int i2 = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j3, j4) && ULong.m2047equalsimpl0(this.LJIILLIIL, graphicsLayerElement.LJIILLIIL) && this.LJIIZILJ == graphicsLayerElement.LJIIZILJ) {
            return true;
        }
        return false;
    }

    public GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, InterfaceC388400F4p interfaceC388400F4p, boolean z, AbstractC389370F8i abstractC389370F8i, long j2, long j3, int i) {
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = f5;
        this.LJI = f6;
        this.LJII = f7;
        this.LJIIIIZZ = f8;
        this.LJIIIZ = f9;
        this.LJIIJ = f10;
        this.LJIIJJI = j;
        this.LJIIL = interfaceC388400F4p;
        this.LJIILIIL = z;
        this.LJIILJJIL = abstractC389370F8i;
        this.LJIILL = j2;
        this.LJIILLIIL = j3;
        this.LJIIZILJ = i;
    }
}
