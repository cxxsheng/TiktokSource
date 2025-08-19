package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.0clx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028900clx {
    public static final C1028900clx LIZ = new C1028900clx();

    public static boolean LIZ(Aweme aweme) {
        C1029530cmy c1029530cmy;
        List<C1029800cnP> listLIZLLL;
        if (aweme == null) {
            return false;
        }
        Object obj = aweme.mallVideoLiveCardData;
        if (!(obj instanceof C1029530cmy) || (c1029530cmy = (C1029530cmy) obj) == null || (listLIZLLL = c1029530cmy.LIZLLL()) == null || !(!listLIZLLL.isEmpty())) {
            return false;
        }
        return true;
    }
}
