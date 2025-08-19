package X;

import io.github.alexzhirkevich.compottie.LottieComposition;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.effects.LayerEffect;
import io.github.alexzhirkevich.compottie.internal.helpers.LottieBlendMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Mask;
import io.github.alexzhirkevich.compottie.internal.helpers.MatteMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUL, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUL extends C0EUK {
    public final LottieComposition LJJ;
    public String LJJI;
    public List<? extends LayerEffect> LJJIFFI;
    public final Transform LJJII;
    public final String LJJIII;

    @Override // X.C0EUM
    public final boolean LIZ() {
        return false;
    }

    @Override // X.C0EUM
    public final boolean LJI() {
        return false;
    }

    @Override // X.C0EUM
    public final float LJIIIIZZ() {
        return 1.0f;
    }

    @Override // X.C0EUM
    public final MatteMode LJIIIZ() {
        return null;
    }

    @Override // X.C0EUM
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.C0EUM
    public final Float LJIIJJI() {
        return null;
    }

    @Override // X.C0EUM
    public final Boolean LJIILIIL() {
        return null;
    }

    @Override // X.C0EUM
    public final List<Mask> LJIILL() {
        return null;
    }

    @Override // X.C0EUM
    public final Float LJIL() {
        return null;
    }

    @Override // X.C0EUK
    public final AnimatedNumber LJJIJIL() {
        return null;
    }

    @Override // X.C0EUM
    public final Integer getIndex() {
        return null;
    }

    @Override // X.C0EUM
    public final Integer getParent() {
        return null;
    }

    @Override // X.C0EUM
    public final Float getStartTime() {
        return null;
    }

    @Override // X.C0EUM
    public final Transform LJIIZILJ() {
        return this.LJJII;
    }

    @Override // X.C0EUM
    public final Boolean LJIJI() {
        return Boolean.FALSE;
    }

    @Override // X.C0EUN
    public final String LJJIIJ() {
        return this.LJJI;
    }

    @Override // X.C0EUM
    public final List<LayerEffect> getEffects() {
        return this.LJJIFFI;
    }

    @Override // X.C0EUG
    public final String getName() {
        return this.LJJIII;
    }

    @Override // X.C0EUM
    public final byte LJIJJ() {
        LottieBlendMode.Companion.getClass();
        return (byte) 0;
    }

    @Override // X.C0EUK
    public final float LJJIJIIJI() {
        return this.LJJ.LIZ.LIZJ;
    }

    @Override // X.C0EUK
    public final float LJJIJL() {
        return this.LJJ.LIZ.LIZIZ;
    }

    @Override // X.C0EUM
    public final C0EUM LIZIZ() {
        return new C0EUL(this.LJJ.LIZ());
    }

    @Override // X.C0EUN
    public final void LJJIIZI(String str) {
        this.LJJI = str;
    }

    @Override // X.C0EUM
    public final void setEffects(List<? extends LayerEffect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJJIFFI = list;
    }

    @Override // X.C0EUK
    public final List<C0EUM> LJJIJ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return this.LJJ.LIZ.LJI;
    }

    public C0EUL(LottieComposition composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        this.LJJ = composition;
        this.LJJI = "";
        this.LJJIFFI = CollectionsKt__CollectionsKt.emptyList();
        this.LJJII = new Transform(0);
        this.LJJIII = "__compottie_container";
    }
}
