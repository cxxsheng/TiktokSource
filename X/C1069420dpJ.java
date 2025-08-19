package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.commercialize.model.LinkDiggData;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeNationalTask;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.NationalTaskLink;
import com.ss.android.ugc.aweme.feed.model.StarAtlasLink;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.MusicPromoteCommentAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069420dpJ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_link_ad_migration", 31744, true)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55, types: [T, java.lang.Boolean] */
    public static CommentStruct LIZ(Aweme aweme, String str) {
        NationalTaskLink nationalTaskLink;
        LinkDiggData linkDiggData;
        String nickname = null;
        if (aweme == null) {
            return null;
        }
        LinkData linkDataLIZ = C408470FtC.LIZ(aweme);
        if (!C10W6.LJIL(aweme.getAuthor()) && linkDataLIZ != null && !EnterpriseServiceImpl.LJJJJLL().LJJ(linkDataLIZ.saiyanLinkType)) {
            return null;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        int iAreEqual = 0;
        if (((Boolean) callScope.getCallResult().value).booleanValue() ? linkDataLIZ != null : !(linkDataLIZ == null || (linkDataLIZ.saiyanLinkType != 50 && linkDataLIZ.saiyanLinkType != 51 && linkDataLIZ.saiyanLinkType != 149))) {
            if (linkDataLIZ.linkType == 0) {
                if (!LIZIZ() || ((linkDiggData = aweme.linkDiggData) != null && Intrinsics.areEqual(linkDiggData.getUserBuried(), Boolean.TRUE) && !Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId()))) {
                    return null;
                }
                if (linkDataLIZ.saiyanLinkType == 149 && TextUtils.equals(str, "playlet")) {
                    return null;
                }
                CommentStruct commentStruct = new CommentStruct();
                commentStruct.setAid(aweme.getAid());
                commentStruct.setAvatarIcon(linkDataLIZ.avatarIcon);
                commentStruct.setButtonText(linkDataLIZ.buttonText);
                commentStruct.setCommentTime(aweme.getCreateTime());
                commentStruct.setCommentInfo(linkDataLIZ.title);
                commentStruct.setTitle(linkDataLIZ.title);
                User author = aweme.getAuthor();
                if (author != null) {
                    nickname = author.getNickname();
                }
                commentStruct.setCommentNickName(nickname);
                commentStruct.setUser(aweme.getAuthor());
                commentStruct.setCommentType(10);
                commentStruct.setAdType(1);
                commentStruct.setAwemeId(aweme.getAid());
                commentStruct.setCid("10");
                LinkDiggData linkDiggData2 = aweme.linkDiggData;
                if (linkDiggData2 != null) {
                    iAreEqual = Intrinsics.areEqual(linkDiggData2.getUserDigged(), Boolean.TRUE);
                }
                commentStruct.setUserDigged(iAreEqual);
                return commentStruct;
            }
        }
        MusicPromoteCommentAnchorStruct musicPromoteCommentAnchorStruct = aweme.musicPromoteCommentAnchor;
        if (musicPromoteCommentAnchorStruct != null) {
            if (musicPromoteCommentAnchorStruct.musicPromoteLinkInfo == null) {
                return null;
            }
            CommentStruct commentStruct2 = new CommentStruct();
            commentStruct2.setAid(aweme.getAid());
            commentStruct2.setCommentTime(aweme.getCreateTime());
            commentStruct2.setCommentInfo(musicPromoteCommentAnchorStruct.comment);
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                nickname = author2.getNickname();
            }
            commentStruct2.setCommentNickName(nickname);
            commentStruct2.setUser(aweme.getAuthor());
            commentStruct2.setCommentType(10);
            return commentStruct2;
        }
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo != null) {
            StarAtlasLink starAtlasLink = starAtlasInfo.getStarAtlasLink();
            if (starAtlasLink == null || !LIZIZ()) {
                return null;
            }
            CommentStruct commentStruct3 = new CommentStruct();
            commentStruct3.setAid(aweme.getAid());
            commentStruct3.setAvatarIcon(starAtlasLink.getAvatarIcon());
            commentStruct3.setCommentInfo(starAtlasLink.getTitle());
            User author3 = aweme.getAuthor();
            if (author3 != null) {
                nickname = author3.getNickname();
            }
            commentStruct3.setCommentNickName(nickname);
            commentStruct3.setCommentTime(aweme.getCreateTime());
            commentStruct3.setUser(aweme.getAuthor());
            commentStruct3.setCommentType(10);
            return commentStruct3;
        }
        AwemeNationalTask awemeNationalTask = aweme.getAwemeNationalTask();
        if (awemeNationalTask == null || (nationalTaskLink = awemeNationalTask.getNationalTaskLink()) == null || !LIZIZ()) {
            return null;
        }
        CommentStruct commentStruct4 = new CommentStruct();
        commentStruct4.setAid(aweme.getAid());
        commentStruct4.setCommentTime(aweme.getCreateTime());
        commentStruct4.setAvatarIcon(nationalTaskLink.getAvatarIcon());
        commentStruct4.setCommentInfo(nationalTaskLink.getTitle());
        User author4 = aweme.getAuthor();
        if (author4 != null) {
            nickname = author4.getNickname();
        }
        commentStruct4.setCommentNickName(nickname);
        commentStruct4.setUser(aweme.getAuthor());
        commentStruct4.setCommentType(10);
        return commentStruct4;
    }
}
