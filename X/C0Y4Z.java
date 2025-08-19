package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;

/* renamed from: X.0Y4Z, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y4Z {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme != null) {
            C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
            if (c1697760uAl.LJIILIIL(aweme)) {
                return aweme.isPaidSeries();
            }
            return c1697760uAl.LJIILLIIL(aweme);
        }
        return false;
    }

    public static boolean LJ(Aweme aweme) {
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if (c1697760uAl.LJI(aweme) && !c1697760uAl.LJIILIIL(aweme) && c1697760uAl.LJIIZILJ(aweme) && !c1697760uAl.LJIILLIIL(aweme)) {
            return true;
        }
        return false;
    }

    public static int LJFF(Aweme aweme) {
        if (LIZJ(aweme)) {
            if (LIZIZ(aweme)) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public static boolean LIZJ(Aweme aweme) {
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if (c1697760uAl.LJIILIIL(aweme)) {
            if (c1697760uAl.LJIILIIL(aweme) && aweme != null && Integer.valueOf(aweme.getSeriesPaidStatus()) != null && aweme.getSeriesPaidStatus() > 0 && aweme.getSeriesPaidStatus() < 3) {
                return true;
            }
            return false;
        }
        return c1697760uAl.LJIIZILJ(aweme);
    }

    public static boolean LIZLLL(Aweme aweme) {
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if (c1697760uAl.LJIILIIL(aweme)) {
            if (aweme != null && Integer.valueOf(aweme.getSeriesPaidStatus()) != null && aweme.getSeriesPaidStatus() == 1) {
                return true;
            }
            return false;
        }
        if (SearchPaymentSegmentDistribute.LIZIZ()) {
            if (c1697760uAl.LJIIZILJ(aweme) && !c1697760uAl.LJI(aweme) && !c1697760uAl.LJIILLIIL(aweme)) {
                return true;
            }
            return false;
        }
        if (c1697760uAl.LJIIZILJ(aweme) && !c1697760uAl.LJIILLIIL(aweme)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Y4Z.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
