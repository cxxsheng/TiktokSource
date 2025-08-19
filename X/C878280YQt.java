package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;

/* renamed from: X.0YQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878280YQt {
    public static final C878190YQk LIZ = new AbstractC878150YQg() { // from class: X.0YQk
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            AwemeRawAd awemeRawAdLIZIZ;
            if (aweme != null && aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                return awemeRawAdLIZIZ.getLogExtra();
            }
            return null;
        }
    };
    public static final C878200YQl LIZIZ = new AbstractC878150YQg() { // from class: X.0YQl
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            AwemeRawAd awemeRawAdLIZIZ;
            if (aweme != null && aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                return awemeRawAdLIZIZ.getCreativeIdStr();
            }
            return null;
        }
    };
}
