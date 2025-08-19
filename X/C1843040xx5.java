package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0xx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843040xx5 {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static int LJI;

    public static void LIZ() {
        if (LIZ > 0 && LIZIZ > 0) {
            LIZJ = System.currentTimeMillis();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateTime=");
        sb.append(LIZ);
        sb.append(", firstPageDataLoadStartTime=");
        sb.append(LIZIZ);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public static void LIZIZ() {
        if (LIZ > 0 && LJ > 0) {
            LJFF += System.currentTimeMillis() - LJ;
            LJI++;
            LJ = 0L;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateTime=");
        sb.append(LIZ);
        sb.append(", loadMoreDataStartTime=");
        sb.append(LJ);
        IMLog.i(StringBuilderCache.release(sb));
    }
}
