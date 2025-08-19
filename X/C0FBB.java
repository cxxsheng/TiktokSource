package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;

/* renamed from: X.0FBB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FBB implements Comparable<C0FBB> {
    public static final C0FBI a = new Object() { // from class: X.0FBI
    };
    public static final float b;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0FBI] */
    static {
        LIZIZ(1.0f);
        LIZIZ(-1.0f);
        b = Float.intBitsToFloat(1056964608);
    }

    public static final float LIZJ(short s) {
        int i;
        int i2;
        int i3 = s & 65535;
        int i4 = 32768 & i3;
        int i5 = (i3 >>> 10) & 31;
        int i6 = i3 & 1023;
        if (i5 == 0) {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - b;
                if (i4 != 0) {
                    return -fIntBitsToFloat;
                }
                return fIntBitsToFloat;
            }
            i2 = 0;
            i = 0;
        } else {
            i = i6 << 13;
            if (i5 == 31) {
                i2 = 255;
                if (i != 0) {
                    i |= 4194304;
                }
            } else {
                i2 = (i5 - 15) + NitaOptAB.OPEN_ALL;
            }
        }
        return Float.intBitsToFloat((i2 << 23) | (i4 << 16) | i);
    }

    public static short LIZIZ(float f) {
        int i;
        a.getClass();
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        int i2 = iFloatToRawIntBits >>> 31;
        int i3 = (iFloatToRawIntBits >>> 23) & 255;
        int i4 = iFloatToRawIntBits & 8388607;
        int i5 = 31;
        int i6 = 0;
        if (i3 == 255) {
            if (i4 != 0) {
                i6 = 512;
            }
        } else {
            int i7 = (i3 - 127) + 15;
            if (i7 >= 31) {
                i5 = 49;
            } else if (i7 <= 0) {
                if (i7 >= -10) {
                    int i8 = (i4 | 8388608) >> (1 - i7);
                    if ((i8 & 4096) != 0) {
                        i8 += 8192;
                    }
                    i6 = i8 >> 13;
                    i5 = 0;
                } else {
                    i5 = 0;
                }
            } else {
                i6 = i4 >> 13;
                if ((i4 & 4096) != 0) {
                    i = (((i7 << 10) | i6) + 1) | (i2 << 15);
                    return (short) i;
                }
                i5 = i7;
            }
        }
        i = (i2 << 15) | (i5 << 10) | i6;
        return (short) i;
    }
}
