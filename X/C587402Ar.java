package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.02Ar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C587402Ar {
    public static String LIZ(long j) {
        if (j >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(j);
            String strRelease = StringBuilderCache.release(sb);
            int length = 9 - strRelease.length();
            if (length >= 0) {
                if (length == 0) {
                    return strRelease;
                }
                StringBuilder sb2 = new StringBuilder();
                int i = 0;
                do {
                    sb2.append('0');
                    i++;
                } while (i < length);
                sb2.append(strRelease);
                return sb2.toString();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("len is ");
            sb3.append(9);
            sb3.append(", but val len is");
            sb3.append(strRelease.length());
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
        throw new IllegalArgumentException("val can not < 0");
    }
}
