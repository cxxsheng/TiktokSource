package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Set;

/* renamed from: X.0u67, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694880u67 {
    public static final boolean LIZ(Aweme aweme) {
        if (LIZIZ(aweme.seriesInfo) && C1693080u3D.LIZLLL(aweme) && C1693080u3D.LJIIIZ(aweme)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(SeriesStructV2 seriesStructV2) {
        if (seriesStructV2 == null) {
            return false;
        }
        Set<String> set = C1695870u7i.LIZ;
        String str = seriesStructV2.seriesId;
        if (str == null || str.length() <= 0 || !C1694940u6D.LIZLLL(seriesStructV2)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(Aweme aweme) {
        if (aweme == null || !LIZIZ(aweme.seriesInfo) || !C1693090u3E.LJIIIIZZ(aweme) || !C1693090u3E.LJIIJ(aweme)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(Aweme aweme) {
        if (LIZIZ(aweme.seriesInfo) && C1693090u3E.LJIIIIZZ(aweme) && !C1693090u3E.LJIIJ(aweme)) {
            return true;
        }
        return false;
    }
}
