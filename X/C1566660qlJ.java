package X;

import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;

/* renamed from: X.0qlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566660qlJ {
    public static int LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null) {
            return 0;
        }
        if (CommonAdDataBaseUtils.LJJLIIIJJIZ(aweme) && !AwemeRawAdExtensions.LJIIJ(aweme)) {
            CardStruct cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme);
            if (cardStructLJIJJ == null) {
                return 0;
            }
            return cardStructLJIJJ.getShowSeconds();
        }
        if (!AdDataBaseUtilsImpl.LIZ().LJ(aweme) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return 0;
        }
        return awemeRawAdLIZIZ.getShowButtonSeconds();
    }
}
