package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FH1, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FH1 {
    public static final int LIZ(C0FH0 c0fh0, C0EZT c0ezt) {
        int iLJJLIIIJL;
        C0FH0 c0fh0LJJJZ = c0fh0.LJJJZ();
        if (c0fh0LJJJZ != null) {
            if (c0fh0.LJJLIIIIJ().LIZLLL().containsKey(c0ezt)) {
                Integer num = c0fh0.LJJLIIIIJ().LIZLLL().get(c0ezt);
                if (num == null) {
                    return Integer.MIN_VALUE;
                }
                return num.intValue();
            }
            int iLJJJLZIJ = c0fh0LJJJZ.LJJJLZIJ(c0ezt);
            if (iLJJJLZIJ == Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            c0fh0LJJJZ.f = true;
            c0fh0.g = true;
            c0fh0.LJJLJ();
            c0fh0LJJJZ.f = false;
            c0fh0.g = false;
            if (c0ezt instanceof C0EZS) {
                iLJJLIIIJL = C387380F0r.LIZJ(c0fh0LJJJZ.LJJLIIIJL());
            } else {
                iLJJLIIIJL = (int) (c0fh0LJJJZ.LJJLIIIJL() >> 32);
            }
            return iLJJJLZIJ + iLJJLIIIJL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Child of ");
        sb.append(c0fh0);
        sb.append(" cannot be null when calculating alignment line");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
