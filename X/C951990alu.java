package X;

import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.List;

/* renamed from: X.0alu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951990alu {
    public static Aweme LIZ(String str, List list) {
        Aweme aweme;
        if (list == null || list.size() < 3) {
            return null;
        }
        Aweme aweme2 = (Aweme) list.get(0);
        if (!CommonAdDataBaseUtils.LJJJ(aweme2) || (aweme = (Aweme) list.get(1)) == null || !aweme.isAd()) {
            return null;
        }
        list.remove(aweme);
        list.add(2, aweme);
        C1570200qr1 c1570200qr1LIZIZ = C1572940qvR.LIZIZ("draw_ad", "rearrange_soft_splash_ad", AwemeRawAdExtensions.LIZIZ(aweme), "rerank");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(aweme2.getAid(), "topviewid");
        c1570200qr1LIZIZ.LJIILIIL.LIZJ(str, "source");
        c1570200qr1LIZIZ.LIZIZ();
        return aweme;
    }
}
