package X;

import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0jcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292070jcQ {
    public static final byte[] LIZ = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90};

    public static String LIZIZ() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        Intrinsics.checkNotNullExpressionValue(threadLocalRandomCurrent, "{\n            ThreadLoca…andom.current()\n        }");
        long jNextLong = threadLocalRandomCurrent.nextLong();
        long jNextLong2 = threadLocalRandomCurrent.nextLong();
        byte[] bArr = new byte[32];
        LIZ(20, jNextLong, bArr, 12);
        LIZ(16, jNextLong >>> 48, bArr, 4);
        LIZ(12, jNextLong2, bArr, 4);
        LIZ(8, jNextLong2 >>> 16, bArr, 4);
        LIZ(0, jNextLong2 >>> 32, bArr, 8);
        return new String(bArr, Charsets.UTF_8);
    }

    public static void LIZ(int i, long j, byte[] bArr, int i2) {
        int i3 = i2 + i;
        do {
            i3--;
            bArr[i3] = LIZ[((int) j) & 15];
            j >>>= 4;
        } while (i3 > i);
    }
}
