package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13an, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20080213an {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;

    public static String LIZ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("00");
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        if (i < 100) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(i);
            return StringBuilderCache.release(sb2);
        }
        return String.valueOf(i);
    }
}
