package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0LHK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LHK {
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
        String strRelease = "";
        if (i <= 0) {
            return "";
        }
        int i2 = i / 1000;
        int i3 = i2 / 3600;
        int i4 = i2 - (i3 * 3600);
        int i5 = i4 / 60;
        int i6 = i4 - (i5 * 60);
        if (i6 <= 0) {
            i6 = 1;
        }
        if (i3 > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(LIZ(i3));
            sb.append(':');
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(LIZ(i5));
        sb2.append(':');
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(LIZ(i6));
        return StringBuilderCache.release(sb3);
    }
}
