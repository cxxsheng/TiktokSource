package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386701IOj {
    public static final /* synthetic */ int LJIL = 0;
    public final C1IOS LIZ;
    public int[] LIZIZ;
    public Object[] LIZJ;
    public ArrayList<C1GOJ> LIZLLL;
    public HashMap<C1GOJ, C1GVF> LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public final C1IPN LJIILJJIL;
    public final C1IPN LJIILL;
    public final C1IPN LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public boolean LJIJJ;
    public C2237511Cb4 LJIJJLI;

    static {
        new C2386711IOk();
    }

    public final int LJIIJ() {
        return (this.LIZIZ.length / 5) - this.LJI;
    }

    public final void LIZJ() {
        int i = this.LJIIL;
        this.LJIIL = i + 1;
        if (i == 0) {
            this.LJIILL.LIZIZ(((this.LIZIZ.length / 5) - this.LJI) - this.LJIJ);
        }
    }

    public final void LJJIJ() {
        int i = this.LJIJ;
        this.LJIIZILJ = i;
        this.LJII = LJ(LJIIL(i), this.LIZIZ);
    }

    public final void LJJIJIL() {
        if (this.LJIIL == 0) {
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            LJJIJL(c0f5y, 0, c0f5y, false);
        } else {
            "Key must be supplied when inserting".toString();
            C2386691IOi.LIZIZ("Key must be supplied when inserting");
            throw null;
        }
    }

    public final void LJII() {
        int i = this.LJIIL;
        if (i > 0) {
            int i2 = i - 1;
            this.LJIIL = i2;
            if (i2 == 0) {
                if (this.LJIILLIIL.LIZIZ == this.LJIILJJIL.LIZIZ) {
                    this.LJIJ = ((this.LIZIZ.length / 5) - this.LJI) - this.LJIILL.LIZ();
                    return;
                } else {
                    "startGroup/endGroup mismatch while inserting".toString();
                    C2386691IOi.LIZIZ("startGroup/endGroup mismatch while inserting");
                    throw null;
                }
            }
            return;
        }
        "Unbalanced begin/end insert".toString();
        throw new IllegalStateException("Unbalanced begin/end insert");
    }

    public final int LJJIIZI() {
        int iLJIIL = LJIIL(this.LJIIZILJ);
        int iLIZJ = this.LJIIZILJ + C2386821IOv.LIZJ(iLJIIL, this.LIZIZ);
        this.LJIIZILJ = iLIZJ;
        this.LJII = LJ(LJIIL(iLIZJ), this.LIZIZ);
        if (C2386821IOv.LIZLLL(iLJIIL, this.LIZIZ)) {
            return 1;
        }
        return C2386821IOv.LJFF(iLJIIL, this.LIZIZ);
    }

    public final void LIZLLL() {
        this.LJIJJ = true;
        if (this.LJIILJJIL.LIZIZ == 0) {
            LJIJJ(LJIIJ());
            LJIJJLI(this.LIZJ.length - this.LJIIJ, this.LJFF);
            int i = this.LJIIIZ;
            ArraysKt___ArraysJvmKt.fill(this.LIZJ, (Object) null, i, this.LJIIJ + i);
            LJJII();
        }
        C1IOS c1ios = this.LIZ;
        int[] iArr = this.LIZIZ;
        int i2 = this.LJFF;
        Object[] objArr = this.LIZJ;
        int i3 = this.LJIIIZ;
        ArrayList<C1GOJ> arrayList = this.LIZLLL;
        HashMap<C1GOJ, C1GVF> map = this.LJ;
        c1ios.getClass();
        if (this.LIZ == c1ios && c1ios.f) {
            c1ios.f = false;
            c1ios.a = iArr;
            c1ios.b = i2;
            c1ios.c = objArr;
            c1ios.d = i3;
            c1ios.h = arrayList;
            c1ios.i = map;
            return;
        }
        "Unexpected writer close()".toString();
        throw new IllegalArgumentException("Unexpected writer close()");
    }

    public final void LJJII() {
        boolean z;
        C2237511Cb4 c2237511Cb4 = this.LJIJJLI;
        if (c2237511Cb4 != null) {
            while (!c2237511Cb4.LIZ.isEmpty()) {
                int iLIZIZ = c2237511Cb4.LIZIZ();
                int iLJIIL = LJIIL(iLIZIZ);
                int iLJIILIIL = iLIZIZ + 1;
                int iLJIILIIL2 = LJIILIIL(iLIZIZ) + iLIZIZ;
                while (true) {
                    if (iLJIILIIL < iLJIILIIL2) {
                        if ((this.LIZIZ[(LJIIL(iLJIILIIL) * 5) + 1] & 201326592) != 0) {
                            z = true;
                            break;
                        }
                        iLJIILIIL += LJIILIIL(iLJIILIIL);
                    } else {
                        z = false;
                        break;
                    }
                }
                if (C2386821IOv.LIZ(iLJIIL, this.LIZIZ) != z) {
                    int[] iArr = this.LIZIZ;
                    int i = (iLJIIL * 5) + 1;
                    if (z) {
                        iArr[i] = iArr[i] | 67108864;
                    } else {
                        iArr[i] = iArr[i] & (-67108865);
                    }
                    int iLJJI = LJJI(iLIZIZ);
                    if (iLJJI >= 0) {
                        c2237511Cb4.LIZ(iLJJI);
                    }
                }
            }
        }
    }

    public final boolean LJJIII() {
        C1GOJ c1gojLJJIJLIJ;
        if (this.LJIIL == 0) {
            int i = this.LJIIZILJ;
            int i2 = this.LJII;
            int iLJJIIZI = LJJIIZI();
            C1GVF c1gvfLJJIJIIJIL = LJJIJIIJIL(this.LJIJI);
            if (c1gvfLJJIJIIJIL != null && (c1gojLJJIJLIJ = LJJIJLIJ(i)) != null) {
                c1gvfLJJIJIIJIL.LIZJ(c1gojLJJIJLIJ);
            }
            C2237511Cb4 c2237511Cb4 = this.LJIJJLI;
            if (c2237511Cb4 != null) {
                while ((!c2237511Cb4.LIZ.isEmpty()) && ((Number) CollectionsKt___CollectionsKt.first((List) c2237511Cb4.LIZ)).intValue() >= i) {
                    c2237511Cb4.LIZIZ();
                }
            }
            boolean zLJJIIJ = LJJIIJ(i, this.LJIIZILJ - i);
            LJJIIJZLJL(i2, this.LJII - i2, i - 1);
            this.LJIIZILJ = i;
            this.LJII = i2;
            this.LJIILIIL -= iLJJIIZI;
            return zLJJIIJ;
        }
        "Cannot remove group while inserting".toString();
        C2386691IOi.LIZIZ("Cannot remove group while inserting");
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlotWriter(current = ");
        sb.append(this.LJIIZILJ);
        sb.append(" end=");
        sb.append(this.LJIJ);
        sb.append(" size = ");
        sb.append(LJIIJ());
        sb.append(" gap=");
        sb.append(this.LJFF);
        sb.append('-');
        sb.append(this.LJFF + this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJI() {
        boolean z;
        int i;
        int i2 = 1;
        int i3 = 0;
        if (this.LJIIL > 0) {
            z = true;
        } else {
            z = false;
        }
        int i4 = this.LJIIZILJ;
        int i5 = this.LJIJ;
        int i6 = this.LJIJI;
        int iLJIIL = LJIIL(i6);
        int i7 = this.LJIILIIL;
        int i8 = i4 - i6;
        boolean zLIZLLL = C2386821IOv.LIZLLL(iLJIIL, this.LIZIZ);
        if (z) {
            C2386821IOv.LJIIIIZZ(iLJIIL, i8, this.LIZIZ);
            C2386821IOv.LJIIIZ(iLJIIL, i7, this.LIZIZ);
            int iLIZ = this.LJIILLIIL.LIZ();
            if (!zLIZLLL) {
                i2 = i7;
            }
            this.LJIILIIL = iLIZ + i2;
            this.LJIJI = LJJIFFI(i6, this.LIZIZ);
            return;
        }
        if (i4 == i5) {
            int iLIZJ = C2386821IOv.LIZJ(iLJIIL, this.LIZIZ);
            int iLJFF = C2386821IOv.LJFF(iLJIIL, this.LIZIZ);
            C2386821IOv.LJIIIIZZ(iLJIIL, i8, this.LIZIZ);
            C2386821IOv.LJIIIZ(iLJIIL, i7, this.LIZIZ);
            int iLIZ2 = this.LJIILJJIL.LIZ();
            this.LJIJ = ((this.LIZIZ.length / 5) - this.LJI) - this.LJIILL.LIZ();
            this.LJIJI = iLIZ2;
            int iLJJIFFI = LJJIFFI(i6, this.LIZIZ);
            int iLIZ3 = this.LJIILLIIL.LIZ();
            this.LJIILIIL = iLIZ3;
            if (iLJJIFFI == iLIZ2) {
                if (!zLIZLLL) {
                    i3 = i7 - iLJFF;
                }
                this.LJIILIIL = iLIZ3 + i3;
                return;
            }
            int i9 = i8 - iLIZJ;
            if (zLIZLLL) {
                i = 0;
            } else {
                i = i7 - iLJFF;
            }
            if (i9 != 0 || i != 0) {
                while (iLJJIFFI != 0 && iLJJIFFI != iLIZ2 && (i != 0 || i9 != 0)) {
                    int iLJIIL2 = LJIIL(iLJJIFFI);
                    if (i9 != 0) {
                        C2386821IOv.LJIIIIZZ(iLJIIL2, C2386821IOv.LIZJ(iLJIIL2, this.LIZIZ) + i9, this.LIZIZ);
                    }
                    if (i != 0) {
                        int[] iArr = this.LIZIZ;
                        C2386821IOv.LJIIIZ(iLJIIL2, C2386821IOv.LJFF(iLJIIL2, iArr) + i, iArr);
                    }
                    if (C2386821IOv.LIZLLL(iLJIIL2, this.LIZIZ)) {
                        i = 0;
                    }
                    iLJJIFFI = LJJIFFI(iLJJIFFI, this.LIZIZ);
                }
            }
            this.LJIILIIL += i;
            return;
        }
        "Expected to be at the end of a group".toString();
        C2386691IOi.LIZIZ("Expected to be at the end of a group");
        throw null;
    }

    public final int LJFF(int i) {
        if (i >= this.LJIIIZ) {
            return i + this.LJIIJ;
        }
        return i;
    }

    public final int LJIIL(int i) {
        if (i >= this.LJFF) {
            return i + this.LJI;
        }
        return i;
    }

    public final int LJJI(int i) {
        return LJJIFFI(i, this.LIZIZ);
    }

    public final int LJIILIIL(int i) {
        return C2386821IOv.LIZJ(LJIIL(i), this.LIZIZ);
    }

    public final boolean LJIIZILJ(int i) {
        return C2386821IOv.LIZLLL(LJIIL(i), this.LIZIZ);
    }

    public final Object LJJ(int i) {
        int iLJIIL = LJIIL(i);
        if (C2386821IOv.LIZLLL(iLJIIL, this.LIZIZ)) {
            return this.LIZJ[LJFF(LJ(iLJIIL, this.LIZIZ))];
        }
        return null;
    }

    public final C1GVF LJJIJIIJIL(int i) {
        C1GOJ c1gojLJJIJLIJ;
        HashMap<C1GOJ, C1GVF> map = this.LJ;
        if (map == null || (c1gojLJJIJLIJ = LJJIJLIJ(i)) == null) {
            return null;
        }
        return map.get(c1gojLJJIJLIJ);
    }

    public final void LJJJ(int i) {
        if (i >= 0) {
            C2237511Cb4 c2237511Cb4 = this.LJIJJLI;
            if (c2237511Cb4 == null) {
                c2237511Cb4 = new C2237511Cb4(0);
                this.LJIJJLI = c2237511Cb4;
            }
            c2237511Cb4.LIZ(i);
        }
    }

    public static void LJIJ(C2386701IOj c2386701IOj) {
        int i = c2386701IOj.LJIJI;
        int iLJIIL = c2386701IOj.LJIIL(i);
        int[] iArr = c2386701IOj.LIZIZ;
        int i2 = (iLJIIL * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) == 0) {
            iArr[i2] = i3 | 134217728;
            if (!C2386821IOv.LIZ(iLJIIL, iArr)) {
                c2386701IOj.LJJJ(c2386701IOj.LJJI(i));
            }
        }
    }

    public final C1GOJ LIZIZ(int i) {
        ArrayList<C1GOJ> arrayList = this.LIZLLL;
        int iLJI = C2386821IOv.LJI(arrayList, i, LJIIJ());
        if (iLJI < 0) {
            if (i > this.LJFF) {
                i = -(LJIIJ() - i);
            }
            C1GOJ c1goj = new C1GOJ(i);
            arrayList.add(-(iLJI + 1), c1goj);
            return c1goj;
        }
        return arrayList.get(iLJI);
    }

    public final Object LJIIJJI(int i) {
        int iLJIIL = LJIIL(i);
        int[] iArr = this.LIZIZ;
        int i2 = (iLJIIL * 5) + 1;
        if ((iArr[i2] & 268435456) != 0) {
            return this.LIZJ[LJ(iLJIIL, iArr) + C2386821IOv.LIZIZ(iArr[i2] >> 29)];
        }
        C0F5S.LIZ.getClass();
        return C0F5X.LIZIZ;
    }

    public final C1GOJ LJJIJLIJ(int i) {
        boolean z;
        ArrayList<C1GOJ> arrayList;
        int iLJI;
        if (i >= 0 && i < LJIIJ()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (iLJI = C2386821IOv.LJI((arrayList = this.LIZLLL), i, LJIIJ())) < 0) {
            return null;
        }
        return arrayList.get(iLJI);
    }

    public final void LJJIL(Object obj) {
        if (this.LJIIL > 0) {
            LJIILLIIL(1, this.LJIJI);
        }
        int i = this.LJII;
        this.LJII = i + 1;
        LJFF(i);
        int i2 = this.LJII;
        if (i2 <= this.LJIIIIZZ) {
            this.LIZJ[LJFF(i2 - 1)] = obj;
        } else {
            "Writing to an invalid slot".toString();
            C2386691IOi.LIZIZ("Writing to an invalid slot");
            throw null;
        }
    }

    public final void LJJIZ(Object obj) {
        int iLJIIL = LJIIL(this.LJIIZILJ);
        int[] iArr = this.LIZIZ;
        int i = (iLJIIL * 5) + 1;
        if ((iArr[i] & 268435456) != 0) {
            this.LIZJ[LJFF(LJ(iLJIIL, iArr) + C2386821IOv.LIZIZ(iArr[i] >> 29))] = obj;
        } else {
            "Updating the data of a group that was not created with a data slot".toString();
            C2386691IOi.LIZIZ("Updating the data of a group that was not created with a data slot");
            throw null;
        }
    }

    public C2386701IOj(C1IOS c1ios) {
        this.LIZ = c1ios;
        int[] iArr = c1ios.a;
        this.LIZIZ = iArr;
        Object[] objArr = c1ios.c;
        this.LIZJ = objArr;
        this.LIZLLL = c1ios.h;
        this.LJ = c1ios.i;
        int i = c1ios.b;
        this.LJFF = i;
        this.LJI = (iArr.length / 5) - i;
        int i2 = c1ios.d;
        this.LJIIIZ = i2;
        this.LJIIJ = objArr.length - i2;
        this.LJIIJJI = i;
        this.LJIILJJIL = new C1IPN();
        this.LJIILL = new C1IPN();
        this.LJIILLIIL = new C1IPN();
        this.LJIJ = i;
        this.LJIJI = -1;
    }

    public final void LIZ(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.LJIIL <= 0) {
                if (i == 0) {
                    return;
                }
                int i2 = this.LJIIZILJ + i;
                if (i2 >= this.LJIJI && i2 <= this.LJIJ) {
                    this.LJIIZILJ = i2;
                    int iLJ = LJ(LJIIL(i2), this.LIZIZ);
                    this.LJII = iLJ;
                    this.LJIIIIZZ = iLJ;
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cannot seek outside the current group (");
                sb.append(this.LJIJI);
                sb.append('-');
                sb.append(this.LJIJ);
                sb.append(')');
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                C2386691IOi.LIZIZ(strRelease);
                throw null;
            }
            "Cannot call seek() while inserting".toString();
            throw new IllegalStateException("Cannot call seek() while inserting");
        }
        "Cannot seek backwards".toString();
        C2386691IOi.LIZIZ("Cannot seek backwards");
        throw null;
    }

    public final void LJIIIIZZ(int i) {
        boolean z;
        if (this.LJIIL <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = this.LJIJI;
            if (i2 != i) {
                if (i >= i2 && i < this.LJIJ) {
                    int i3 = this.LJIIZILJ;
                    int i4 = this.LJII;
                    int i5 = this.LJIIIIZZ;
                    this.LJIIZILJ = i;
                    LJJIJIL();
                    this.LJIIZILJ = i3;
                    this.LJII = i4;
                    this.LJIIIIZZ = i5;
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Started group at ");
                sb.append(i);
                sb.append(" must be a subgroup of the group at ");
                sb.append(i2);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                C2386691IOi.LIZIZ(strRelease);
                throw null;
            }
            return;
        }
        "Cannot call ensureStarted() while inserting".toString();
        C2386691IOi.LIZIZ("Cannot call ensureStarted() while inserting");
        throw null;
    }

    public final void LJIILL(int i) {
        int iLJ;
        if (i > 0) {
            int i2 = this.LJIIZILJ;
            LJIJJ(i2);
            int i3 = this.LJFF;
            int i4 = this.LJI;
            int[] iArr = this.LIZIZ;
            int length = iArr.length / 5;
            int i5 = length - i4;
            int i6 = 0;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i7 = iMax - i5;
                ArraysKt.copyInto(iArr, iArr2, 0, 0, i3 * 5);
                ArraysKt.copyInto(iArr, iArr2, (i3 + i7) * 5, (i4 + i3) * 5, length * 5);
                this.LIZIZ = iArr2;
                i4 = i7;
            }
            int i8 = this.LJIJ;
            if (i8 >= i3) {
                this.LJIJ = i8 + i;
            }
            int i9 = i3 + i;
            this.LJFF = i9;
            this.LJI = i4 - i;
            if (i5 > 0) {
                iLJ = LJ(LJIIL(i2 + i), this.LIZIZ);
            } else {
                iLJ = 0;
            }
            if (this.LJIIJJI >= i3) {
                i6 = this.LJIIIZ;
            }
            int i10 = this.LJIIJ;
            int length2 = this.LIZJ.length;
            if (iLJ > i6) {
                iLJ = -(((length2 - i10) - iLJ) + 1);
            }
            for (int i11 = i3; i11 < i9; i11++) {
                this.LIZIZ[(i11 * 5) + 4] = iLJ;
            }
            int i12 = this.LJIIJJI;
            if (i12 >= i3) {
                this.LJIIJJI = i12 + i;
            }
        }
    }

    public final void LJIJJ(int i) {
        int iLJIIJ;
        C1GOJ c1goj;
        int i2;
        C1GOJ c1goj2;
        int i3;
        int i4;
        int i5 = this.LJI;
        int i6 = this.LJFF;
        if (i6 != i) {
            boolean z = true;
            if (!this.LIZLLL.isEmpty()) {
                int length = (this.LIZIZ.length / 5) - this.LJI;
                if (i6 < i) {
                    for (int iLJ = C2386821IOv.LJ(this.LIZLLL, i6, length); iLJ < this.LIZLLL.size() && (i3 = (c1goj2 = this.LIZLLL.get(iLJ)).LIZ) < 0 && (i4 = i3 + length) < i; iLJ++) {
                        c1goj2.LIZ = i4;
                    }
                } else {
                    for (int iLJ2 = C2386821IOv.LJ(this.LIZLLL, i, length); iLJ2 < this.LIZLLL.size() && (i2 = (c1goj = this.LIZLLL.get(iLJ2)).LIZ) >= 0; iLJ2++) {
                        c1goj.LIZ = -(length - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.LIZIZ;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    ArraysKt.copyInto(iArr, iArr, i8 + i7, i7, i9);
                } else {
                    ArraysKt.copyInto(iArr, iArr, i9, i9 + i8, i7 + i8);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int length2 = this.LIZIZ.length / 5;
            if (i6 >= length2) {
                z = false;
            }
            C2386691IOi.LJII(z);
            while (i6 < length2) {
                int i10 = (i6 * 5) + 2;
                int i11 = this.LIZIZ[i10];
                if (i11 > -2) {
                    iLJIIJ = i11;
                } else {
                    iLJIIJ = LJIIJ() + i11 + 2;
                }
                if (iLJIIJ >= i) {
                    iLJIIJ = -((LJIIJ() - iLJIIJ) + 2);
                }
                if (iLJIIJ != i11) {
                    this.LIZIZ[i10] = iLJIIJ;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.LJFF = i;
    }

    public final int LJ(int i, int[] iArr) {
        if (i >= this.LIZIZ.length / 5) {
            return this.LIZJ.length - this.LJIIJ;
        }
        int i2 = iArr[(i * 5) + 4];
        int i3 = this.LJIIJ;
        int length = this.LIZJ.length;
        if (i2 >= 0) {
            return i2;
        }
        return (length - i3) + i2 + 1;
    }

    public final int LJJIFFI(int i, int[] iArr) {
        int i2 = iArr[(LJIIL(i) * 5) + 2];
        if (i2 <= -2) {
            return LJIIJ() + i2 + 2;
        }
        return i2;
    }

    public final int LJJIJIIJI(int i, int[] iArr) {
        if (i >= this.LIZIZ.length / 5) {
            return this.LIZJ.length - this.LJIIJ;
        }
        int iLJII = C2386821IOv.LJII(i, iArr);
        int i2 = this.LJIIJ;
        int length = this.LIZJ.length;
        if (iLJII >= 0) {
            return iLJII;
        }
        return (length - i2) + iLJII + 1;
    }

    public final void LJJJI(int i, Object obj) {
        int iLJIIL = LJIIL(i);
        int[] iArr = this.LIZIZ;
        if (iLJIIL < iArr.length && C2386821IOv.LIZLLL(iLJIIL, iArr)) {
            this.LIZJ[LJFF(LJ(iLJIIL, this.LIZIZ))] = obj;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Updating the node of a group at ");
        sb.append(i);
        sb.append(" that was not created with as a node group");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        C2386691IOi.LIZIZ(strRelease);
        throw null;
    }

    public final boolean LJIILJJIL(int i, int i2) {
        int i3;
        int iLJIILIIL;
        int length;
        if (i2 == this.LJIJI) {
            length = this.LJIJ;
        } else {
            C1IPN c1ipn = this.LJIILJJIL;
            int i4 = c1ipn.LIZIZ;
            if (i4 > 0) {
                i3 = c1ipn.LIZ[i4 - 1];
            } else {
                i3 = 0;
            }
            if (i2 > i3) {
                iLJIILIIL = LJIILIIL(i2);
            } else {
                int i5 = 0;
                while (true) {
                    if (i5 >= i4) {
                        break;
                    }
                    if (c1ipn.LIZ[i5] == i2) {
                        if (i5 >= 0) {
                            length = ((this.LIZIZ.length / 5) - this.LJI) - this.LJIILL.LIZ[i5];
                        }
                    } else {
                        i5++;
                    }
                }
                iLJIILIIL = LJIILIIL(i2);
            }
            length = iLJIILIIL + i2;
        }
        if (i <= i2 || i >= length) {
            return false;
        }
        return true;
    }

    public final void LJIILLIIL(int i, int i2) {
        if (i > 0) {
            LJIJJLI(this.LJII, i2);
            int i3 = this.LJIIIZ;
            int i4 = this.LJIIJ;
            if (i4 < i) {
                Object[] objArr = this.LIZJ;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                ArraysKt.copyInto(objArr, objArr2, 0, 0, i3);
                ArraysKt.copyInto(objArr, objArr2, i3 + i7, i4 + i3, length);
                this.LIZJ = objArr2;
                i4 = i7;
            }
            int i8 = this.LJIIIIZZ;
            if (i8 >= i3) {
                this.LJIIIIZZ = i8 + i;
            }
            this.LJIIIZ = i3 + i;
            this.LJIIJ = i4 - i;
        }
    }

    public final void LJIJI(C1IOS c1ios, int i) {
        boolean z;
        if (this.LJIIL > 0) {
            z = true;
        } else {
            z = false;
        }
        C2386691IOi.LJII(z);
        if (i == 0 && this.LJIIZILJ == 0 && this.LIZ.b == 0) {
            int iLIZJ = C2386821IOv.LIZJ(i, c1ios.a);
            int i2 = c1ios.b;
            if (iLIZJ == i2) {
                int[] iArr = this.LIZIZ;
                Object[] objArr = this.LIZJ;
                ArrayList<C1GOJ> arrayList = this.LIZLLL;
                HashMap<C1GOJ, C1GVF> map = this.LJ;
                int[] iArr2 = c1ios.a;
                Object[] objArr2 = c1ios.c;
                int i3 = c1ios.d;
                HashMap<C1GOJ, C1GVF> map2 = c1ios.i;
                this.LIZIZ = iArr2;
                this.LIZJ = objArr2;
                this.LIZLLL = c1ios.h;
                this.LJFF = i2;
                this.LJI = (iArr2.length / 5) - i2;
                this.LJIIIZ = i3;
                this.LJIIJ = objArr2.length - i3;
                this.LJIIJJI = i2;
                this.LJ = map2;
                c1ios.a = iArr;
                c1ios.b = 0;
                c1ios.c = objArr;
                c1ios.d = 0;
                c1ios.h = arrayList;
                c1ios.i = map;
                return;
            }
        }
        C2386701IOj c2386701IOjLJ = c1ios.LJ();
        try {
            C2386711IOk.LIZ(c2386701IOjLJ, i, this, true, true, false);
        } finally {
            c2386701IOjLJ.LIZLLL();
        }
    }

    public final void LJIJJLI(int i, int i2) {
        int i3 = this.LJIIJ;
        int i4 = this.LJIIIZ;
        int i5 = this.LJIIJJI;
        if (i4 != i) {
            Object[] objArr = this.LIZJ;
            if (i < i4) {
                ArraysKt.copyInto(objArr, objArr, i + i3, i, i4);
            } else {
                ArraysKt.copyInto(objArr, objArr, i4, i4 + i3, i + i3);
            }
        }
        int iMin = Math.min(i2 + 1, LJIIJ());
        if (i5 != iMin) {
            int length = this.LIZJ.length - i3;
            if (iMin < i5) {
                int iLJIIL = LJIIL(iMin);
                int iLJIIL2 = LJIIL(i5);
                int i6 = this.LJFF;
                while (iLJIIL < iLJIIL2) {
                    int[] iArr = this.LIZIZ;
                    int i7 = (iLJIIL * 5) + 4;
                    int i8 = iArr[i7];
                    if (i8 >= 0) {
                        iArr[i7] = -((length - i8) + 1);
                        iLJIIL++;
                        if (iLJIIL == i6) {
                            iLJIIL += this.LJI;
                        }
                    } else {
                        "Unexpected anchor value, expected a positive anchor".toString();
                        C2386691IOi.LIZIZ("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                }
            } else {
                int iLJIIL3 = LJIIL(i5);
                int iLJIIL4 = LJIIL(iMin);
                while (iLJIIL3 < iLJIIL4) {
                    int[] iArr2 = this.LIZIZ;
                    int i9 = (iLJIIL3 * 5) + 4;
                    int i10 = iArr2[i9];
                    if (i10 < 0) {
                        iArr2[i9] = i10 + length + 1;
                        iLJIIL3++;
                        if (iLJIIL3 == this.LJFF) {
                            iLJIIL3 += this.LJI;
                        }
                    } else {
                        "Unexpected anchor value, expected a negative anchor".toString();
                        C2386691IOi.LIZIZ("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                }
            }
            this.LJIIJJI = iMin;
        }
        this.LJIIIZ = i;
    }

    public final List LJIL(C1GOJ c1goj, C2386701IOj c2386701IOj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iLJFF;
        boolean z5;
        boolean z6 = true;
        if (c2386701IOj.LJIIL > 0) {
            z = true;
        } else {
            z = false;
        }
        C2386691IOi.LJII(z);
        if (this.LJIIL == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C2386691IOi.LJII(z2);
        if (c1goj.LIZ != Integer.MIN_VALUE) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2386691IOi.LJII(z3);
        int iLJIIJ = c1goj.LIZ;
        if (iLJIIJ < 0) {
            iLJIIJ += LJIIJ();
        }
        int i = iLJIIJ + 1;
        int i2 = this.LJIIZILJ;
        if (i2 <= i && i < this.LJIJ) {
            z4 = true;
        } else {
            z4 = false;
        }
        C2386691IOi.LJII(z4);
        int iLJJI = LJJI(i);
        int iLJIILIIL = LJIILIIL(i);
        if (LJIIZILJ(i)) {
            iLJFF = 1;
        } else {
            iLJFF = C2386821IOv.LJFF(LJIIL(i), this.LIZIZ);
        }
        List listLIZ = C2386711IOk.LIZ(this, i, c2386701IOj, false, false, true);
        LJJJ(iLJJI);
        if (iLJFF > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        while (iLJJI >= i2) {
            int iLJIIL = LJIIL(iLJJI);
            int[] iArr = this.LIZIZ;
            C2386821IOv.LJIIIIZZ(iLJIIL, C2386821IOv.LIZJ(iLJIIL, iArr) - iLJIILIIL, iArr);
            if (z5) {
                if (C2386821IOv.LIZLLL(iLJIIL, this.LIZIZ)) {
                    z5 = false;
                } else {
                    int[] iArr2 = this.LIZIZ;
                    C2386821IOv.LJIIIZ(iLJIIL, C2386821IOv.LJFF(iLJIIL, iArr2) - iLJFF, iArr2);
                }
            }
            iLJJI = LJJI(iLJJI);
        }
        if (z5) {
            if (this.LJIILIIL < iLJFF) {
                z6 = false;
            }
            C2386691IOi.LJII(z6);
            this.LJIILIIL -= iLJFF;
        }
        return listLIZ;
    }

    public final boolean LJJIIJ(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList<C1GOJ> arrayList = this.LIZLLL;
            LJIJJ(i);
            if (!arrayList.isEmpty()) {
                HashMap<C1GOJ, C1GVF> map = this.LJ;
                int i3 = i2 + i;
                int iLJ = C2386821IOv.LJ(this.LIZLLL, i3, (this.LIZIZ.length / 5) - this.LJI);
                if (iLJ >= this.LIZLLL.size()) {
                    iLJ--;
                }
                int i4 = iLJ + 1;
                int i5 = 0;
                while (iLJ >= 0) {
                    C1GOJ c1goj = this.LIZLLL.get(iLJ);
                    int iLJIIJ = c1goj.LIZ;
                    if (iLJIIJ < 0) {
                        iLJIIJ += LJIIJ();
                    }
                    if (iLJIIJ < i) {
                        break;
                    }
                    if (iLJIIJ < i3) {
                        c1goj.LIZ = Integer.MIN_VALUE;
                        if (map != null) {
                            map.remove(c1goj);
                        }
                        if (i5 == 0) {
                            i5 = iLJ + 1;
                        }
                        i4 = iLJ;
                    }
                    iLJ--;
                }
                if (i4 < i5) {
                    z = true;
                    this.LIZLLL.subList(i4, i5).clear();
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.LJFF = i;
            this.LJI += i2;
            int i6 = this.LJIIJJI;
            if (i6 > i) {
                this.LJIIJJI = Math.max(i, i6 - i2);
            }
            int i7 = this.LJIJ;
            if (i7 >= this.LJFF) {
                this.LJIJ = i7 - i2;
            }
            int i8 = this.LJIJI;
            if (i8 >= 0) {
                if (C2386821IOv.LIZ(LJIIL(i8), this.LIZIZ)) {
                    LJJJ(i8);
                }
            }
        }
        return z;
    }

    public final void LJJIIJZLJL(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.LJIIJ;
            int i5 = i + i2;
            LJIJJLI(i5, i3);
            this.LJIIIZ = i;
            this.LJIIJ = i4 + i2;
            ArraysKt___ArraysJvmKt.fill(this.LIZJ, (Object) null, i, i5);
            int i6 = this.LJIIIIZZ;
            if (i6 >= i) {
                this.LJIIIIZZ = i6 - i2;
            }
        }
    }

    public final void LJIIIZ(int i, int i2, int i3) {
        if (i >= this.LJFF) {
            i = -((LJIIJ() - i) + 2);
        }
        while (i3 < i2) {
            this.LIZIZ[(LJIIL(i3) * 5) + 2] = i;
            int iLIZJ = C2386821IOv.LIZJ(LJIIL(i3), this.LIZIZ) + i3;
            LJIIIZ(i3, iLIZJ, i3 + 1);
            i3 = iLIZJ;
        }
    }

    public final Object LJJIIZ(int i, int i2, Object obj) {
        int iLJJIJIIJI = LJJIJIIJI(LJIIL(i), this.LIZIZ);
        int iLJ = LJ(LJIIL(i + 1), this.LIZIZ);
        int i3 = iLJJIJIIJI + i2;
        if (i3 >= iLJJIJIIJI && i3 < iLJ) {
            int iLJFF = LJFF(i3);
            Object[] objArr = this.LIZJ;
            Object obj2 = objArr[iLJFF];
            objArr[iLJFF] = obj;
            return obj2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Write to an invalid slot index ");
        sb.append(i2);
        sb.append(" for group ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        C2386691IOi.LIZIZ(strRelease);
        throw null;
    }

    public final void LJJIJL(Object obj, int i, Object obj2, boolean z) {
        boolean z2;
        int iLIZJ;
        int i2;
        int i3;
        int i4;
        int i5;
        C1GVF c1gvfLJJIJIIJIL;
        int i6 = this.LJIJI;
        int i7 = 1;
        if (this.LJIIL > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIILLIIL.LIZIZ(this.LJIILIIL);
        if (z2) {
            LJIILL(1);
            int i8 = this.LJIIZILJ;
            int iLJIIL = LJIIL(i8);
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (obj != c0f5y) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (z || obj2 == c0f5y) {
                i7 = 0;
            }
            int[] iArr = this.LIZIZ;
            int i9 = this.LJIJI;
            int i10 = this.LJII;
            if (z) {
                i3 = 1073741824;
            } else {
                i3 = 0;
            }
            if (i2 != 0) {
                i4 = 536870912;
            } else {
                i4 = 0;
            }
            if (i7 != 0) {
                i5 = 268435456;
            } else {
                i5 = 0;
            }
            int i11 = iLJIIL * 5;
            iArr[i11] = i;
            iArr[i11 + 1] = i3 | i4 | i5;
            iArr[i11 + 2] = i9;
            iArr[i11 + 3] = 0;
            iArr[i11 + 4] = i10;
            this.LJIIIIZZ = i10;
            int i12 = (z ? 1 : 0) + i2 + i7;
            if (i12 > 0) {
                LJIILLIIL(i12, i8);
                Object[] objArr = this.LIZJ;
                int i13 = this.LJII;
                if (z) {
                    objArr[i13] = obj2;
                    i13++;
                }
                if (i2 != 0) {
                    objArr[i13] = obj;
                    i13++;
                }
                if (i7 != 0) {
                    objArr[i13] = obj2;
                    i13++;
                }
                this.LJII = i13;
            }
            this.LJIILIIL = 0;
            iLIZJ = i8 + 1;
            this.LJIJI = i8;
            this.LJIIZILJ = iLIZJ;
            if (i6 >= 0 && (c1gvfLJJIJIIJIL = LJJIJIIJIL(i6)) != null) {
                C1GVF c1gvfLIZIZ = c1gvfLJJIJIIJIL.LIZIZ();
                C1GOJ c1gojLIZIZ = LIZIZ(i8);
                ArrayList<Object> arrayList = c1gvfLIZIZ.LIZIZ;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                c1gvfLIZIZ.LIZIZ = arrayList;
                arrayList.add(c1gojLIZIZ);
            }
        } else {
            this.LJIILJJIL.LIZIZ(i6);
            this.LJIILL.LIZIZ(((this.LIZIZ.length / 5) - this.LJI) - this.LJIJ);
            int i14 = this.LJIIZILJ;
            int iLJIIL2 = LJIIL(i14);
            C0F5S.LIZ.getClass();
            if (!Intrinsics.areEqual(obj2, C0F5X.LIZIZ)) {
                if (z) {
                    LJJJI(this.LJIIZILJ, obj2);
                } else {
                    LJJIZ(obj2);
                }
            }
            this.LJII = LJJIJIIJI(iLJIIL2, this.LIZIZ);
            this.LJIIIIZZ = LJ(LJIIL(this.LJIIZILJ + 1), this.LIZIZ);
            this.LJIILIIL = C2386821IOv.LJFF(iLJIIL2, this.LIZIZ);
            this.LJIJI = i14;
            this.LJIIZILJ = i14 + 1;
            iLIZJ = i14 + C2386821IOv.LIZJ(iLJIIL2, this.LIZIZ);
        }
        this.LJIJ = iLIZJ;
    }
}
