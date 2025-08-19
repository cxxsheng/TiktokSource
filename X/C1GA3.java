package X;

import Y.AComparatorS99S0000000_50;
import android.graphics.Color;
import androidx.core.graphics.ColorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* renamed from: X.1GA3, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GA3 {
    public static final AComparatorS99S0000000_50 LJFF = new AComparatorS99S0000000_50(5);
    public final int[] LIZ;
    public final int[] LIZIZ;
    public final List<C2331971G9w> LIZJ;
    public final InterfaceC20655015lJ[] LIZLLL;
    public final float[] LJ = new float[3];

    public static int LIZIZ(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public C1GA3(int[] iArr, int i, InterfaceC20655015lJ[] interfaceC20655015lJArr) {
        int i2;
        C1GA4 c1ga4;
        int i3;
        int iMin;
        this.LIZLLL = interfaceC20655015lJArr;
        int[] iArr2 = new int[32768];
        this.LIZIZ = iArr2;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (((i5 >> 24) & 255) == 255) {
                int iLIZIZ = LIZIZ(Color.blue(i5), 8, 5) | (LIZIZ(Color.red(i5), 8, 5) << 10) | (LIZIZ(Color.green(i5), 8, 5) << 5);
                iArr[i4] = iLIZIZ;
                iArr2[iLIZIZ] = iArr2[iLIZIZ] + 1;
            }
        }
        int i6 = 0;
        int i7 = 0;
        do {
            if (iArr2[i6] > 0) {
                ColorUtils.colorToHSL(Color.rgb(LIZIZ((i6 >> 10) & 31, 5, 8), LIZIZ((i6 >> 5) & 31, 5, 8), LIZIZ(i6 & 31, 5, 8)), this.LJ);
                float[] fArr = this.LJ;
                InterfaceC20655015lJ[] interfaceC20655015lJArr2 = this.LIZLLL;
                if (interfaceC20655015lJArr2 != null && interfaceC20655015lJArr2.length > 0) {
                    int length = interfaceC20655015lJArr2.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length) {
                            break;
                        }
                        if (!this.LIZLLL[i8].LIZ(fArr)) {
                            iArr2[i6] = 0;
                            break;
                        }
                        i8++;
                    }
                }
            }
            i7 = iArr2[i6] > 0 ? i7 + 1 : i7;
            i6++;
        } while (i6 < 32768);
        int[] iArr3 = new int[i7];
        this.LIZ = iArr3;
        int i9 = 0;
        int i10 = 0;
        do {
            if (iArr2[i9] > 0) {
                iArr3[i10] = i9;
                i10++;
            }
            i9++;
        } while (i9 < 32768);
        if (i7 <= i) {
            this.LIZJ = new ArrayList();
            for (int i11 = 0; i11 < i7; i11++) {
                int i12 = iArr3[i11];
                ((ArrayList) this.LIZJ).add(new C2331971G9w(Color.rgb(LIZIZ((i12 >> 10) & 31, 5, 8), LIZIZ((i12 >> 5) & 31, 5, 8), LIZIZ(i12 & 31, 5, 8)), iArr2[i12]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, LJFF);
        priorityQueue.offer(new C1GA4(this, 0, this.LIZ.length - 1));
        while (priorityQueue.size() < i && (c1ga4 = (C1GA4) priorityQueue.poll()) != null) {
            int i13 = c1ga4.LIZIZ;
            int i14 = c1ga4.LIZ;
            if ((i13 + 1) - i14 <= 1) {
                break;
            }
            if ((i13 + 1) - i14 > 1) {
                int i15 = c1ga4.LJ - c1ga4.LIZLLL;
                int i16 = c1ga4.LJI - c1ga4.LJFF;
                int i17 = c1ga4.LJIIIIZZ - c1ga4.LJII;
                if (i15 >= i16 && i15 >= i17) {
                    i3 = -3;
                } else if (i16 >= i15 && i16 >= i17) {
                    i3 = -2;
                } else {
                    i3 = -1;
                }
                C1GA3 c1ga3 = c1ga4.LJIIIZ;
                int[] iArr4 = c1ga3.LIZ;
                int[] iArr5 = c1ga3.LIZIZ;
                LIZ(i3, i14, i13, iArr4);
                Arrays.sort(iArr4, c1ga4.LIZ, c1ga4.LIZIZ + 1);
                LIZ(i3, c1ga4.LIZ, c1ga4.LIZIZ, iArr4);
                int i18 = c1ga4.LIZJ / 2;
                int i19 = c1ga4.LIZ;
                int i20 = 0;
                while (true) {
                    int i21 = c1ga4.LIZIZ;
                    if (i19 <= i21) {
                        i20 += iArr5[iArr4[i19]];
                        if (i20 >= i18) {
                            iMin = Math.min(i21 - 1, i19);
                            break;
                        }
                        i19++;
                    } else {
                        iMin = c1ga4.LIZ;
                        break;
                    }
                }
                C1GA4 c1ga42 = new C1GA4(c1ga4.LJIIIZ, iMin + 1, c1ga4.LIZIZ);
                c1ga4.LIZIZ = iMin;
                c1ga4.LIZ();
                priorityQueue.offer(c1ga42);
                priorityQueue.offer(c1ga4);
            } else {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            C1GA4 c1ga43 = (C1GA4) it.next();
            C1GA3 c1ga32 = c1ga43.LJIIIZ;
            int[] iArr6 = c1ga32.LIZ;
            int[] iArr7 = c1ga32.LIZIZ;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            for (int i26 = c1ga43.LIZ; i26 <= c1ga43.LIZIZ; i26++) {
                int i27 = iArr6[i26];
                int i28 = iArr7[i27];
                i23 += i28;
                i22 += ((i27 >> 10) & 31) * i28;
                i24 += ((i27 >> 5) & 31) * i28;
                i25 += i28 * (i27 & 31);
            }
            float f = i23;
            C2331971G9w c2331971G9w = new C2331971G9w(Color.rgb(LIZIZ(Math.round(i22 / f), 5, 8), LIZIZ(Math.round(i24 / f), 5, 8), LIZIZ(Math.round(i25 / f), 5, 8)), i23);
            float[] fArrLIZIZ = c2331971G9w.LIZIZ();
            InterfaceC20655015lJ[] interfaceC20655015lJArr3 = this.LIZLLL;
            if (interfaceC20655015lJArr3 != null && interfaceC20655015lJArr3.length > 0) {
                int length2 = interfaceC20655015lJArr3.length;
                while (i2 < length2) {
                    i2 = this.LIZLLL[i2].LIZ(fArrLIZIZ) ? i2 + 1 : 0;
                }
            }
            arrayList.add(c2331971G9w);
        }
        this.LIZJ = arrayList;
    }

    public static void LIZ(int i, int i2, int i3, int[] iArr) {
        if (i != -2) {
            if (i != -1) {
                return;
            }
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = ((i4 >> 10) & 31) | ((i4 & 31) << 10) | (((i4 >> 5) & 31) << 5);
                i2++;
            }
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = (i5 & 31) | (((i5 >> 5) & 31) << 10) | (((i5 >> 10) & 31) << 5);
            i2++;
        }
    }
}
