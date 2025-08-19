package X;

import androidx.compose.runtime.ComposerImpl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386671IOg {
    public final ComposerImpl LIZ;
    public C1IOX LIZIZ;
    public boolean LIZJ;
    public int LJFF;
    public int LJI;
    public int LJIIJJI;
    public final C1IPN LIZLLL = new C1IPN();
    public boolean LJ = true;
    public final C21688619nd<Object> LJII = new C21688619nd<>();
    public int LJIIIIZZ = -1;
    public int LJIIIZ = -1;
    public int LJIIJ = -1;

    public final void LJ() {
        if (!this.LJII.LIZ.isEmpty()) {
            this.LJII.LIZ();
        } else {
            this.LJI++;
        }
    }

    public final void LJIIIIZZ() {
        int i;
        C2386681IOh c2386681IOh = this.LIZ.LJJIJ;
        if (c2386681IOh.LIZJ > 0) {
            int i2 = c2386681IOh.LJIIIIZZ;
            C1IPN c1ipn = this.LIZLLL;
            int i3 = c1ipn.LIZIZ;
            if (i3 > 0) {
                i = c1ipn.LIZ[i3 - 1];
            } else {
                i = -2;
            }
            if (i != i2) {
                if (!this.LIZJ && this.LJ) {
                    LJII(false);
                    this.LIZIZ.LIZ.LJ(new AbstractC2386741IOn() { // from class: X.1IPP
                        @Override // X.AbstractC2386741IOn
                        public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                            c2386701IOj.LJIIIIZZ(0);
                        }
                    });
                    this.LIZJ = true;
                }
                if (i2 > 0) {
                    C1GOJ c1gojLIZ = c2386681IOh.LIZ(i2);
                    this.LIZLLL.LIZIZ(i2);
                    LJII(false);
                    C2386751IOo c2386751IOo = this.LIZIZ.LIZ;
                    C1IP5 c1ip5 = new AbstractC2386741IOn() { // from class: X.1IP5
                        @Override // X.AbstractC2386741IOn
                        public final String LIZJ(int i4) {
                            if (i4 == 0) {
                                return "anchor";
                            }
                            return super.LIZJ(i4);
                        }

                        @Override // X.AbstractC2386741IOn
                        public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                            int iLJIIJ = ((C1GOJ) c1ip2.LIZIZ(0)).LIZ;
                            if (iLJIIJ < 0) {
                                iLJIIJ += c2386701IOj.LJIIJ();
                            }
                            c2386701IOj.LJIIIIZZ(iLJIIJ);
                        }
                    };
                    c2386751IOo.LJFF(c1ip5);
                    C2386801IOt.LIZIZ(c2386751IOo, 0, c1gojLIZ);
                    if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c1ip5.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c1ip5.LIZIZ)) {
                        this.LIZJ = true;
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    int i4 = c1ip5.LIZ;
                    int i5 = 0;
                    for (int i6 = 0; i6 < i4; i6++) {
                        if (((1 << i6) & c2386751IOo.LJI) != 0) {
                            if (i5 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c1ip5.LIZIZ(i6));
                            i5++;
                        }
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder();
                    int i7 = c1ip5.LIZIZ;
                    int i8 = 0;
                    for (int i9 = 0; i9 < i7; i9++) {
                        if (((1 << i9) & c2386751IOo.LJII) != 0) {
                            if (i5 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(c1ip5.LIZJ(i9));
                            i8++;
                        }
                    }
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Error while pushing ");
                    sb3.append(c1ip5);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i5);
                    sb3.append(" int arguments (");
                    sb3.append(string);
                    sb3.append(") and ");
                    sb3.append(i8);
                    sb3.append(" object arguments (");
                    sb3.append(string2);
                    sb3.append(").");
                    String strRelease = StringBuilderCache.release(sb3);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            }
        }
    }

    public final void LJFF() {
        int i = this.LJI;
        int i2 = 0;
        int i3 = 1;
        if (i > 0) {
            C2386751IOo c2386751IOo = this.LIZIZ.LIZ;
            C1IPE c1ipe = new AbstractC2386741IOn() { // from class: X.1IPE
                @Override // X.AbstractC2386741IOn
                public final String LIZIZ(int i4) {
                    if (i4 == 0) {
                        return "count";
                    }
                    return super.LIZIZ(i4);
                }

                @Override // X.AbstractC2386741IOn
                public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                    int iLIZ = c1ip2.LIZ(0);
                    for (int i4 = 0; i4 < iLIZ; i4++) {
                        c1ip8.LIZJ();
                    }
                }
            };
            c2386751IOo.LJFF(c1ipe);
            C2386801IOt.LIZ(c2386751IOo, 0, i);
            if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c1ipe.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c1ipe.LIZIZ)) {
                this.LJI = 0;
            } else {
                StringBuilder sb = new StringBuilder();
                int i4 = c1ipe.LIZ;
                int i5 = 0;
                while (i5 < i4) {
                    if (((i3 << i5) & c2386751IOo.LJI) != 0) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c1ipe.LIZIZ(i5));
                        i2++;
                    }
                    i5++;
                    i3 = 1;
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder();
                int i6 = c1ipe.LIZIZ;
                int i7 = 0;
                for (int i8 = 0; i8 < i6; i8++) {
                    if (((1 << i8) & c2386751IOo.LJII) != 0) {
                        if (i2 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(c1ipe.LIZJ(i8));
                        i7++;
                    }
                }
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Error while pushing ");
                sb3.append(c1ipe);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i2);
                sb3.append(" int arguments (");
                sb3.append(string);
                sb3.append(") and ");
                sb3.append(i7);
                sb3.append(" object arguments (");
                sb3.append(string2);
                sb3.append(").");
                String strRelease = StringBuilderCache.release(sb3);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        }
        if (!this.LJII.LIZ.isEmpty()) {
            C1IOX c1iox = this.LIZIZ;
            C21688619nd<Object> c21688619nd = this.LJII;
            int size = c21688619nd.LIZ.size();
            Object[] objArr = new Object[size];
            for (int i9 = 0; i9 < size; i9++) {
                objArr[i9] = c21688619nd.LIZ.get(i9);
            }
            c1iox.getClass();
            if (size != 0) {
                C2386751IOo c2386751IOo2 = c1iox.LIZ;
                C1IP4 c1ip4 = new AbstractC2386741IOn() { // from class: X.1IP4
                    @Override // X.AbstractC2386741IOn
                    public final String LIZJ(int i10) {
                        if (i10 == 0) {
                            return "nodes";
                        }
                        return super.LIZJ(i10);
                    }

                    @Override // X.AbstractC2386741IOn
                    public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                        Intrinsics.checkNotNull(c1ip8, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                        for (Object obj : (Object[]) c1ip2.LIZIZ(0)) {
                            c1ip8.LJ(obj);
                        }
                    }
                };
                c2386751IOo2.LJFF(c1ip4);
                C2386801IOt.LIZIZ(c2386751IOo2, 0, objArr);
                if (c2386751IOo2.LJI != C2386751IOo.LIZIZ(c1ip4.LIZ) || c2386751IOo2.LJII != C2386751IOo.LIZIZ(c1ip4.LIZIZ)) {
                    StringBuilder sb4 = new StringBuilder();
                    int i10 = c1ip4.LIZ;
                    int i11 = 0;
                    for (int i12 = 0; i12 < i10; i12++) {
                        if (((1 << i12) & c2386751IOo2.LJI) != 0) {
                            if (i11 > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(c1ip4.LIZIZ(i12));
                            i11++;
                        }
                    }
                    String string3 = sb4.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb5 = new StringBuilder();
                    int i13 = c1ip4.LIZIZ;
                    int i14 = 0;
                    for (int i15 = 0; i15 < i13; i15++) {
                        if (((1 << i15) & c2386751IOo2.LJII) != 0) {
                            if (i11 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(c1ip4.LIZJ(i15));
                            i14++;
                        }
                    }
                    String string4 = sb5.toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Error while pushing ");
                    sb6.append(c1ip4);
                    sb6.append(". Not all arguments were provided. Missing ");
                    sb6.append(i11);
                    sb6.append(" int arguments (");
                    sb6.append(string3);
                    sb6.append(") and ");
                    sb6.append(i14);
                    sb6.append(" object arguments (");
                    sb6.append(string4);
                    sb6.append(").");
                    String strRelease2 = StringBuilderCache.release(sb6);
                    strRelease2.toString();
                    throw new IllegalStateException(strRelease2);
                }
            }
            this.LJII.LIZ.clear();
        }
    }

    public final void LJI() {
        int i = this.LJIIJJI;
        if (i > 0) {
            int i2 = this.LJIIIIZZ;
            int i3 = 0;
            int i4 = 1;
            if (i2 >= 0) {
                LJFF();
                C2386751IOo c2386751IOo = this.LIZIZ.LIZ;
                C1IPF c1ipf = new AbstractC2386741IOn() { // from class: X.1IPF
                    @Override // X.AbstractC2386741IOn
                    public final String LIZIZ(int i5) {
                        if (i5 == 0) {
                            return "removeIndex";
                        }
                        if (i5 == 1) {
                            return "count";
                        }
                        return super.LIZIZ(i5);
                    }

                    @Override // X.AbstractC2386741IOn
                    public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                        c1ip8.LIZ(c1ip2.LIZ(0), c1ip2.LIZ(1));
                    }
                };
                c2386751IOo.LJFF(c1ipf);
                C2386801IOt.LIZ(c2386751IOo, 0, i2);
                C2386801IOt.LIZ(c2386751IOo, 1, i);
                if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c1ipf.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c1ipf.LIZIZ)) {
                    this.LJIIIIZZ = -1;
                } else {
                    StringBuilder sb = new StringBuilder();
                    int i5 = c1ipf.LIZ;
                    int i6 = 0;
                    while (i6 < i5) {
                        if (((i4 << i6) & c2386751IOo.LJI) != 0) {
                            if (i3 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c1ipf.LIZIZ(i6));
                            i3++;
                        }
                        i6++;
                        i4 = 1;
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder();
                    int i7 = c1ipf.LIZIZ;
                    int i8 = 0;
                    for (int i9 = 0; i9 < i7; i9++) {
                        if (((1 << i9) & c2386751IOo.LJII) != 0) {
                            if (i3 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(c1ipf.LIZJ(i9));
                            i8++;
                        }
                    }
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Error while pushing ");
                    sb3.append(c1ipf);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i3);
                    sb3.append(" int arguments (");
                    sb3.append(string);
                    sb3.append(") and ");
                    sb3.append(i8);
                    sb3.append(" object arguments (");
                    sb3.append(string2);
                    sb3.append(").");
                    String strRelease = StringBuilderCache.release(sb3);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            } else {
                int i10 = this.LJIIJ;
                int i11 = this.LJIIIZ;
                LJFF();
                C2386751IOo c2386751IOo2 = this.LIZIZ.LIZ;
                C1IP9 c1ip9 = new AbstractC2386741IOn() { // from class: X.1IP9
                    @Override // X.AbstractC2386741IOn
                    public final String LIZIZ(int i12) {
                        if (i12 == 0) {
                            return "from";
                        }
                        if (i12 == 1) {
                            return "to";
                        }
                        if (i12 == 2) {
                            return "count";
                        }
                        return super.LIZIZ(i12);
                    }

                    @Override // X.AbstractC2386741IOn
                    public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                        c1ip8.LJII(c1ip2.LIZ(0), c1ip2.LIZ(1), c1ip2.LIZ(2));
                    }
                };
                c2386751IOo2.LJFF(c1ip9);
                C2386801IOt.LIZ(c2386751IOo2, 1, i10);
                C2386801IOt.LIZ(c2386751IOo2, 0, i11);
                C2386801IOt.LIZ(c2386751IOo2, 2, i);
                if (c2386751IOo2.LJI == C2386751IOo.LIZIZ(c1ip9.LIZ) && c2386751IOo2.LJII == C2386751IOo.LIZIZ(c1ip9.LIZIZ)) {
                    this.LJIIIZ = -1;
                    this.LJIIJ = -1;
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    int i12 = c1ip9.LIZ;
                    int i13 = 0;
                    for (int i14 = 0; i14 < i12; i14++) {
                        if (((1 << i14) & c2386751IOo2.LJI) != 0) {
                            if (i13 > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(c1ip9.LIZIZ(i14));
                            i13++;
                        }
                    }
                    String string3 = sb4.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb5 = new StringBuilder();
                    int i15 = c1ip9.LIZIZ;
                    int i16 = 0;
                    for (int i17 = 0; i17 < i15; i17++) {
                        if (((1 << i17) & c2386751IOo2.LJII) != 0) {
                            if (i13 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(c1ip9.LIZJ(i17));
                            i16++;
                        }
                    }
                    String string4 = sb5.toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Error while pushing ");
                    sb6.append(c1ip9);
                    sb6.append(". Not all arguments were provided. Missing ");
                    sb6.append(i13);
                    sb6.append(" int arguments (");
                    sb6.append(string3);
                    sb6.append(") and ");
                    sb6.append(i16);
                    sb6.append(" object arguments (");
                    sb6.append(string4);
                    sb6.append(").");
                    String strRelease2 = StringBuilderCache.release(sb6);
                    strRelease2.toString();
                    throw new IllegalStateException(strRelease2);
                }
            }
            this.LJIIJJI = 0;
        }
    }

    public final void LJII(boolean z) {
        int i;
        if (z) {
            i = this.LIZ.LJJIJ.LJIIIIZZ;
        } else {
            i = this.LIZ.LJJIJ.LJI;
        }
        int i2 = i - this.LJFF;
        if (i2 >= 0) {
            if (i2 > 0) {
                C2386751IOo c2386751IOo = this.LIZIZ.LIZ;
                C1IPJ c1ipj = new AbstractC2386741IOn() { // from class: X.1IPJ
                    @Override // X.AbstractC2386741IOn
                    public final String LIZIZ(int i3) {
                        if (i3 == 0) {
                            return "distance";
                        }
                        return super.LIZIZ(i3);
                    }

                    @Override // X.AbstractC2386741IOn
                    public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                        c2386701IOj.LIZ(c1ip2.LIZ(0));
                    }
                };
                c2386751IOo.LJFF(c1ipj);
                C2386801IOt.LIZ(c2386751IOo, 0, i2);
                if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c1ipj.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c1ipj.LIZIZ)) {
                    this.LJFF = i;
                    return;
                }
                StringBuilder sb = new StringBuilder();
                int i3 = c1ipj.LIZ;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    if (((1 << i5) & c2386751IOo.LJI) != 0) {
                        if (i4 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c1ipj.LIZIZ(i5));
                        i4++;
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder();
                int i6 = c1ipj.LIZIZ;
                int i7 = 0;
                for (int i8 = 0; i8 < i6; i8++) {
                    if (((1 << i8) & c2386751IOo.LJII) != 0) {
                        if (i4 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(c1ipj.LIZJ(i8));
                        i7++;
                    }
                }
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Error while pushing ");
                sb3.append(c1ipj);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i4);
                sb3.append(" int arguments (");
                sb3.append(string);
                sb3.append(") and ");
                sb3.append(i7);
                sb3.append(" object arguments (");
                sb3.append(string2);
                sb3.append(").");
                String strRelease = StringBuilderCache.release(sb3);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
            return;
        }
        "Tried to seek backward".toString();
        C2386691IOi.LIZIZ("Tried to seek backward");
        throw null;
    }

    public C2386671IOg(ComposerImpl composerImpl, C1IOX c1iox) {
        this.LIZ = composerImpl;
        this.LIZIZ = c1iox;
    }

    public final void LJIIIZ(int i, int i2) {
        if (i2 > 0) {
            if (i >= 0) {
                if (this.LJIIIIZZ == i) {
                    this.LJIIJJI += i2;
                    return;
                }
                LJI();
                this.LJIIIIZZ = i;
                this.LJIIJJI = i2;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid remove index ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            C2386691IOi.LIZIZ(strRelease);
            throw null;
        }
    }

    public final void LIZ(List<? extends Object> list, C393990FQc c393990FQc) {
        C1IOX c1iox = this.LIZIZ;
        c1iox.getClass();
        if (!list.isEmpty()) {
            C2386751IOo c2386751IOo = c1iox.LIZ;
            C1IP0 c1ip0 = new AbstractC2386741IOn() { // from class: X.1IP0
                @Override // X.AbstractC2386741IOn
                public final String LIZJ(int i) {
                    if (i == 0) {
                        return "effectiveNodeIndex";
                    }
                    if (i == 1) {
                        return "nodes";
                    }
                    return super.LIZJ(i);
                }

                @Override // X.AbstractC2386741IOn
                public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                    int i = ((C393990FQc) c1ip2.LIZIZ(0)).LIZ;
                    List list2 = (List) c1ip2.LIZIZ(1);
                    int size = list2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Object obj = list2.get(i2);
                        Intrinsics.checkNotNull(c1ip8, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                        int i3 = i + i2;
                        c1ip8.LJI(i3, obj);
                        c1ip8.LIZIZ(i3, obj);
                    }
                }
            };
            c2386751IOo.LJFF(c1ip0);
            C2386801IOt.LIZIZ(c2386751IOo, 1, list);
            C2386801IOt.LIZIZ(c2386751IOo, 0, c393990FQc);
            if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c1ip0.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c1ip0.LIZIZ)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i = c1ip0.LIZ;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (((1 << i3) & c2386751IOo.LJI) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c1ip0.LIZIZ(i3));
                    i2++;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder();
            int i4 = c1ip0.LIZIZ;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                if (((1 << i6) & c2386751IOo.LJII) != 0) {
                    if (i2 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c1ip0.LIZJ(i6));
                    i5++;
                }
            }
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Error while pushing ");
            sb3.append(c1ip0);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i2);
            sb3.append(" int arguments (");
            sb3.append(string);
            sb3.append(") and ");
            sb3.append(i5);
            sb3.append(" object arguments (");
            sb3.append(string2);
            sb3.append(").");
            String strRelease = StringBuilderCache.release(sb3);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
    }

    public final void LIZJ(C393990FQc c393990FQc, C1GOJ c1goj) {
        LJFF();
        C2386751IOo c2386751IOo = this.LIZIZ.LIZ;
        C2386771IOq c2386771IOq = new AbstractC2386741IOn() { // from class: X.1IOq
            @Override // X.AbstractC2386741IOn
            public final String LIZJ(int i) {
                if (i == 0) {
                    return "effectiveNodeIndexOut";
                }
                if (i == 1) {
                    return "anchor";
                }
                return super.LIZJ(i);
            }

            @Override // X.AbstractC2386741IOn
            public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                boolean z;
                int i;
                int iLJFF;
                boolean z2 = false;
                C393990FQc c393990FQc2 = (C393990FQc) c1ip2.LIZIZ(0);
                C1GOJ c1goj2 = (C1GOJ) c1ip2.LIZIZ(1);
                Intrinsics.checkNotNull(c1ip8, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int iLJIIJ = c1goj2.LIZ;
                if (iLJIIJ < 0) {
                    iLJIIJ += c2386701IOj.LJIIJ();
                }
                if (c2386701IOj.LJIIZILJ < iLJIIJ) {
                    z = true;
                } else {
                    z = false;
                }
                C2386691IOi.LJII(z);
                C1IPI.LIZ(c2386701IOj, c1ip8, iLJIIJ);
                int i2 = c2386701IOj.LJIIZILJ;
                int iLJJI = c2386701IOj.LJIJI;
                while (iLJJI >= 0 && !c2386701IOj.LJIIZILJ(iLJJI)) {
                    iLJJI = c2386701IOj.LJJI(iLJJI);
                }
                int iLJIILIIL = iLJJI + 1;
                int iLJJIIZI = 0;
                while (iLJIILIIL < i2) {
                    if (c2386701IOj.LJIILJJIL(i2, iLJIILIIL)) {
                        if (c2386701IOj.LJIIZILJ(iLJIILIIL)) {
                            iLJJIIZI = 0;
                        }
                        iLJIILIIL++;
                    } else {
                        if (c2386701IOj.LJIIZILJ(iLJIILIIL)) {
                            iLJFF = 1;
                        } else {
                            iLJFF = C2386821IOv.LJFF(c2386701IOj.LJIIL(iLJIILIIL), c2386701IOj.LIZIZ);
                        }
                        iLJJIIZI += iLJFF;
                        iLJIILIIL += c2386701IOj.LJIILIIL(iLJIILIIL);
                    }
                }
                while (true) {
                    i = c2386701IOj.LJIIZILJ;
                    if (i >= iLJIIJ) {
                        break;
                    }
                    if (c2386701IOj.LJIILJJIL(iLJIIJ, i)) {
                        int i3 = c2386701IOj.LJIIZILJ;
                        if (i3 < c2386701IOj.LJIJ) {
                            if (C2386821IOv.LIZLLL(c2386701IOj.LJIIL(i3), c2386701IOj.LIZIZ)) {
                                c1ip8.LJ(c2386701IOj.LJJ(c2386701IOj.LJIIZILJ));
                                iLJJIIZI = 0;
                            }
                        }
                        c2386701IOj.LJJIJIL();
                    } else {
                        iLJJIIZI += c2386701IOj.LJJIIZI();
                    }
                }
                if (i == iLJIIJ) {
                    z2 = true;
                }
                C2386691IOi.LJII(z2);
                c393990FQc2.LIZ = iLJJIIZI;
            }
        };
        c2386751IOo.LJFF(c2386771IOq);
        C2386801IOt.LIZIZ(c2386751IOo, 0, c393990FQc);
        C2386801IOt.LIZIZ(c2386751IOo, 1, c1goj);
        if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c2386771IOq.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c2386771IOq.LIZIZ)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i = c2386771IOq.LIZ;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (((1 << i3) & c2386751IOo.LJI) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(c2386771IOq.LIZIZ(i3));
                i2++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int i4 = c2386771IOq.LIZIZ;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            if (((1 << i6) & c2386751IOo.LJII) != 0) {
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append(c2386771IOq.LIZJ(i6));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Error while pushing ");
        sb3.append(c2386771IOq);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i2);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i5);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        String strRelease = StringBuilderCache.release(sb3);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final void LIZLLL(C1IOX c1iox, C393990FQc c393990FQc) {
        C1IOX c1iox2 = this.LIZIZ;
        c1iox2.getClass();
        if (c1iox.LIZ.LIZIZ != 0) {
            C2386751IOo c2386751IOo = c1iox2.LIZ;
            C1IP3 c1ip3 = new AbstractC2386741IOn() { // from class: X.1IP3
                @Override // X.AbstractC2386741IOn
                public final String LIZJ(int i) {
                    if (i == 0) {
                        return "changes";
                    }
                    if (i == 1) {
                        return "effectiveNodeIndex";
                    }
                    return super.LIZJ(i);
                }

                @Override // X.AbstractC2386741IOn
                public final void LIZ(C1IP2 c1ip2, final C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                    final int i;
                    C393990FQc c393990FQc2 = (C393990FQc) c1ip2.LIZIZ(1);
                    if (c393990FQc2 != null) {
                        i = c393990FQc2.LIZ;
                    } else {
                        i = 0;
                    }
                    C1IOX c1iox3 = (C1IOX) c1ip2.LIZIZ(0);
                    if (i > 0) {
                        c1ip8 = new C1IP8<N>(c1ip8, i) { // from class: X.1IP7
                            public final C1IP8<N> LIZ;
                            public final int LIZIZ;
                            public int LIZJ;

                            @Override // X.C1IP8
                            public final /* synthetic */ void LIZLLL() {
                            }

                            @Override // X.C1IP8
                            public final /* synthetic */ void LJFF() {
                            }

                            @Override // X.C1IP8
                            public final N getCurrent() {
                                return this.LIZ.getCurrent();
                            }

                            @Override // X.C1IP8
                            public final void clear() {
                                "Clear is not valid on OffsetApplier".toString();
                                C2386691IOi.LIZIZ("Clear is not valid on OffsetApplier");
                                throw null;
                            }

                            @Override // X.C1IP8
                            public final void LIZJ() {
                                int i2 = this.LIZJ;
                                if (i2 > 0) {
                                    this.LIZJ = i2 - 1;
                                    this.LIZ.LIZJ();
                                } else {
                                    "OffsetApplier up called with no corresponding down".toString();
                                    C2386691IOi.LIZIZ("OffsetApplier up called with no corresponding down");
                                    throw null;
                                }
                            }

                            @Override // X.C1IP8
                            public final void LJ(N n) {
                                this.LIZJ++;
                                this.LIZ.LJ(n);
                            }

                            {
                                this.LIZ = c1ip8;
                                this.LIZIZ = i;
                            }

                            @Override // X.C1IP8
                            public final void LIZ(int i2, int i3) {
                                int i4;
                                C1IP8<N> c1ip82 = this.LIZ;
                                if (this.LIZJ == 0) {
                                    i4 = this.LIZIZ;
                                } else {
                                    i4 = 0;
                                }
                                c1ip82.LIZ(i2 + i4, i3);
                            }

                            @Override // X.C1IP8
                            public final void LIZIZ(int i2, N n) {
                                int i3;
                                C1IP8<N> c1ip82 = this.LIZ;
                                if (this.LIZJ == 0) {
                                    i3 = this.LIZIZ;
                                } else {
                                    i3 = 0;
                                }
                                c1ip82.LIZIZ(i2 + i3, n);
                            }

                            @Override // X.C1IP8
                            public final void LJI(int i2, N n) {
                                int i3;
                                C1IP8<N> c1ip82 = this.LIZ;
                                if (this.LIZJ == 0) {
                                    i3 = this.LIZIZ;
                                } else {
                                    i3 = 0;
                                }
                                c1ip82.LJI(i2 + i3, n);
                            }

                            @Override // X.C1IP8
                            public final void LJII(int i2, int i3, int i4) {
                                int i5;
                                if (this.LIZJ == 0) {
                                    i5 = this.LIZIZ;
                                } else {
                                    i5 = 0;
                                }
                                this.LIZ.LJII(i2 + i5, i3 + i5, i4);
                            }
                        };
                    }
                    c1iox3.LIZ(c1ip8, c2386701IOj, c2386301IMv);
                }
            };
            c2386751IOo.LJFF(c1ip3);
            C2386801IOt.LIZIZ(c2386751IOo, 0, c1iox);
            C2386801IOt.LIZIZ(c2386751IOo, 1, c393990FQc);
            if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c1ip3.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c1ip3.LIZIZ)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i = c1ip3.LIZ;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (((1 << i3) & c2386751IOo.LJI) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c1ip3.LIZIZ(i3));
                    i2++;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder();
            int i4 = c1ip3.LIZIZ;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                if (((1 << i6) & c2386751IOo.LJII) != 0) {
                    if (i2 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c1ip3.LIZJ(i6));
                    i5++;
                }
            }
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Error while pushing ");
            sb3.append(c1ip3);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i2);
            sb3.append(" int arguments (");
            sb3.append(string);
            sb3.append(") and ");
            sb3.append(i5);
            sb3.append(" object arguments (");
            sb3.append(string2);
            sb3.append(").");
            String strRelease = StringBuilderCache.release(sb3);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
    }

    public final void LIZIZ(C2386631IOc c2386631IOc, AbstractC2386651IOe abstractC2386651IOe, C2386831IOw c2386831IOw, C2386831IOw c2386831IOw2) {
        C2386751IOo c2386751IOo = this.LIZIZ.LIZ;
        C2386761IOp c2386761IOp = new AbstractC2386741IOn() { // from class: X.1IOp
            @Override // X.AbstractC2386741IOn
            public final String LIZJ(int i) {
                if (i == 0) {
                    return "resolvedState";
                }
                if (i == 1) {
                    return "resolvedCompositionContext";
                }
                if (i == 2) {
                    return "from";
                }
                if (i == 3) {
                    return "to";
                }
                return super.LIZJ(i);
            }

            @Override // X.AbstractC2386741IOn
            public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                C2386831IOw c2386831IOw3 = (C2386831IOw) c1ip2.LIZIZ(2);
                C2386831IOw c2386831IOw4 = (C2386831IOw) c1ip2.LIZIZ(3);
                AbstractC2386651IOe abstractC2386651IOe2 = (AbstractC2386651IOe) c1ip2.LIZIZ(1);
                boolean z = false;
                C2386631IOc c2386631IOcLJIIJJI = (C2386631IOc) c1ip2.LIZIZ(0);
                if (c2386631IOcLJIIJJI == null && (c2386631IOcLJIIJJI = abstractC2386651IOe2.LJIIJJI(c2386831IOw3)) == null) {
                    C2386691IOi.LIZIZ("Could not resolve state for movable content");
                    throw null;
                }
                C1IOS c1ios = c2386631IOcLJIIJJI.LIZ;
                if (c2386701IOj.LJIIL <= 0 && c2386701IOj.LJIILIIL(c2386701IOj.LJIIZILJ + 1) == 1) {
                    z = true;
                }
                C2386691IOi.LJII(z);
                int i = c2386701IOj.LJIIZILJ;
                int i2 = c2386701IOj.LJII;
                int i3 = c2386701IOj.LJIIIIZZ;
                c2386701IOj.LIZ(1);
                c2386701IOj.LJJIJIL();
                c2386701IOj.LIZJ();
                C2386701IOj c2386701IOjLJ = c1ios.LJ();
                try {
                    List listLIZ = C2386711IOk.LIZ(c2386701IOjLJ, 2, c2386701IOj, false, true, true);
                    c2386701IOjLJ.LIZLLL();
                    c2386701IOj.LJII();
                    c2386701IOj.LJI();
                    c2386701IOj.LJIIZILJ = i;
                    c2386701IOj.LJII = i2;
                    c2386701IOj.LJIIIIZZ = i3;
                    C0FQQ c0fqq = c2386831IOw4.LIZJ;
                    Intrinsics.checkNotNull(c0fqq, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
                    C2386811IOu.LIZ(c2386701IOj, listLIZ, (C1IOY) c0fqq);
                } catch (Throwable th) {
                    c2386701IOjLJ.LIZLLL();
                    throw th;
                }
            }
        };
        c2386751IOo.LJFF(c2386761IOp);
        C2386801IOt.LIZIZ(c2386751IOo, 0, c2386631IOc);
        C2386801IOt.LIZIZ(c2386751IOo, 1, abstractC2386651IOe);
        C2386801IOt.LIZIZ(c2386751IOo, 3, c2386831IOw2);
        C2386801IOt.LIZIZ(c2386751IOo, 2, c2386831IOw);
        if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c2386761IOp.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c2386761IOp.LIZIZ)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i = c2386761IOp.LIZ;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (((1 << i3) & c2386751IOo.LJI) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(c2386761IOp.LIZIZ(i3));
                i2++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int i4 = c2386761IOp.LIZIZ;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            if (((1 << i6) & c2386751IOo.LJII) != 0) {
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append(c2386761IOp.LIZJ(i6));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Error while pushing ");
        sb3.append(c2386761IOp);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i2);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i5);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        String strRelease = StringBuilderCache.release(sb3);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
