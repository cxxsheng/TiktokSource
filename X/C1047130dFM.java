package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047130dFM {
    public final C1051840dMx LIZ;
    public Aweme LIZIZ;
    public final VideoCommentPageParam LIZJ;

    public C1047130dFM(C1051840dMx commentEmbedParam) {
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        this.LIZ = commentEmbedParam;
        this.LIZIZ = commentEmbedParam.LIZJ;
        this.LIZJ = C1050790dLG.LIZLLL(commentEmbedParam);
    }

    public final C1049840dJj LIZ(int i, String groupId, String insertCids) {
        String aid;
        Long creativeId;
        Integer numValueOf;
        int i2;
        Integer numValueOf2;
        String secAuthorUid;
        int i3;
        int i4;
        String groupId2;
        User author;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(insertCids, "insertCids");
        Aweme aweme = this.LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        int iLIZIZ2 = C1294110jfi.LIZIZ();
        if (this.LIZIZ == null) {
            this.LIZIZ = AwemeService.LJIJI().LJI(this.LIZJ.getGroupId());
        }
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null && AwemeRawAdExtensions.LIZIZ(aweme2) != null && !CommonAdDataBaseUtils.LJJJJL(this.LIZIZ) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ)) != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        } else {
            creativeId = null;
        }
        int iLIZ = C16EP.LIZ(C1050790dLG.LIZJ(this.LIZ));
        String strLJI = C1006140cBF.LJI();
        Aweme aweme3 = this.LIZIZ;
        if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
            numValueOf = Integer.valueOf(author.getFollowerCount());
        } else {
            numValueOf = null;
        }
        Aweme aweme4 = this.LIZIZ;
        if (aweme4 == null) {
            numValueOf2 = null;
        } else {
            if (aweme4.isFamiliar()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            numValueOf2 = Integer.valueOf(i2);
        }
        Aweme aweme5 = this.LIZIZ;
        if (aweme5 != null) {
            secAuthorUid = aweme5.getSecAuthorUid();
        } else {
            secAuthorUid = null;
        }
        Aweme aweme6 = this.LIZIZ;
        if (aweme6 != null && aweme6.isAwemeFromXiGua()) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (this.LIZIZ == null) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            VideoCommentPageParam videoCommentPageParam = this.LIZJ;
            if (videoCommentPageParam != null) {
                groupId2 = videoCommentPageParam.getGroupId();
            } else {
                groupId2 = null;
            }
            this.LIZIZ = iAwemeServiceLJIJI.LJI(groupId2);
        }
        Aweme aweme7 = this.LIZIZ;
        if (aweme7 != null) {
            i4 = aweme7.commentAggregation;
        } else {
            i4 = 0;
        }
        return new C1049840dJj(aid, 0L, i, insertCids, iLIZIZ, iLIZIZ2, creativeId, iLIZ, strLJI, 0, 0, numValueOf, numValueOf2, secAuthorUid, i3, i4, C1046460dEH.LIZ(aweme7), false, this.LIZJ.getFavoriteCommentTimestamp(), null, C1050790dLG.LIZ(this.LIZIZ, groupId), null, null, null, null, false, 0, null, null, 0, null, null, null, null, null, null, null, 0, -2097152, NitaOptAB.OPEN_ALL);
    }
}
