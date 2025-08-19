package com.alibaba.fastjson.util;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.Array;
import java.math.BigInteger;

/* loaded from: classes41.dex */
public final class RyuDouble {
    public static final int[][] POW5_INV_SPLIT;
    public static final int[][] POW5_SPLIT;

    static {
        int i;
        Class cls = Integer.TYPE;
        POW5_SPLIT = (int[][]) Array.newInstance((Class<?>) cls, 326, 4);
        POW5_INV_SPLIT = (int[][]) Array.newInstance((Class<?>) cls, 291, 4);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger.shiftLeft(31).subtract(bigInteger);
        BigInteger bigIntegerSubtract2 = bigInteger.shiftLeft(31).subtract(bigInteger);
        int i2 = 0;
        do {
            BigInteger bigIntegerPow = BigInteger.valueOf(5L).pow(i2);
            int iBitLength = bigIntegerPow.bitLength();
            if (i2 == 0) {
                i = 1;
            } else {
                i = (int) ((((i2 * 23219280) + 10000000) - 1) / 10000000);
            }
            if (i == iBitLength) {
                if (i2 < POW5_SPLIT.length) {
                    int i3 = 0;
                    do {
                        POW5_SPLIT[i2][i3] = bigIntegerPow.shiftRight((iBitLength - 121) + ((3 - i3) * 31)).and(bigIntegerSubtract).intValue();
                        i3++;
                    } while (i3 < 4);
                }
                if (i2 < POW5_INV_SPLIT.length) {
                    int i4 = iBitLength + BuildConfig.VERSION_CODE;
                    BigInteger bigInteger2 = BigInteger.ONE;
                    BigInteger bigIntegerAdd = bigInteger2.shiftLeft(i4).divide(bigIntegerPow).add(bigInteger2);
                    int i5 = 0;
                    while (true) {
                        POW5_INV_SPLIT[i2][i5] = bigIntegerAdd.shiftRight(93).intValue();
                        while (true) {
                            i5++;
                            if (i5 >= 4) {
                                break;
                            } else if (i5 != 0) {
                                POW5_INV_SPLIT[i2][i5] = bigIntegerAdd.shiftRight((3 - i5) * 31).and(bigIntegerSubtract2).intValue();
                            }
                        }
                    }
                }
                i2++;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iBitLength);
                sb.append(" != ");
                sb.append(i);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        } while (i2 < 326);
    }

    public static String toString(double d) {
        char[] cArr = new char[24];
        return new String(cArr, 0, toString(d, cArr, 0));
    }

    public static int toString(double d, char[] cArr, int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        long j;
        long j2;
        int iMax;
        boolean z3;
        boolean z4;
        long j3;
        int i5;
        boolean z5;
        int i6;
        int i7;
        long j4;
        boolean z6;
        boolean z7;
        boolean z8;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (Double.isNaN(d)) {
            int i17 = i + 1;
            cArr[i] = 'N';
            int i18 = i17 + 1;
            cArr[i17] = 'a';
            i16 = i18 + 1;
            cArr[i18] = 'N';
        } else {
            if (d == Double.POSITIVE_INFINITY) {
                int i19 = i + 1;
                cArr[i] = 'I';
                int i20 = i19 + 1;
                cArr[i19] = 'n';
                int i21 = i20 + 1;
                cArr[i20] = 'f';
                int i22 = i21 + 1;
                cArr[i21] = 'i';
                int i23 = i22 + 1;
                cArr[i22] = 'n';
                int i24 = i23 + 1;
                cArr[i23] = 'i';
                int i25 = i24 + 1;
                cArr[i24] = 't';
                i15 = i25 + 1;
                cArr[i25] = 'y';
            } else if (d == Double.NEGATIVE_INFINITY) {
                int i26 = i + 1;
                cArr[i] = '-';
                int i27 = i26 + 1;
                cArr[i26] = 'I';
                int i28 = i27 + 1;
                cArr[i27] = 'n';
                int i29 = i28 + 1;
                cArr[i28] = 'f';
                int i30 = i29 + 1;
                cArr[i29] = 'i';
                int i31 = i30 + 1;
                cArr[i30] = 'n';
                int i32 = i31 + 1;
                cArr[i31] = 'i';
                int i33 = i32 + 1;
                cArr[i32] = 't';
                i16 = i33 + 1;
                cArr[i33] = 'y';
            } else {
                long jDoubleToLongBits = Double.doubleToLongBits(d);
                if (jDoubleToLongBits == 0) {
                    int i34 = i + 1;
                    cArr[i] = '0';
                    int i35 = i34 + 1;
                    cArr[i34] = '.';
                    i16 = i35 + 1;
                    cArr[i35] = '0';
                } else if (jDoubleToLongBits == Long.MIN_VALUE) {
                    int i36 = i + 1;
                    cArr[i] = '-';
                    int i37 = i36 + 1;
                    cArr[i36] = '0';
                    int i38 = i37 + 1;
                    cArr[i37] = '.';
                    i15 = i38 + 1;
                    cArr[i38] = '0';
                } else {
                    int i39 = (int) ((jDoubleToLongBits >>> 52) & 2047);
                    long j5 = jDoubleToLongBits & 4503599627370495L;
                    if (i39 == 0) {
                        i2 = -1074;
                    } else {
                        i2 = (i39 - 1023) - 52;
                        j5 |= 4503599627370496L;
                    }
                    if (jDoubleToLongBits < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((j5 & 1) == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j6 = 4 * j5;
                    long j7 = j6 + 2;
                    if (j5 == 4503599627370496L && i39 > 1) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    long j8 = (j6 - 1) - i3;
                    int i40 = i2 - 2;
                    if (i40 >= 0) {
                        iMax = Math.max(0, ((int) ((i40 * 3010299) / 10000000)) - 1);
                        if (iMax == 0) {
                            i11 = 1;
                        } else {
                            i11 = (int) ((((iMax * 23219280) + 10000000) - 1) / 10000000);
                        }
                        int i41 = ((((-i40) + iMax) + ((i11 + 122) - 1)) - 93) - 21;
                        if (i41 >= 0) {
                            int[] iArr = POW5_INV_SPLIT[iMax];
                            long j9 = j6 >>> 31;
                            long j10 = j6 & 2147483647L;
                            int i42 = iArr[0];
                            long j11 = i42 * j9;
                            int i43 = iArr[1];
                            int i44 = iArr[2];
                            int i45 = iArr[3];
                            j = ((((((((((((j10 * i45) >>> 31) + (i44 * j10)) + (j9 * i45)) >>> 31) + (i43 * j10)) + (i44 * j9)) >>> 31) + (i42 * j10)) + (i43 * j9)) >>> 21) + (j11 << 10)) >>> i41;
                            long j12 = j7 >>> 31;
                            long j13 = j7 & 2147483647L;
                            long j14 = i42 * j12;
                            j2 = ((((((((((((j13 * i45) >>> 31) + (i44 * j13)) + (j12 * i45)) >>> 31) + (i43 * j13)) + (i44 * j12)) >>> 31) + (i42 * j13)) + (i43 * j12)) >>> 21) + (j14 << 10)) >>> i41;
                            long j15 = j8 >>> 31;
                            long j16 = j8 & 2147483647L;
                            long j17 = i42 * j15;
                            j3 = ((((((((((((j16 * i45) >>> 31) + (i44 * j16)) + (j15 * i45)) >>> 31) + (i43 * j16)) + (i44 * j15)) >>> 31) + (i42 * j16)) + (i43 * j15)) >>> 21) + (j17 << 10)) >>> i41;
                            if (iMax <= 21) {
                                if (j6 % 5 == 0) {
                                    if (j6 % 25 != 0) {
                                        i14 = 1;
                                    } else if (j6 % 125 != 0) {
                                        i14 = 2;
                                    } else if (j6 % 625 != 0) {
                                        i14 = 3;
                                    } else {
                                        long j18 = j6 / 625;
                                        i14 = 4;
                                        while (j18 > 0 && j18 % 5 == 0) {
                                            j18 /= 5;
                                            i14++;
                                        }
                                    }
                                    if (i14 >= iMax) {
                                        z3 = true;
                                    }
                                    z4 = false;
                                } else if (z2) {
                                    if (j8 % 5 != 0) {
                                        i13 = 0;
                                    } else if (j8 % 25 != 0) {
                                        i13 = 1;
                                    } else if (j8 % 125 != 0) {
                                        i13 = 2;
                                    } else if (j8 % 625 != 0) {
                                        i13 = 3;
                                    } else {
                                        long j19 = j8 / 625;
                                        i13 = 4;
                                        while (j19 > 0 && j19 % 5 == 0) {
                                            j19 /= 5;
                                            i13++;
                                        }
                                    }
                                    if (i13 >= iMax) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    z3 = false;
                                } else {
                                    if (j7 % 5 != 0) {
                                        i12 = 0;
                                    } else if (j7 % 25 != 0) {
                                        i12 = 1;
                                    } else if (j7 % 125 != 0) {
                                        i12 = 2;
                                    } else if (j7 % 625 != 0) {
                                        i12 = 3;
                                    } else {
                                        long j20 = j7 / 625;
                                        i12 = 4;
                                        while (j20 > 0 && j20 % 5 == 0) {
                                            j20 /= 5;
                                            i12++;
                                        }
                                    }
                                    if (i12 >= iMax) {
                                        j2--;
                                    }
                                }
                                z3 = false;
                                z4 = false;
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("");
                            sb.append(i41);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    } else {
                        int i46 = -i40;
                        int iMax2 = Math.max(0, ((int) ((i46 * 6989700) / 10000000)) - 1);
                        int i47 = i46 - iMax2;
                        if (i47 == 0) {
                            i4 = 1;
                        } else {
                            i4 = (int) ((((i47 * 23219280) + 10000000) - 1) / 10000000);
                        }
                        int i48 = ((iMax2 - (i4 - 121)) - 93) - 21;
                        if (i48 >= 0) {
                            int[] iArr2 = POW5_SPLIT[i47];
                            long j21 = j6 >>> 31;
                            long j22 = j6 & 2147483647L;
                            int i49 = iArr2[0];
                            long j23 = i49 * j21;
                            int i50 = iArr2[1];
                            int i51 = iArr2[2];
                            int i52 = iArr2[3];
                            j = ((((((((((((j22 * i52) >>> 31) + (i51 * j22)) + (j21 * i52)) >>> 31) + (i50 * j22)) + (i51 * j21)) >>> 31) + (i49 * j22)) + (i50 * j21)) >>> 21) + (j23 << 10)) >>> i48;
                            long j24 = j7 >>> 31;
                            long j25 = j7 & 2147483647L;
                            long j26 = i49 * j24;
                            long j27 = ((((((((((((j25 * i52) >>> 31) + (i51 * j25)) + (j24 * i52)) >>> 31) + (i50 * j25)) + (i51 * j24)) >>> 31) + (i49 * j25)) + (i50 * j24)) >>> 21) + (j26 << 10)) >>> i48;
                            long j28 = j8 >>> 31;
                            long j29 = j8 & 2147483647L;
                            long j30 = i49 * j28;
                            j2 = j27;
                            long j31 = ((((((((((((j29 * i52) >>> 31) + (i51 * j29)) + (j28 * i52)) >>> 31) + (i50 * j29)) + (i51 * j28)) >>> 31) + (i49 * j29)) + (i50 * j28)) >>> 21) + (j30 << 10)) >>> i48;
                            iMax = iMax2 + i40;
                            z3 = true;
                            if (iMax2 <= 1) {
                                if (z2) {
                                    if (i3 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    j3 = j31;
                                } else {
                                    j2--;
                                }
                            } else if (iMax2 < 63 && (j6 & ((1 << (iMax2 - 1)) - 1)) == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = false;
                            j3 = j31;
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append(i48);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                        }
                    }
                    if (j2 >= 1000000000000000000L) {
                        i5 = 19;
                    } else if (j2 >= 100000000000000000L) {
                        i5 = 18;
                    } else if (j2 >= 10000000000000000L) {
                        i5 = 17;
                    } else if (j2 >= 1000000000000000L) {
                        i5 = 16;
                    } else if (j2 >= 100000000000000L) {
                        i5 = 15;
                    } else if (j2 >= 10000000000000L) {
                        i5 = 14;
                    } else if (j2 >= 1000000000000L) {
                        i5 = 13;
                    } else if (j2 >= 100000000000L) {
                        i5 = 12;
                    } else if (j2 >= 10000000000L) {
                        i5 = 11;
                    } else if (j2 >= 1000000000) {
                        i5 = 10;
                    } else if (j2 >= 100000000) {
                        i5 = 9;
                    } else if (j2 >= 10000000) {
                        i5 = 8;
                    } else if (j2 >= 1000000) {
                        i5 = 7;
                    } else if (j2 >= 100000) {
                        i5 = 6;
                    } else if (j2 >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        i5 = 5;
                    } else if (j2 >= 1000) {
                        i5 = 4;
                    } else if (j2 >= 100) {
                        i5 = 3;
                    } else if (j2 >= 10) {
                        i5 = 2;
                    } else {
                        i5 = 1;
                    }
                    int i53 = (iMax + i5) - 1;
                    if (i53 >= -3 && i53 < 7) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (!z4 && !z3) {
                        i6 = 0;
                        int i54 = 0;
                        while (true) {
                            long j32 = j2 / 10;
                            long j33 = j3 / 10;
                            if (j32 <= j33 || (j2 < 100 && z5)) {
                                break;
                            }
                            i54 = (int) (j % 10);
                            j /= 10;
                            i6++;
                            j2 = j32;
                            j3 = j33;
                        }
                        if (j != j3 && i54 < 5) {
                            i10 = 0;
                        } else {
                            i10 = 1;
                        }
                        j4 = j + i10;
                    } else {
                        int i55 = 0;
                        i6 = 0;
                        while (true) {
                            long j34 = j2 / 10;
                            long j35 = j3 / 10;
                            if (j34 <= j35 || (j2 < 100 && z5)) {
                                break;
                            }
                            if (j3 % 10 == 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z4 &= z7;
                            if (i55 == 0) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            z3 &= z8;
                            i55 = (int) (j % 10);
                            j /= 10;
                            i6++;
                            j2 = j34;
                            j3 = j35;
                        }
                        if (z4 && z2) {
                            while (j3 % 10 == 0 && (j2 >= 100 || !z5)) {
                                if (i55 == 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                z3 &= z6;
                                i55 = (int) (j % 10);
                                j2 /= 10;
                                j /= 10;
                                j3 /= 10;
                                i6++;
                            }
                        }
                        if (z3 && i55 == 5 && j % 2 == 0) {
                            i55 = 4;
                        }
                        if ((j != j3 || (z4 && z2)) && i55 < 5) {
                            i7 = 0;
                        } else {
                            i7 = 1;
                        }
                        j4 = j + i7;
                    }
                    int i56 = i5 - i6;
                    if (z) {
                        i8 = i + 1;
                        cArr[i] = '-';
                    } else {
                        i8 = i;
                    }
                    if (z5) {
                        for (int i57 = 0; i57 < i56 - 1; i57++) {
                            int i58 = (int) (j4 % 10);
                            j4 /= 10;
                            cArr[(i8 + i56) - i57] = (char) (i58 + 48);
                        }
                        cArr[i8] = (char) ((j4 % 10) + 48);
                        cArr[i8 + 1] = '.';
                        int i59 = i8 + i56 + 1;
                        if (i56 == 1) {
                            cArr[i59] = '0';
                            i59++;
                        }
                        int i60 = i59 + 1;
                        cArr[i59] = 'E';
                        if (i53 < 0) {
                            cArr[i60] = '-';
                            i53 = -i53;
                            i60++;
                        }
                        if (i53 >= 100) {
                            int i61 = i60 + 1;
                            cArr[i60] = (char) ((i53 / 100) + 48);
                            i53 %= 100;
                            i60 = i61 + 1;
                            cArr[i61] = (char) ((i53 / 10) + 48);
                        } else if (i53 >= 10) {
                            cArr[i60] = (char) ((i53 / 10) + 48);
                            i60++;
                        }
                        cArr[i60] = (char) ((i53 % 10) + 48);
                        return (i60 + 1) - i;
                    }
                    if (i53 < 0) {
                        int i62 = i8 + 1;
                        cArr[i8] = '0';
                        int i63 = i62 + 1;
                        cArr[i62] = '.';
                        int i64 = -1;
                        while (i64 > i53) {
                            cArr[i63] = '0';
                            i64--;
                            i63++;
                        }
                        i9 = i63;
                        for (int i65 = 0; i65 < i56; i65++) {
                            cArr[((i63 + i56) - i65) - 1] = (char) ((j4 % 10) + 48);
                            j4 /= 10;
                            i9++;
                        }
                    } else {
                        int i66 = i53 + 1;
                        if (i66 >= i56) {
                            for (int i67 = 0; i67 < i56; i67++) {
                                cArr[((i8 + i56) - i67) - 1] = (char) ((j4 % 10) + 48);
                                j4 /= 10;
                            }
                            int i68 = i8 + i56;
                            while (i56 < i66) {
                                cArr[i68] = '0';
                                i56++;
                                i68++;
                            }
                            int i69 = i68 + 1;
                            cArr[i68] = '.';
                            i9 = i69 + 1;
                            cArr[i69] = '0';
                        } else {
                            int i70 = i8 + 1;
                            for (int i71 = 0; i71 < i56; i71++) {
                                if ((i56 - i71) - 1 == i53) {
                                    cArr[((i70 + i56) - i71) - 1] = '.';
                                    i70--;
                                }
                                cArr[((i70 + i56) - i71) - 1] = (char) ((j4 % 10) + 48);
                                j4 /= 10;
                            }
                            i9 = i8 + i56 + 1;
                        }
                    }
                    return i9 - i;
                }
            }
            return i15 - i;
        }
        return i16 - i;
    }
}
