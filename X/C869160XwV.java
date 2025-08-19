package X;

import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0XwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869160XwV {
    public static void LIZ(SearchMixFeed searchMixFeed) {
        AwemeRawAd awemeRawAdLIZIZ;
        String uid;
        String string;
        AwemeRawAd awemeRawAdLIZIZ2;
        User author;
        User author2;
        if (searchMixFeed == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(searchMixFeed.getAweme());
        if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getAdStyleType() == 11) {
            Aweme aweme = searchMixFeed.getAweme();
            Aweme aweme2 = searchMixFeed.getAweme();
            if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
                uid = author2.getUid();
            } else {
                uid = null;
            }
            Aweme aweme3 = searchMixFeed.getAweme();
            if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
                string = Long.valueOf(author.roomId).toString();
            } else {
                string = null;
            }
            C21403318ii c21403318ii = new C21403318ii(0, 0, null, null, 0, 0, "dual", uid, string, 0, 0, 0, false, 0, false, 67108415);
            c21403318ii.LJIIZILJ = C887780YlR.LIZ(searchMixFeed);
            AdEventUtil adEventUtil = AdEventUtil.INSTANCE;
            int docType = searchMixFeed.getDocType();
            Integer numValueOf = Integer.valueOf(c21403318ii.LJIIZILJ);
            Aweme aweme4 = searchMixFeed.getAweme();
            if (aweme4 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            c21403318ii.LJIJ = adEventUtil.getCardName(docType, numValueOf, awemeRawAdLIZIZ2, true);
            c21403318ii.LIZIZ = C0YOZ.LIZ(AwemeRawAdExtensions.LIZIZ(searchMixFeed.getAweme()));
            C0YOZ.LJII(aweme, c21403318ii);
            return;
        }
        Aweme aweme5 = searchMixFeed.getAweme();
        C21403318ii c21403318ii2 = new C21403318ii(0, 0, null, null, 0, 0, "dual", null, null, 0, 0, 0, false, 0, false, 67108799);
        c21403318ii2.LJIIZILJ = C887780YlR.LIZ(searchMixFeed);
        AdEventUtil adEventUtil2 = AdEventUtil.INSTANCE;
        int docType2 = searchMixFeed.getDocType();
        Integer numValueOf2 = Integer.valueOf(c21403318ii2.LJIIZILJ);
        Aweme aweme6 = searchMixFeed.getAweme();
        if (aweme6 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme6);
        } else {
            awemeRawAdLIZIZ = null;
        }
        c21403318ii2.LJIJ = adEventUtil2.getCardName(docType2, numValueOf2, awemeRawAdLIZIZ, true);
        c21403318ii2.LIZIZ = C0YOZ.LIZ(AwemeRawAdExtensions.LIZIZ(searchMixFeed.getAweme()));
        C0YOZ.LJII(aweme5, c21403318ii2);
    }
}
