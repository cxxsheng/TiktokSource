package X;

import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HJ0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJ0 {
    public static final long[] LIZ = new long[256];

    static {
        long j;
        String str = Build.TYPE;
        if (!str.equals("eng")) {
            str.equals("userdebug");
        }
        int i = 0;
        do {
            long j2 = i;
            int i2 = 0;
            do {
                if ((((int) j2) & 1) != 0) {
                    j = -7661587058870466123L;
                } else {
                    j = 0;
                }
                j2 = (j2 >> 1) ^ j;
                i2++;
            } while (i2 < 8);
            LIZ[i] = j2;
            i++;
        } while (i < 256);
    }

    public static int LIZ(int i) {
        if (i > 0 && i <= 1073741824) {
            int i2 = i - 1;
            int i3 = i2 | (i2 >> 16);
            int i4 = i3 | (i3 >> 8);
            int i5 = i4 | (i4 >> 4);
            int i6 = i5 | (i5 >> 2);
            return (i6 | (i6 >> 1)) + 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("n is invalid: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
