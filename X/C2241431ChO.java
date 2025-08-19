package X;

import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;

/* renamed from: X.1ChO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241431ChO {
    public static final int LIZ(C2241141Cgv c2241141Cgv) {
        C2241441ChP c2241441ChP;
        if (c2241141Cgv != null && (c2241441ChP = c2241141Cgv.b) != null) {
            return c2241441ChP.LIZ;
        }
        return -1;
    }

    public static final int LJ(C2241141Cgv c2241141Cgv) {
        C2241441ChP c2241441ChP;
        if (c2241141Cgv != null && (c2241441ChP = c2241141Cgv.b) != null) {
            return c2241441ChP.LIZJ;
        }
        return -1;
    }

    public static final boolean LJFF(C2241141Cgv c2241141Cgv) {
        C2241511ChW c2241511ChW;
        if (c2241141Cgv == null || (c2241511ChW = c2241141Cgv.a) == null || c2241511ChW.LIZ != 3) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(C2241141Cgv c2241141Cgv) {
        C2241511ChW c2241511ChW;
        if (c2241141Cgv == null || (c2241511ChW = c2241141Cgv.a) == null || c2241511ChW.LIZ != 2) {
            return false;
        }
        return true;
    }

    public static final boolean LJII(C2241141Cgv c2241141Cgv) {
        C2241511ChW c2241511ChW;
        if (c2241141Cgv == null || (c2241511ChW = c2241141Cgv.a) == null || c2241511ChW.LIZ != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(C2241141Cgv c2241141Cgv) {
        C2241511ChW c2241511ChW;
        if (c2241141Cgv == null || (c2241511ChW = c2241141Cgv.a) == null || c2241511ChW.LIZ != 4) {
            return false;
        }
        return true;
    }

    public static final String LIZIZ(C2241141Cgv c2241141Cgv) {
        C2241511ChW c2241511ChW;
        INoticeMobParams iNoticeMobParams;
        String enterFrom;
        if (c2241141Cgv == null || (c2241511ChW = c2241141Cgv.a) == null || (iNoticeMobParams = c2241511ChW.LJII) == null || (enterFrom = iNoticeMobParams.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    public static final INoticeMobParams LIZJ(C2241141Cgv c2241141Cgv) {
        C2241511ChW c2241511ChW;
        INoticeMobParams iNoticeMobParams;
        if (c2241141Cgv == null || (c2241511ChW = c2241141Cgv.a) == null || (iNoticeMobParams = c2241511ChW.LJII) == null) {
            NoticeMobParams.Companion.getClass();
            return new NoticeMobParams();
        }
        return iNoticeMobParams;
    }

    public static final String LIZLLL(C2241141Cgv c2241141Cgv) {
        C2241511ChW c2241511ChW;
        INoticeMobParams iNoticeMobParams;
        String previousPage;
        if (c2241141Cgv == null || (c2241511ChW = c2241141Cgv.a) == null || (iNoticeMobParams = c2241511ChW.LJII) == null || (previousPage = iNoticeMobParams.getPreviousPage()) == null) {
            return "";
        }
        return previousPage;
    }
}
