package X;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.181a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212583181a<K, V> {
    public static final C212583181a LJ = new C212583181a(0, 0, new Object[0], null);
    public int LIZ;
    public int LIZIZ;
    public final C181L LIZJ;
    public Object[] LIZLLL;

    public C212583181a() {
        throw null;
    }

    public final int LIZIZ() {
        if (this.LIZIZ == 0) {
            return this.LIZLLL.length / 2;
        }
        int iBitCount = Integer.bitCount(this.LIZ);
        int length = this.LIZLLL.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += LJIJ(i).LIZIZ();
        }
        return iBitCount;
    }

    public final V LJJ(int i) {
        return (V) this.LIZLLL[i + 1];
    }

    public final int LJFF(int i) {
        return Integer.bitCount((i - 1) & this.LIZ) * 2;
    }

    public final boolean LJII(int i) {
        if ((i & this.LIZ) != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ(int i) {
        if ((i & this.LIZIZ) != 0) {
            return true;
        }
        return false;
    }

    public final C212583181a<K, V> LJIJ(int i) {
        Object obj = this.LIZLLL[i];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (C212583181a) obj;
    }

    public final int LJIJI(int i) {
        return (this.LIZLLL.length - 1) - Integer.bitCount((i - 1) & this.LIZIZ);
    }

    public final boolean LIZJ(K k) {
        IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, this.LIZLLL.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
            while (!Intrinsics.areEqual(k, this.LIZLLL[first])) {
                if (first != last) {
                    first += step;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean LJ(C212583181a<K, V> c212583181a) {
        if (this == c212583181a) {
            return true;
        }
        if (this.LIZIZ != c212583181a.LIZIZ || this.LIZ != c212583181a.LIZ) {
            return false;
        }
        int length = this.LIZLLL.length;
        for (int i = 0; i < length; i++) {
            if (this.LIZLLL[i] != c212583181a.LIZLLL[i]) {
                return false;
            }
        }
        return true;
    }

    public final C212583181a<K, V> LJIIJ(int i, C181Z<K, V> c181z) {
        c181z.LIZLLL(c181z.size() - 1);
        c181z.d = LJJ(i);
        Object[] objArr = this.LIZLLL;
        if (objArr.length == 2) {
            return null;
        }
        if (this.LIZJ == c181z.b) {
            this.LIZLLL = C212588181f.LIZIZ(i, objArr);
            return this;
        }
        return new C212583181a<>(0, 0, C212588181f.LIZIZ(i, objArr), c181z.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZLLL(int i, int i2, Object obj) {
        int i3 = 1 << ((i >> i2) & 31);
        if (LJII(i3)) {
            return Intrinsics.areEqual(obj, this.LIZLLL[LJFF(i3)]);
        }
        if (LJIIIIZZ(i3)) {
            C212583181a<K, V> c212583181aLJIJ = LJIJ(LJIJI(i3));
            if (i2 == 30) {
                return c212583181aLJIJ.LIZJ(obj);
            }
            return c212583181aLJIJ.LIZLLL(i, i2 + 5, obj);
        }
        return false;
    }

    public final C212583181a<K, V> LJIILL(int i, int i2, C181Z<K, V> c181z) {
        c181z.LIZLLL(c181z.size() - 1);
        c181z.d = LJJ(i);
        Object[] objArr = this.LIZLLL;
        if (objArr.length == 2) {
            return null;
        }
        if (this.LIZJ == c181z.b) {
            this.LIZLLL = C212588181f.LIZIZ(i, objArr);
            this.LIZ ^= i2;
            return this;
        }
        return new C212583181a<>(i2 ^ this.LIZ, this.LIZIZ, C212588181f.LIZIZ(i, objArr), c181z.b);
    }

    public final C212583181a<K, V> LJIIZILJ(int i, C212583181a<K, V> c212583181a, C181L c181l) {
        Object[] objArr = this.LIZLLL;
        if (objArr.length == 1 && c212583181a.LIZLLL.length == 2 && c212583181a.LIZIZ == 0) {
            c212583181a.LIZ = this.LIZIZ;
            return c212583181a;
        }
        if (this.LIZJ == c181l) {
            objArr[i] = c212583181a;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = c212583181a;
        return new C212583181a<>(this.LIZ, this.LIZIZ, objArrCopyOf, c181l);
    }

    public final Object LJI(int i, int i2, Object obj) {
        int i3 = 1 << ((i >> i2) & 31);
        if (LJII(i3)) {
            int iLJFF = LJFF(i3);
            if (!Intrinsics.areEqual(obj, this.LIZLLL[iLJFF])) {
                return null;
            }
            return LJJ(iLJFF);
        }
        if (!LJIIIIZZ(i3)) {
            return null;
        }
        C212583181a<K, V> c212583181aLJIJ = LJIJ(LJIJI(i3));
        if (i2 == 30) {
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, c212583181aLJIJ.LIZLLL.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                while (!Intrinsics.areEqual(obj, c212583181aLJIJ.LIZLLL[first])) {
                    if (first != last) {
                        first += step;
                    }
                }
                return c212583181aLJIJ.LJJ(first);
            }
            return null;
        }
        return c212583181aLJIJ.LJI(i, i2 + 5, obj);
    }

    public final C212583181a<K, V> LJIL(int i, int i2, C212583181a<K, V> c212583181a) {
        Object[] objArr = c212583181a.LIZLLL;
        if (objArr.length == 2 && c212583181a.LIZIZ == 0) {
            if (this.LIZLLL.length == 1) {
                c212583181a.LIZ = this.LIZIZ;
                return c212583181a;
            }
            int iLJFF = LJFF(i2);
            Object[] objArr2 = this.LIZLLL;
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            ArraysKt.copyInto(objArrCopyOf, objArrCopyOf, i + 2, i + 1, objArr2.length);
            ArraysKt.copyInto(objArrCopyOf, objArrCopyOf, iLJFF + 2, iLJFF, i);
            objArrCopyOf[iLJFF] = obj;
            objArrCopyOf[iLJFF + 1] = obj2;
            return new C212583181a<>(this.LIZ ^ i2, i2 ^ this.LIZIZ, objArrCopyOf, null);
        }
        Object[] objArr3 = this.LIZLLL;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        objArrCopyOf2[i] = c212583181a;
        return new C212583181a<>(this.LIZ, this.LIZIZ, objArrCopyOf2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
    
        if (r1 == null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C212583181a LJIJJLI(int r12, int r13, java.lang.Object r14) {
        /*
            r11 = this;
            int r0 = r12 >> r13
            r0 = r0 & 31
            r3 = 1
            int r5 = r3 << r0
            boolean r0 = r11.LJII(r5)
            r8 = 2
            r4 = 0
            if (r0 == 0) goto L33
            int r2 = r11.LJFF(r5)
            java.lang.Object[] r0 = r11.LIZLLL
            r0 = r0[r2]
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
            if (r0 == 0) goto L32
            java.lang.Object[] r1 = r11.LIZLLL
            int r0 = r1.length
            if (r0 == r8) goto L31
            java.lang.Object[] r3 = X.C212588181f.LIZIZ(r2, r1)
            X.181a r2 = new X.181a
            int r1 = r11.LIZ
            r1 = r1 ^ r5
            int r0 = r11.LIZIZ
            r2.<init>(r1, r0, r3, r4)
            return r2
        L31:
            return r4
        L32:
            return r11
        L33:
            boolean r0 = r11.LJIIIIZZ(r5)
            if (r0 == 0) goto La7
            int r2 = r11.LJIJI(r5)
            X.181a r6 = r11.LJIJ(r2)
            r0 = 30
            if (r13 != r0) goto L8a
            java.lang.Object[] r0 = r6.LIZLLL
            int r0 = r0.length
            r7 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r7, r0)
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r8)
            int r9 = r0.getFirst()
            int r10 = r0.getLast()
            int r1 = r0.getStep()
            if (r1 <= 0) goto L69
            if (r9 <= r10) goto L6d
        L61:
            r1 = r6
        L62:
            if (r6 == r1) goto La6
            X.181a r4 = r11.LJIL(r2, r5, r1)
        L68:
            return r4
        L69:
            if (r1 >= 0) goto L61
            if (r10 > r9) goto L61
        L6d:
            java.lang.Object[] r0 = r6.LIZLLL
            r0 = r0[r9]
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
            if (r0 == 0) goto L86
            java.lang.Object[] r1 = r6.LIZLLL
            int r0 = r1.length
            if (r0 == r8) goto L92
            java.lang.Object[] r0 = X.C212588181f.LIZIZ(r9, r1)
            X.181a r1 = new X.181a
            r1.<init>(r7, r7, r0, r4)
            goto L62
        L86:
            if (r9 == r10) goto L61
            int r9 = r9 + r1
            goto L6d
        L8a:
            int r0 = r13 + 5
            X.181a r1 = r6.LJIJJLI(r12, r0, r14)
            if (r1 != 0) goto L62
        L92:
            java.lang.Object[] r1 = r11.LIZLLL
            int r0 = r1.length
            if (r0 == r3) goto L68
            java.lang.Object[] r3 = X.C212588181f.LIZJ(r2, r1)
            X.181a r2 = new X.181a
            int r1 = r11.LIZ
            int r0 = r11.LIZIZ
            r5 = r5 ^ r0
            r2.<init>(r1, r5, r3, r4)
            return r2
        La6:
            return r11
        La7:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C212583181a.LJIJJLI(int, int, java.lang.Object):X.181a");
    }

    public C212583181a(int i, int i2, Object[] objArr, C181L c181l) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c181l;
        this.LIZLLL = objArr;
    }

    public final C212583181a<K, V> LJIILIIL(int i, K k, int i2, C181Z<K, V> c181z) {
        C212583181a<K, V> c212583181aLJIILIIL;
        int i3 = 1 << ((i >> i2) & 31);
        if (LJII(i3)) {
            int iLJFF = LJFF(i3);
            if (!Intrinsics.areEqual(k, this.LIZLLL[iLJFF])) {
                return this;
            }
            return LJIILL(iLJFF, i3, c181z);
        }
        if (!LJIIIIZZ(i3)) {
            return this;
        }
        int iLJIJI = LJIJI(i3);
        C212583181a<K, V> c212583181aLJIJ = LJIJ(iLJIJI);
        if (i2 == 30) {
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, c212583181aLJIJ.LIZLLL.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if (step <= 0 ? step >= 0 || last > first : first > last) {
                c212583181aLJIILIIL = c212583181aLJIJ;
                break;
            }
            while (!Intrinsics.areEqual(k, c212583181aLJIJ.LIZLLL[first])) {
                if (first == last) {
                    c212583181aLJIILIIL = c212583181aLJIJ;
                    break;
                }
                first += step;
            }
            c212583181aLJIILIIL = c212583181aLJIJ.LJIIJ(first, c181z);
        } else {
            c212583181aLJIILIIL = c212583181aLJIJ.LJIILIIL(i, k, i2 + 5, c181z);
        }
        return LJIILLIIL(c212583181aLJIJ, c212583181aLJIILIIL, iLJIJI, i3, c181z.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C181U LJIJJ(int i, Object obj, int i2, Object obj2) {
        C181U c181uLJIJJ;
        int i3 = 1 << ((i >> i2) & 31);
        if (LJII(i3)) {
            int iLJFF = LJFF(i3);
            if (Intrinsics.areEqual(obj, this.LIZLLL[iLJFF])) {
                if (LJJ(iLJFF) == obj2) {
                    return null;
                }
                Object[] objArr = this.LIZLLL;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
                objArrCopyOf[iLJFF + 1] = obj2;
                return new C181U(new C212583181a(this.LIZ, this.LIZIZ, objArrCopyOf, null), 0);
            }
            return new C181U(new C212583181a(this.LIZ ^ i3, this.LIZIZ | i3, LIZ(iLJFF, i3, i, obj, obj2, i2, null), null), 1);
        }
        if (LJIIIIZZ(i3)) {
            int iLJIJI = LJIJI(i3);
            C212583181a<K, V> c212583181aLJIJ = LJIJ(iLJIJI);
            if (i2 == 30) {
                IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, c212583181aLJIJ.LIZLLL.length), 2);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if (step <= 0 ? step >= 0 || last > first : first > last) {
                    c181uLJIJJ = new C181U(new C212583181a(0, 0, C212588181f.LIZ(c212583181aLJIJ.LIZLLL, 0, obj, obj2), null), 1);
                    break;
                }
                while (!Intrinsics.areEqual(obj, c212583181aLJIJ.LIZLLL[first])) {
                    if (first == last) {
                        c181uLJIJJ = new C181U(new C212583181a(0, 0, C212588181f.LIZ(c212583181aLJIJ.LIZLLL, 0, obj, obj2), null), 1);
                        break;
                    }
                    first += step;
                }
                if (obj2 == c212583181aLJIJ.LJJ(first)) {
                    return null;
                }
                Object[] objArr2 = c212583181aLJIJ.LIZLLL;
                Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, size)");
                objArrCopyOf2[first + 1] = obj2;
                c181uLJIJJ = new C181U(new C212583181a(0, 0, objArrCopyOf2, null), 0);
            } else {
                c181uLJIJJ = c212583181aLJIJ.LJIJJ(i, obj, i2 + 5, obj2);
                if (c181uLJIJJ == null) {
                    return null;
                }
            }
            c181uLJIJJ.LIZ = LJIL(iLJIJI, i3, c181uLJIJJ.LIZ);
            return c181uLJIJJ;
        }
        return new C181U(new C212583181a(this.LIZ | i3, this.LIZIZ, C212588181f.LIZ(this.LIZLLL, LJFF(i3), obj, obj2), null), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r26v0, types: [X.181a, X.181a<K, V>] */
    /* JADX WARN: Type inference failed for: r9v10, types: [X.181a] */
    /* JADX WARN: Type inference failed for: r9v11, types: [X.181a] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14, types: [X.181a] */
    /* JADX WARN: Type inference failed for: r9v15, types: [X.181a] */
    /* JADX WARN: Type inference failed for: r9v16, types: [X.181a] */
    /* JADX WARN: Type inference failed for: r9v8, types: [X.181a] */
    public final C212583181a<K, V> LJIIL(C212583181a<K, V> c212583181a, int i, C2059007vF c2059007vF, C181Z<K, V> c181z) {
        C212583181a<K, V> c212583181a2;
        int iHashCode;
        int iHashCode2;
        C212583181a<K, V> c212583181aLJIJ;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        if (this == c212583181a) {
            c2059007vF.LIZ += LIZIZ();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            C181L c181l = c181z.b;
            Object[] objArr = this.LIZLLL;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + c212583181a.LIZLLL.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.LIZLLL.length;
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, c212583181a.LIZLLL.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                while (true) {
                    if (!LIZJ(c212583181a.LIZLLL[first])) {
                        Object[] objArr2 = c212583181a.LIZLLL;
                        objArrCopyOf[length] = objArr2[first];
                        objArrCopyOf[length + 1] = objArr2[first + 1];
                        length += 2;
                    } else {
                        c2059007vF.LIZ++;
                    }
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
            if (length == this.LIZLLL.length) {
                return this;
            }
            if (length == c212583181a.LIZLLL.length) {
                return c212583181a;
            }
            if (length == objArrCopyOf.length) {
                return new C212583181a<>(0, 0, objArrCopyOf, c181l);
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
            return new C212583181a<>(0, 0, objArrCopyOf2, c181l);
        }
        int i3 = this.LIZIZ | c212583181a.LIZIZ;
        int i4 = this.LIZ;
        int i5 = c212583181a.LIZ;
        int i6 = (i4 ^ i5) & (~i3);
        int i7 = i4 & i5;
        while (i7 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i7);
            if (Intrinsics.areEqual(this.LIZLLL[LJFF(iLowestOneBit)], c212583181a.LIZLLL[c212583181a.LJFF(iLowestOneBit)])) {
                i6 |= iLowestOneBit;
            } else {
                i3 |= iLowestOneBit;
            }
            i7 ^= iLowestOneBit;
        }
        if ((i3 & i6) == 0) {
            if (Intrinsics.areEqual(this.LIZJ, c181z.b) && this.LIZ == i6 && this.LIZIZ == i3) {
                c212583181a2 = this;
            } else {
                c212583181a2 = new C212583181a<>(i6, i3, new Object[(Integer.bitCount(i6) * 2) + Integer.bitCount(i3)], null);
            }
            int i8 = 0;
            while (i3 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i3);
                ?? r12 = c212583181a2.LIZLLL;
                int length2 = (r12.length - 1) - i8;
                if (LJIIIIZZ(iLowestOneBit2)) {
                    c212583181aLJIJ = (C212583181a<K, V>) LJIJ(LJIJI(iLowestOneBit2));
                    if (c212583181a.LJIIIIZZ(iLowestOneBit2)) {
                        c212583181aLJIJ = (C212583181a<K, V>) c212583181aLJIJ.LJIIL(c212583181a.LJIJ(c212583181a.LJIJI(iLowestOneBit2)), i + 5, c2059007vF, c181z);
                    } else if (c212583181a.LJII(iLowestOneBit2)) {
                        int iLJFF = c212583181a.LJFF(iLowestOneBit2);
                        Object obj = c212583181a.LIZLLL[iLJFF];
                        V vLJJ = c212583181a.LJJ(iLJFF);
                        int size = c181z.size();
                        if (obj != null) {
                            iHashCode5 = obj.hashCode();
                        } else {
                            iHashCode5 = 0;
                        }
                        c212583181aLJIJ = (C212583181a<K, V>) c212583181aLJIJ.LJIIJJI(iHashCode5, obj, vLJJ, i + 5, c181z);
                        if (c181z.size() == size) {
                            c2059007vF.LIZ++;
                        }
                    }
                } else if (c212583181a.LJIIIIZZ(iLowestOneBit2)) {
                    c212583181aLJIJ = c212583181a.LJIJ(c212583181a.LJIJI(iLowestOneBit2));
                    if (LJII(iLowestOneBit2)) {
                        int iLJFF2 = LJFF(iLowestOneBit2);
                        Object obj2 = this.LIZLLL[iLJFF2];
                        if (obj2 != null) {
                            iHashCode3 = obj2.hashCode();
                        } else {
                            iHashCode3 = 0;
                        }
                        int i9 = i + 5;
                        if (c212583181aLJIJ.LIZLLL(iHashCode3, i9, obj2)) {
                            c2059007vF.LIZ++;
                        } else {
                            Object objLJJ = LJJ(iLJFF2);
                            if (obj2 != null) {
                                iHashCode4 = obj2.hashCode();
                            } else {
                                iHashCode4 = 0;
                            }
                            c212583181aLJIJ = (C212583181a<K, V>) c212583181aLJIJ.LJIIJJI(iHashCode4, obj2, objLJJ, i9, c181z);
                        }
                    }
                } else {
                    int iLJFF3 = LJFF(iLowestOneBit2);
                    Object obj3 = this.LIZLLL[iLJFF3];
                    Object objLJJ2 = LJJ(iLJFF3);
                    int iLJFF4 = c212583181a.LJFF(iLowestOneBit2);
                    Object obj4 = c212583181a.LIZLLL[iLJFF4];
                    V vLJJ2 = c212583181a.LJJ(iLJFF4);
                    if (obj3 != null) {
                        iHashCode = obj3.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    if (obj4 != null) {
                        iHashCode2 = obj4.hashCode();
                    } else {
                        iHashCode2 = 0;
                    }
                    c212583181aLJIJ = (C212583181a<K, V>) LJIIIZ(iHashCode, obj3, objLJJ2, iHashCode2, obj4, vLJJ2, i + 5, c181z.b);
                }
                r12[length2] = c212583181aLJIJ;
                i8++;
                i3 ^= iLowestOneBit2;
                i2 = 0;
            }
            while (i6 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i6);
                int i10 = i2 * 2;
                if (!c212583181a.LJII(iLowestOneBit3)) {
                    int iLJFF5 = LJFF(iLowestOneBit3);
                    Object[] objArr3 = c212583181a2.LIZLLL;
                    objArr3[i10] = this.LIZLLL[iLJFF5];
                    objArr3[i10 + 1] = LJJ(iLJFF5);
                } else {
                    int iLJFF6 = c212583181a.LJFF(iLowestOneBit3);
                    Object[] objArr4 = c212583181a2.LIZLLL;
                    objArr4[i10] = c212583181a.LIZLLL[iLJFF6];
                    objArr4[i10 + 1] = c212583181a.LJJ(iLJFF6);
                    if (LJII(iLowestOneBit3)) {
                        c2059007vF.LIZ++;
                    }
                }
                i2++;
                i6 ^= iLowestOneBit3;
            }
            if (LJ(c212583181a2)) {
                return this;
            }
            if (c212583181a.LJ(c212583181a2)) {
                return c212583181a;
            }
            return c212583181a2;
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public final C212583181a<K, V> LJIILLIIL(C212583181a<K, V> c212583181a, C212583181a<K, V> c212583181a2, int i, int i2, C181L c181l) {
        if (c212583181a2 == null) {
            Object[] objArr = this.LIZLLL;
            if (objArr.length == 1) {
                return null;
            }
            if (this.LIZJ == c181l) {
                this.LIZLLL = C212588181f.LIZJ(i, objArr);
                this.LIZIZ ^= i2;
            } else {
                return new C212583181a<>(this.LIZ, i2 ^ this.LIZIZ, C212588181f.LIZJ(i, objArr), c181l);
            }
        } else if (this.LIZJ == c181l || c212583181a != c212583181a2) {
            return LJIIZILJ(i, c212583181a2, c181l);
        }
        return this;
    }

    public final C212583181a<K, V> LJIILJJIL(int i, K k, V v, int i2, C181Z<K, V> c181z) {
        C212583181a<K, V> c212583181aLJIILJJIL;
        int i3 = 1 << ((i >> i2) & 31);
        if (LJII(i3)) {
            int iLJFF = LJFF(i3);
            if (!Intrinsics.areEqual(k, this.LIZLLL[iLJFF]) || !Intrinsics.areEqual(v, LJJ(iLJFF))) {
                return this;
            }
            return LJIILL(iLJFF, i3, c181z);
        }
        if (!LJIIIIZZ(i3)) {
            return this;
        }
        int iLJIJI = LJIJI(i3);
        C212583181a<K, V> c212583181aLJIJ = LJIJ(iLJIJI);
        if (i2 == 30) {
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, c212583181aLJIJ.LIZLLL.length), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if (step <= 0 ? step >= 0 || last > first : first > last) {
                c212583181aLJIILJJIL = c212583181aLJIJ;
            } else {
                while (true) {
                    if (Intrinsics.areEqual(k, c212583181aLJIJ.LIZLLL[first]) && Intrinsics.areEqual(v, c212583181aLJIJ.LJJ(first))) {
                        c212583181aLJIILJJIL = c212583181aLJIJ.LJIIJ(first, c181z);
                        break;
                    }
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
                c212583181aLJIILJJIL = c212583181aLJIJ;
            }
        } else {
            c212583181aLJIILJJIL = c212583181aLJIJ.LJIILJJIL(i, k, v, i2 + 5, c181z);
        }
        return LJIILLIIL(c212583181aLJIJ, c212583181aLJIILJJIL, iLJIJI, i3, c181z.b);
    }

    public final C212583181a<K, V> LJIIJJI(int i, K k, V v, int i2, C181Z<K, V> c181z) {
        C212583181a<K, V> c212583181aLJIIJJI;
        int i3 = 1 << ((i >> i2) & 31);
        if (LJII(i3)) {
            int iLJFF = LJFF(i3);
            if (Intrinsics.areEqual(k, this.LIZLLL[iLJFF])) {
                c181z.d = LJJ(iLJFF);
                if (LJJ(iLJFF) == v) {
                    return this;
                }
                if (this.LIZJ == c181z.b) {
                    this.LIZLLL[iLJFF + 1] = v;
                    return this;
                }
                c181z.e++;
                Object[] objArr = this.LIZLLL;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
                objArrCopyOf[iLJFF + 1] = v;
                return new C212583181a<>(this.LIZ, this.LIZIZ, objArrCopyOf, c181z.b);
            }
            c181z.LIZLLL(c181z.size() + 1);
            C181L c181l = c181z.b;
            if (this.LIZJ == c181l) {
                this.LIZLLL = LIZ(iLJFF, i3, i, k, v, i2, c181l);
                this.LIZ ^= i3;
                this.LIZIZ |= i3;
                return this;
            }
            return new C212583181a<>(this.LIZ ^ i3, this.LIZIZ | i3, LIZ(iLJFF, i3, i, k, v, i2, c181l), c181l);
        }
        if (LJIIIIZZ(i3)) {
            int iLJIJI = LJIJI(i3);
            C212583181a<K, V> c212583181aLJIJ = LJIJ(iLJIJI);
            if (i2 == 30) {
                IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, c212583181aLJIJ.LIZLLL.length), 2);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if (step <= 0 ? step >= 0 || last > first : first > last) {
                    c181z.LIZLLL(c181z.size() + 1);
                    c212583181aLJIIJJI = new C212583181a<>(0, 0, C212588181f.LIZ(c212583181aLJIJ.LIZLLL, 0, k, v), c181z.b);
                    break;
                }
                while (!Intrinsics.areEqual(k, c212583181aLJIJ.LIZLLL[first])) {
                    if (first == last) {
                        c181z.LIZLLL(c181z.size() + 1);
                        c212583181aLJIIJJI = new C212583181a<>(0, 0, C212588181f.LIZ(c212583181aLJIJ.LIZLLL, 0, k, v), c181z.b);
                        break;
                    }
                    first += step;
                }
                c181z.d = c212583181aLJIJ.LJJ(first);
                if (c212583181aLJIJ.LIZJ == c181z.b) {
                    c212583181aLJIJ.LIZLLL[first + 1] = v;
                    c212583181aLJIIJJI = c212583181aLJIJ;
                } else {
                    c181z.e++;
                    Object[] objArr2 = c212583181aLJIJ.LIZLLL;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, size)");
                    objArrCopyOf2[first + 1] = v;
                    c212583181aLJIIJJI = new C212583181a<>(0, 0, objArrCopyOf2, c181z.b);
                }
            } else {
                c212583181aLJIIJJI = c212583181aLJIJ.LJIIJJI(i, k, v, i2 + 5, c181z);
            }
            if (c212583181aLJIJ == c212583181aLJIIJJI) {
                return this;
            }
            return LJIIZILJ(iLJIJI, c212583181aLJIIJJI, c181z.b);
        }
        c181z.LIZLLL(c181z.size() + 1);
        C181L c181l2 = c181z.b;
        int iLJFF2 = LJFF(i3);
        if (this.LIZJ == c181l2) {
            this.LIZLLL = C212588181f.LIZ(this.LIZLLL, iLJFF2, k, v);
            this.LIZ |= i3;
            return this;
        }
        return new C212583181a<>(this.LIZ | i3, this.LIZIZ, C212588181f.LIZ(this.LIZLLL, iLJFF2, k, v), c181l2);
    }

    public final Object[] LIZ(int i, int i2, int i3, K k, V v, int i4, C181L c181l) {
        int iHashCode;
        Object obj = this.LIZLLL[i];
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        C212583181a c212583181aLJIIIZ = LJIIIZ(iHashCode, obj, LJJ(i), i3, k, v, i4 + 5, c181l);
        int iLJIJI = LJIJI(i2) + 1;
        Object[] objArr = this.LIZLLL;
        int i5 = iLJIJI - 2;
        Object[] objArr2 = new Object[(objArr.length - 2) + 1];
        ArraysKt.copyInto$default(objArr, objArr2, 0, 0, i, 6, (Object) null);
        ArraysKt.copyInto(objArr, objArr2, i, i + 2, iLJIJI);
        objArr2[i5] = c212583181aLJIIIZ;
        ArraysKt.copyInto(objArr, objArr2, i5 + 1, iLJIJI, objArr.length);
        return objArr2;
    }

    public static C212583181a LJIIIZ(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, C181L c181l) {
        if (i3 > 30) {
            return new C212583181a(0, 0, new Object[]{obj, obj2, obj3, obj4}, c181l);
        }
        int i4 = (i >> i3) & 31;
        int i5 = (i2 >> i3) & 31;
        if (i4 != i5) {
            Object[] objArr = new Object[4];
            if (i4 < i5) {
                objArr[0] = obj;
                objArr[1] = obj2;
                objArr[2] = obj3;
                objArr[3] = obj4;
            } else {
                objArr[0] = obj3;
                objArr[1] = obj4;
                objArr[2] = obj;
                objArr[3] = obj2;
            }
            return new C212583181a((1 << i5) | (1 << i4), 0, objArr, c181l);
        }
        return new C212583181a(0, 1 << i4, new Object[]{LJIIIZ(i, obj, obj2, i2, obj3, obj4, i3 + 5, c181l)}, c181l);
    }
}
