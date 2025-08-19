package X;

import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0Xhp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860060Xhp {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        int albumBestImageIndex;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) == null || (albumBestImageIndex = searchAdData.getAlbumBestImageIndex()) < 0 || albumBestImageIndex >= i) {
            return 0;
        }
        return searchAdData.getAlbumBestImageIndex();
    }
}
