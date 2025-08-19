package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0m9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389510m9a {
    public static final String LIZ(C1389520m9b c1389520m9b, Aweme aweme, boolean z) {
        String strLIZLLL;
        if (z) {
            strLIZLLL = c1389520m9b.LIZIZ();
            if ((strLIZLLL == null || c1389520m9b.LIZIZ().length() <= 0) && (strLIZLLL = c1389520m9b.LIZLLL()) == null) {
                return "";
            }
        } else if (aweme != null && aweme.getAwemeType() == 122) {
            strLIZLLL = c1389520m9b.LJ();
            if (strLIZLLL == null && (strLIZLLL = c1389520m9b.LIZLLL()) == null) {
                return "";
            }
        } else {
            strLIZLLL = c1389520m9b.LIZLLL();
            if (strLIZLLL == null) {
                return "";
            }
        }
        return strLIZLLL;
    }
}
