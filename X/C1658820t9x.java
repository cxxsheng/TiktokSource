package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0t9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658820t9x {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static boolean LJFF;
    public static long LJI;

    public static void LIZLLL(long j) {
        LIZIZ = j;
        LIZLLL = System.currentTimeMillis();
    }

    public static String LIZ(Aweme aweme) {
        if (C0LPM.LIZIZ(aweme) && aweme != null && aweme.isStory()) {
            return "story";
        }
        if (C21629519e6.LJJJIL(aweme)) {
            return "caption";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static String LIZIZ(Aweme aweme, C1658270t94 c1658270t94) {
        if (c1658270t94 != null && c1658270t94.LJJIIJ && aweme != null && aweme.isStory()) {
            return "story";
        }
        if (C21629519e6.LJJJIL(aweme)) {
            return "caption";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13, X.C1658270t94 r14, boolean r15, float r16, float r17, java.lang.Boolean r18, java.lang.Boolean r19, java.lang.Boolean r20, java.lang.Boolean r21, java.lang.Boolean r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1658820t9x.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, X.0t94, boolean, float, float, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.String):void");
    }
}
