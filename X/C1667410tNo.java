package X;

import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0tNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667410tNo {
    public static final boolean LJI(Aweme aweme) {
        if (aweme != null && aweme.teenAlbumInfo != null) {
            return true;
        }
        return false;
    }

    public static final CharSequence LIZ(Aweme aweme) {
        String desc;
        String strTake;
        if (aweme != null && (desc = aweme.getDesc()) != null && (strTake = StringsKt___StringsKt.take(desc, 8)) != null) {
            return strTake;
        }
        return "";
    }

    public static final boolean LJFF(Aweme aweme) {
        String authorUid;
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            return authorUid.equals(AccountProxyService.userService().getCurUserId());
        }
        return false;
    }

    public static final long LIZJ(Aweme aweme) {
        String aid;
        int duration;
        Video video;
        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
        String str = C1693360u3f.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        int iLIZIZ = C1693360u3f.LIZIZ(aid);
        if (aweme != null && (video = aweme.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        return currentPosition + (duration * iLIZIZ);
    }

    public static final boolean LIZLLL(Aweme aweme) {
        if (aweme != null && aweme.getInteractStickerStructs() != null) {
            List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
            Intrinsics.checkNotNull(interactStickerStructs);
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                Intrinsics.checkNotNullExpressionValue(interactStickerStruct, "next(...)");
                if (interactStickerStruct.getType() == 11) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final String LIZIZ(Aweme aweme) {
        LiveNoticeStruct liveNoticeStruct;
        if (aweme != null && LIZLLL(aweme)) {
            List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
            Intrinsics.checkNotNull(interactStickerStructs);
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                Intrinsics.checkNotNullExpressionValue(interactStickerStruct, "next(...)");
                InteractStickerStruct interactStickerStruct2 = interactStickerStruct;
                if (interactStickerStruct2.getType() == 11 && (liveNoticeStruct = interactStickerStruct2.getLiveNoticeStruct()) != null) {
                    int status = liveNoticeStruct.getStatus();
                    if (status != 2) {
                        if (status != 3) {
                            if (status != 4) {
                                return "trailer";
                            }
                            return "overdue";
                        }
                        return "finish";
                    }
                    return "live";
                }
            }
        }
        return "";
    }

    public static final boolean LJ(Aweme aweme) {
        String uid;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LIZ(aweme) && !privacyPermissionService.LJIIJJI(aweme) && !privacyPermissionService.LJFF(aweme) && !privacyPermissionService.LJJJJLI(aweme) && aweme != null && aweme.getAuthor() != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            User author = aweme.getAuthor();
            if (author == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            if (StringUtils.equal(curUserId, uid)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
