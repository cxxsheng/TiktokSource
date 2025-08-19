package androidx.compose.animation;

import X.AbstractC389020F6z;
import X.AbstractC389240F7v;
import X.C0F47;
import X.C0F71;
import X.C0F74;
import X.C0F8D;
import X.C0FK7;
import X.C386500Eyr;
import X.C387380F0r;
import androidx.compose.animation.core.Transition;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class EnterExitTransitionElement extends AbstractC389240F7v<EnterExitTransitionModifierNode> {
    public final Transition<EnterExitState> LIZIZ;
    public final Transition<EnterExitState>.a<C0F47, C386500Eyr> LIZJ = null;
    public final Transition<EnterExitState>.a<C387380F0r, C386500Eyr> LIZLLL = null;
    public final Transition<EnterExitState>.a<C387380F0r, C386500Eyr> LJ = null;
    public final C0F71 LJFF;
    public final AbstractC389020F6z LJI;
    public final C0F8D LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return Intrinsics.areEqual(this.LIZIZ, enterExitTransitionElement.LIZIZ) && Intrinsics.areEqual(this.LIZJ, enterExitTransitionElement.LIZJ) && Intrinsics.areEqual(this.LIZLLL, enterExitTransitionElement.LIZLLL) && Intrinsics.areEqual(this.LJ, enterExitTransitionElement.LJ) && Intrinsics.areEqual(this.LJFF, enterExitTransitionElement.LJFF) && Intrinsics.areEqual(this.LJI, enterExitTransitionElement.LJI) && Intrinsics.areEqual(this.LJII, enterExitTransitionElement.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZIZ.hashCode() * 31;
        Transition<EnterExitState>.a<C0F47, C386500Eyr> aVar = this.LIZJ;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Transition<EnterExitState>.a<C387380F0r, C386500Eyr> aVar2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        Transition<EnterExitState>.a<C387380F0r, C386500Eyr> aVar3 = this.LJ;
        return ((((((iHashCode3 + (aVar3 != null ? aVar3.hashCode() : 0)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterExitTransitionElement(transition=");
        sb.append(this.LIZIZ);
        sb.append(", sizeAnimation=");
        sb.append(this.LIZJ);
        sb.append(", offsetAnimation=");
        sb.append(this.LIZLLL);
        sb.append(", slideAnimation=");
        sb.append(this.LJ);
        sb.append(", enter=");
        sb.append(this.LJFF);
        sb.append(", exit=");
        sb.append(this.LJI);
        sb.append(", graphicsLayerBlock=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new EnterExitTransitionModifierNode(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII);
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        EnterExitTransitionModifierNode enterExitTransitionModifierNode = (EnterExitTransitionModifierNode) c0fk7;
        enterExitTransitionModifierNode.n = this.LIZIZ;
        enterExitTransitionModifierNode.o = this.LIZJ;
        enterExitTransitionModifierNode.p = this.LIZLLL;
        enterExitTransitionModifierNode.q = this.LJ;
        enterExitTransitionModifierNode.r = this.LJFF;
        enterExitTransitionModifierNode.s = this.LJI;
        enterExitTransitionModifierNode.f5058t = this.LJII;
    }

    public EnterExitTransitionElement(Transition transition, C0F71 c0f71, AbstractC389020F6z abstractC389020F6z, C0F74 c0f74) {
        this.LIZIZ = transition;
        this.LJFF = c0f71;
        this.LJI = abstractC389020F6z;
        this.LJII = c0f74;
    }
}
