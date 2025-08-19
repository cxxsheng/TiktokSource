package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0UTN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTN {
    public static String LIZ(int i) {
        if (i > 9) {
            return String.valueOf(i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('0');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(int i) {
        if (i <= 0) {
            return "00:00";
        }
        int i2 = i / 3600;
        int i3 = i - (i2 * 3600);
        int i4 = i3 / 60;
        int i5 = i3 - (i4 * 60);
        if (i5 <= 0) {
            i5 = 1;
        }
        String strRelease = "";
        if (i2 > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(LIZ(i2));
            sb.append(':');
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(LIZ(i4));
        sb2.append(':');
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(LIZ(i5));
        return StringBuilderCache.release(sb3);
    }
}
