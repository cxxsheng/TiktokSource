package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.experiment.FeedAnchorRevertExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FeedAnchorRevertExperimentV2;
import com.ss.android.ugc.aweme.feed.experiment.FeedBottomBarRevertExperiment;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1469, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1469 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme, String str) {
        String authorUid;
        if (((Boolean) FeedAnchorRevertExperiment.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(str, "homepage_hot")) {
            return true;
        }
        if (!((Boolean) FeedAnchorRevertExperiment.LIZIZ.getValue()).booleanValue()) {
            return false;
        }
        String curUserId = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        }
        if (StringUtilsKt.isNonNullOrEmpty(authorUid) && StringUtilsKt.isNonNullOrEmpty(curUserId) && !Intrinsics.areEqual(authorUid, curUserId)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme, String str) {
        String authorUid;
        if (((Boolean) FeedBottomBarRevertExperiment.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(str, "homepage_hot")) {
            return true;
        }
        if (!((Boolean) FeedBottomBarRevertExperiment.LIZIZ.getValue()).booleanValue()) {
            return false;
        }
        String curUserId = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        }
        if (StringUtilsKt.isNonNullOrEmpty(authorUid) && StringUtilsKt.isNonNullOrEmpty(curUserId) && !Intrinsics.areEqual(authorUid, curUserId)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme, String str) {
        int iIntValue;
        Integer type;
        if (aweme == null || !Intrinsics.areEqual(str, "homepage_hot")) {
            return false;
        }
        String nickname = null;
        if (aweme.isAd()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isAd, aid:");
            sb.append(aweme.getAid());
            sb.append(", author:");
            User author = aweme.getAuthor();
            if (author != null) {
                nickname = author.getNickname();
            }
            sb.append(nickname);
            StringBuilderCache.release(sb);
            return false;
        }
        C319850CYy c319850CYy = (C319850CYy) FeedAnchorRevertExperimentV2.LIZIZ.getValue();
        if (!c319850CYy.LIZ()) {
            return false;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (type = anchorInfo.getType()) != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = Integer.MIN_VALUE;
        }
        List<Integer> listLIZIZ = c319850CYy.LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listLIZIZ.contains(Integer.valueOf(iIntValue))) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("white anchorType:");
        sb2.append(iIntValue);
        sb2.append(", aid:");
        sb2.append(aweme.getAid());
        sb2.append(", author:");
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            nickname = author2.getNickname();
        }
        sb2.append(nickname);
        StringBuilderCache.release(sb2);
        if (iIntValue != 2) {
            return false;
        }
        return !C1087920eJ9.LIZLLL(aweme);
    }
}
