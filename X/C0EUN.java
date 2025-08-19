package X;

import Y.AObjectS17S0000000_8;
import Y.AObjectS490S0100000_8;
import android.os.Build;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape;
import io.github.alexzhirkevich.compottie.internal.helpers.Mask;
import io.github.alexzhirkevich.compottie.internal.helpers.MaskMode;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0EUN, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0EUN implements C0EUM {
    public String LIZ;
    public final float[] LIZIZ = C0EUY.LIZ();
    public final C0FJY LIZJ = C0F8Z.LIZ();
    public final float[] LIZLLL = C0EUY.LIZ();
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final C369590EUg LJIIIZ;
    public final C369590EUg LJIIJ;
    public final Lazy LJIIJJI;
    public final C369590EUg LJIIL;
    public List<C0EUM> LJIILIIL;
    public C0EUM LJIILJJIL;
    public C0EUN LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public C0EU1 LJIJ;

    public abstract void LJJIFFI(InterfaceC388360F4l interfaceC388360F4l, float[] fArr, float f, C0EV2 c0ev2);

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
    }

    @Override // X.C0EUM
    public final C0EUM LJIILJJIL() {
        return this.LJIILJJIL;
    }

    public String LJJIIJ() {
        return this.LIZ;
    }

    @Override // X.C0EUM
    public final C369510ETy LJIIL() {
        return (C369510ETy) this.LJIIZILJ.getValue();
    }

    public final InterfaceC369350ETi LJJII() {
        return (InterfaceC369350ETi) this.LJ.getValue();
    }

    public final InterfaceC369350ETi LJJIII() {
        return (InterfaceC369350ETi) this.LJII.getValue();
    }

    public final boolean LJJIIJZLJL() {
        List<Mask> listLJIILL;
        if (Intrinsics.areEqual(LJIJI(), Boolean.FALSE) || (listLJIILL = LJIILL()) == null || listLJIILL.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void LJJ() {
        if (this.LJIILIIL != null) {
            return;
        }
        if (this.LJIILJJIL == null) {
            this.LJIILIIL = new ArrayList();
            return;
        }
        this.LJIILIIL = new ArrayList();
        for (C0EUM c0eumLJIILJJIL = this.LJIILJJIL; c0eumLJIILJJIL != null; c0eumLJIILJJIL = c0eumLJIILJJIL.LJIILJJIL()) {
            List<C0EUM> list = this.LJIILIIL;
            if (list != null) {
                list.add(c0eumLJIILJJIL);
            }
        }
    }

    public C0EUN() {
        C0EUY.LIZ();
        this.LJ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 18));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(19));
        this.LJI = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(20));
        this.LJII = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(21));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(22));
        this.LJIIIZ = new C369590EUg();
        this.LJIIJ = new C369590EUg();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 19));
        this.LJIIL = new C369590EUg();
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 20));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 21));
    }

    public void LJJIIZI(String str) {
        this.LIZ = str;
    }

    @Override // X.C0EUM
    public final boolean LJIJ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return ((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(LIZ()))).booleanValue();
    }

    public final void LJJI(InterfaceC372460EcD interfaceC372460EcD) {
        C369590EUg c369590EUg = this.LJIIL;
        float f = 1;
        interfaceC372460EcD.LIZLLL(c369590EUg.LIZ - f, c369590EUg.LIZIZ - f, c369590EUg.LIZJ + f, c369590EUg.LIZLLL + f, (InterfaceC369350ETi) this.LJFF.getValue());
    }

    @Override // X.C0EUM
    public final boolean LJFF(C0EV2 state) {
        float fFloatValue;
        float fFloatValue2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (LJIJ(state)) {
            return false;
        }
        Float fLJIL = LJIL();
        if (fLJIL != null) {
            fFloatValue = fLJIL.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Float fLJIIJJI = LJIIJJI();
        if (fLJIIJJI != null) {
            fFloatValue2 = fLJIIJJI.floatValue();
        } else {
            fFloatValue2 = Float.MAX_VALUE;
        }
        float f = state.LIZLLL;
        if (fFloatValue > f || f > fFloatValue2) {
            return false;
        }
        return true;
    }

    @Override // X.C0EUM
    public C0EU1 LJII(C0EUW c0euw, C0EV2 state) {
        C0EU1 c0eu1;
        Intrinsics.checkNotNullParameter(state, "state");
        String strLJJIIJ = LJJIIJ();
        if (strLJJIIJ != null && c0euw != null) {
            c0eu1 = (C0EU1) ((LinkedHashMap) c0euw.LIZ).get(strLJJIIJ);
            if (c0eu1 == null) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJJIIJ, new String[]{"/"}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit$default) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = ((ArrayList) c0euw.LIZIZ).iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    List list = (List) pair.getFirst();
                    c0eu1 = (C0EU1) pair.getSecond();
                    if (AnonymousClass0251.LIZ(arrayList, list)) {
                        break;
                    }
                }
                c0eu1 = null;
            }
        } else {
            c0eu1 = null;
        }
        this.LJIJ = c0eu1;
        LJIIZILJ().getClass();
        return this.LJIJ;
    }

    public final void LJJIIZ(C369590EUg c369590EUg, float[] fArr, C0EV2 c0ev2) {
        C0F8Q c0f8qLIZIZ;
        this.LJIIIZ.LIZJ(0.0f, 0.0f, 0.0f, 0.0f);
        if (!LJJIIJZLJL()) {
            return;
        }
        List<Mask> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            int size = listLJIILL.size();
            for (int i = 0; i < size; i++) {
                Mask mask = listLJIILL.get(i);
                AnimatedShape animatedShape = mask.LIZIZ;
                if (animatedShape != null && (c0f8qLIZIZ = animatedShape.LIZIZ(c0ev2)) != null) {
                    C0ETR.LIZ(this.LIZJ, c0f8qLIZIZ);
                    this.LIZJ.LJFF(fArr);
                    String str = mask.LIZLLL;
                    MaskMode.Companion.getClass();
                    if (Intrinsics.areEqual(str, MaskMode.LIZIZ) || Intrinsics.areEqual(str, MaskMode.LIZLLL) || mask.LIZ) {
                        return;
                    }
                    C369590EUg c369590EUg2 = this.LJIIIZ;
                    C370530EXw other = this.LIZJ.LJIIZILJ();
                    Intrinsics.checkNotNullParameter(c369590EUg2, "<this>");
                    Intrinsics.checkNotNullParameter(other, "other");
                    float f = other.LIZ;
                    if (f < other.LIZJ && other.LIZIZ < other.LIZLLL) {
                        float f2 = c369590EUg2.LIZ;
                        if (f2 < c369590EUg2.LIZJ && c369590EUg2.LIZIZ < c369590EUg2.LIZLLL) {
                            c369590EUg2.LIZ = Math.min(f2, f);
                            c369590EUg2.LIZIZ = Math.min(c369590EUg2.LIZIZ, other.LIZIZ);
                            c369590EUg2.LIZJ = Math.max(c369590EUg2.LIZJ, other.LIZJ);
                            c369590EUg2.LIZLLL = Math.max(c369590EUg2.LIZLLL, other.LIZLLL);
                        } else {
                            C0EUR.LIZJ(c369590EUg2, other);
                        }
                    }
                }
            }
        }
        C0EUR.LIZIZ(c369590EUg, this.LJIIIZ);
    }

    public final void LIZLLL(InterfaceC372460EcD interfaceC372460EcD, float[] fArr, C0EV2 c0ev2) {
        C0F8Q c0f8qLIZIZ;
        C0F8Q c0f8qLIZIZ2;
        C0F8Q c0f8qLIZIZ3;
        C0F8Q c0f8qLIZIZ4;
        C0F8Q c0f8qLIZIZ5;
        C0F8Q c0f8qLIZIZ6;
        C369760EUx.LIZ(interfaceC372460EcD, this.LJIIL, (InterfaceC369350ETi) this.LJI.getValue());
        if (Build.VERSION.SDK_INT <= 27) {
            LJJI(interfaceC372460EcD);
        }
        List<Mask> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            int size = listLJIILL.size();
            for (int i = 0; i < size; i++) {
                Mask mask = listLJIILL.get(i);
                String str = mask.LIZLLL;
                MaskMode.Companion.getClass();
                float fCoerceIn = 1.0f;
                if (Intrinsics.areEqual(str, MaskMode.LIZIZ)) {
                    if (((Boolean) this.LJIILLIIL.getValue()).booleanValue()) {
                        LJJII().setAlpha(1.0f);
                        C0EUS.LIZ(interfaceC372460EcD, this.LJIIL, LJJII());
                    }
                } else if (Intrinsics.areEqual(str, MaskMode.LIZLLL)) {
                    if (i == 0) {
                        LJJII().LJII(C0FBA.LIZIZ);
                        LJJII().setAlpha(1.0f);
                        C0EUS.LIZ(interfaceC372460EcD, this.LJIIL, LJJII());
                    }
                    if (mask.LIZ) {
                        C0EUS.LIZIZ(interfaceC372460EcD, this.LJIIL, LJJIII());
                        C0EUS.LIZ(interfaceC372460EcD, this.LJIIL, LJJII());
                        InterfaceC369350ETi interfaceC369350ETiLJJIII = LJJIII();
                        AnimatedNumber animatedNumber = mask.LIZJ;
                        if (animatedNumber != null) {
                            fCoerceIn = RangesKt___RangesKt.coerceIn(C0EU7.LJI(animatedNumber, c0ev2), 0.0f, 1.0f);
                        }
                        interfaceC369350ETiLJJIII.setAlpha(fCoerceIn);
                        AnimatedShape animatedShape = mask.LIZIZ;
                        if (animatedShape != null && (c0f8qLIZIZ6 = animatedShape.LIZIZ(c0ev2)) != null) {
                            C0ETR.LIZ(this.LIZJ, c0f8qLIZIZ6);
                            this.LIZJ.LJFF(fArr);
                            interfaceC372460EcD.LJIILLIIL(this.LIZJ, LJJIII());
                            interfaceC372460EcD.restore();
                        }
                    } else {
                        AnimatedShape animatedShape2 = mask.LIZIZ;
                        if (animatedShape2 != null && (c0f8qLIZIZ5 = animatedShape2.LIZIZ(c0ev2)) != null) {
                            C0ETR.LIZ(this.LIZJ, c0f8qLIZIZ5);
                            this.LIZJ.LJFF(fArr);
                            interfaceC372460EcD.LJIILLIIL(this.LIZJ, LJJIII());
                        }
                    }
                } else if (Intrinsics.areEqual(str, MaskMode.LJ)) {
                    if (mask.LIZ) {
                        C0EUS.LIZIZ(interfaceC372460EcD, this.LJIIL, (InterfaceC369350ETi) this.LJI.getValue());
                        C0EUS.LIZ(interfaceC372460EcD, this.LJIIL, LJJII());
                        InterfaceC369350ETi interfaceC369350ETiLJJIII2 = LJJIII();
                        AnimatedNumber animatedNumber2 = mask.LIZJ;
                        if (animatedNumber2 != null) {
                            fCoerceIn = RangesKt___RangesKt.coerceIn(C0EU7.LJI(animatedNumber2, c0ev2), 0.0f, 1.0f);
                        }
                        interfaceC369350ETiLJJIII2.setAlpha(fCoerceIn);
                        AnimatedShape animatedShape3 = mask.LIZIZ;
                        if (animatedShape3 != null && (c0f8qLIZIZ4 = animatedShape3.LIZIZ(c0ev2)) != null) {
                            C0ETR.LIZ(this.LIZJ, c0f8qLIZIZ4);
                            this.LIZJ.LJFF(fArr);
                            interfaceC372460EcD.LJIILLIIL(this.LIZJ, LJJIII());
                            interfaceC372460EcD.restore();
                        }
                    } else {
                        C0EUS.LIZIZ(interfaceC372460EcD, this.LJIIL, (InterfaceC369350ETi) this.LJI.getValue());
                        AnimatedShape animatedShape4 = mask.LIZIZ;
                        if (animatedShape4 != null && (c0f8qLIZIZ3 = animatedShape4.LIZIZ(c0ev2)) != null) {
                            C0ETR.LIZ(this.LIZJ, c0f8qLIZIZ3);
                            this.LIZJ.LJFF(fArr);
                            InterfaceC369350ETi interfaceC369350ETiLJJII = LJJII();
                            AnimatedNumber animatedNumber3 = mask.LIZJ;
                            if (animatedNumber3 != null) {
                                fCoerceIn = RangesKt___RangesKt.coerceIn(C0EU7.LJI(animatedNumber3, c0ev2), 0.0f, 1.0f);
                            }
                            interfaceC369350ETiLJJII.setAlpha(fCoerceIn);
                            interfaceC372460EcD.LJIILLIIL(this.LIZJ, LJJII());
                            interfaceC372460EcD.restore();
                        }
                    }
                } else if (mask.LIZ) {
                    C0EUS.LIZIZ(interfaceC372460EcD, this.LJIIL, LJJII());
                    C0EUS.LIZ(interfaceC372460EcD, this.LJIIL, LJJII());
                    AnimatedShape animatedShape5 = mask.LIZIZ;
                    if (animatedShape5 != null && (c0f8qLIZIZ2 = animatedShape5.LIZIZ(c0ev2)) != null) {
                        C0ETR.LIZ(this.LIZJ, c0f8qLIZIZ2);
                        this.LIZJ.LJFF(fArr);
                        InterfaceC369350ETi interfaceC369350ETiLJJII2 = LJJII();
                        AnimatedNumber animatedNumber4 = mask.LIZJ;
                        if (animatedNumber4 != null) {
                            fCoerceIn = RangesKt___RangesKt.coerceIn(C0EU7.LJI(animatedNumber4, c0ev2), 0.0f, 1.0f);
                        }
                        interfaceC369350ETiLJJII2.setAlpha(fCoerceIn);
                        interfaceC372460EcD.LJIILLIIL(this.LIZJ, LJJIII());
                        interfaceC372460EcD.restore();
                    }
                } else {
                    AnimatedShape animatedShape6 = mask.LIZIZ;
                    if (animatedShape6 != null && (c0f8qLIZIZ = animatedShape6.LIZIZ(c0ev2)) != null) {
                        C0ETR.LIZ(this.LIZJ, c0f8qLIZIZ);
                        this.LIZJ.LJFF(fArr);
                        InterfaceC369350ETi interfaceC369350ETiLJJII3 = LJJII();
                        AnimatedNumber animatedNumber5 = mask.LIZJ;
                        if (animatedNumber5 != null) {
                            fCoerceIn = RangesKt___RangesKt.coerceIn(C0EU7.LJI(animatedNumber5, c0ev2), 0.0f, 1.0f);
                        }
                        interfaceC369350ETiLJJII3.setAlpha(fCoerceIn);
                        interfaceC372460EcD.LJIILLIIL(this.LIZJ, LJJII());
                    }
                }
            }
        }
        interfaceC372460EcD.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f A[Catch: all -> 0x013b, TryCatch #0 {all -> 0x013b, blocks: (B:3:0x0017, B:5:0x0021, B:7:0x002d, B:9:0x0037, B:12:0x0050, B:14:0x006a, B:16:0x0070, B:18:0x007b, B:19:0x008f, B:21:0x00a1, B:23:0x00a7, B:36:0x0120, B:25:0x00af, B:27:0x00d6, B:29:0x00df, B:31:0x00fd, B:32:0x0102, B:34:0x0106, B:35:0x011c), top: B:42:0x0017 }] */
    @Override // X.C0EUF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(X.InterfaceC388360F4l r20, float[] r21, float r22, X.C0EV2 r23) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0EUN.LJIJJLI(X.0F4l, float[], float, X.0EV2):void");
    }

    @Override // X.C0EUF
    public void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Transform transformLJIIZILJ;
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        this.LJIIL.LIZJ(0.0f, 0.0f, 0.0f, 0.0f);
        LJJ();
        C0EUV.LIZIZ(this.LIZIZ, parentMatrix);
        if (z) {
            List<C0EUM> list = this.LJIILIIL;
            if (list != null) {
                ArrayList arrayList = (ArrayList) list;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i = size - 1;
                        C0EUV.LIZJ(this.LIZIZ, ((C0EUM) arrayList.get(size)).LJIIZILJ().LJJIJ(state));
                        if (i < 0) {
                            break;
                        } else {
                            size = i;
                        }
                    }
                }
            } else {
                C0EUM c0eum = this.LJIILJJIL;
                if (c0eum != null && (transformLJIIZILJ = c0eum.LJIIZILJ()) != null) {
                    C0EUV.LIZJ(this.LIZIZ, transformLJIIZILJ.LJJIJ(state));
                }
            }
        }
        C0EUV.LIZJ(this.LIZIZ, LJIIZILJ().LJJIJ(state));
    }
}
