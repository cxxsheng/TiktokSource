package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0eDk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084570eDk {
    @JvmStatic
    public static final String LIZ(Aweme aweme) {
        Integer extraAdType;
        String strValueOf;
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (extraAdType = awemeRawAdLIZIZ.getExtraAdType()) == null || (strValueOf = String.valueOf(extraAdType.intValue())) == null) {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            return strValueOf;
        }
        return "-2";
    }
}
