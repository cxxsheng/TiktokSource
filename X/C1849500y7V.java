package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849500y7V {
    public static final /* synthetic */ int LIZ = 0;

    public static C1824700xTV LJ() {
        if (!AccountProxyService.get().userService().isLogin()) {
            return new C1824700xTV(null, null, null, null, null, 0, 0, 0, null, false, false, false);
        }
        return LIZJ(AccountProxyService.get().userService().getCurUser());
    }

    public static C20956082t LIZIZ(UrlModel urlModel) {
        if (urlModel == null) {
            return null;
        }
        return new C20956082t(urlModel.getUri(), C0G0D.LIZ(urlModel.getUrlList()));
    }

    public static String LJFF(InterfaceC1844670xzi user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (RelationService.INSTANCE.remarkNameService().LJII(user)) {
            return UserNameUtils.LIZLLL(user);
        }
        String nickname = user.getNickname();
        if (nickname != null) {
            return nickname;
        }
        return "";
    }

    public static C1824700xTV LIZ(IMUser iMUser) {
        if (iMUser != null) {
            return new C1824700xTV(iMUser.getUid(), iMUser.getSecUid(), LIZIZ(iMUser.getAvatarThumb()), iMUser.getNickName(), LJFF(iMUser), 0, iMUser.getFollowStatus(), 0, null, iMUser.isBlock(), iMUser.isBlocked(), iMUser.isSecret());
        }
        return null;
    }

    public static C1824700xTV LIZJ(User user) {
        String uid;
        String secUid;
        String nickname;
        String strLJFF;
        int gender;
        int followStatus;
        Long lValueOf = null;
        if (user != null) {
            uid = user.getUid();
            secUid = user.getSecUid();
        } else {
            uid = null;
            secUid = null;
        }
        C20956082t c20956082tLIZIZ = LIZIZ(LIZLLL(user));
        if (user != null) {
            nickname = user.getNickname();
            strLJFF = LJFF(user);
        } else {
            nickname = null;
            strLJFF = "";
        }
        int followerStatus = 0;
        if (user != null) {
            gender = user.getGender();
            followStatus = user.getFollowStatus();
            followerStatus = user.getFollowerStatus();
            lValueOf = Long.valueOf(user.roomId);
        } else {
            gender = 0;
            followStatus = 0;
        }
        return new C1824700xTV(uid, secUid, c20956082tLIZIZ, nickname, strLJFF, gender, followStatus, followerStatus, lValueOf, false, false, false);
    }

    public static UrlModel LIZLLL(User user) {
        if (user == null) {
            return null;
        }
        if (user.getAvatarLarger() != null) {
            UrlModel avatarLarger = user.getAvatarLarger();
            Intrinsics.checkNotNull(avatarLarger);
            if (avatarLarger.getUrlList() != null) {
                Intrinsics.checkNotNull(user.getAvatarLarger());
                if (!C0G0D.LIZ(r0.getUrlList()).isEmpty()) {
                    return user.getAvatarLarger();
                }
            }
        }
        if (user.getAvatarMedium() != null) {
            UrlModel avatarMedium = user.getAvatarMedium();
            Intrinsics.checkNotNull(avatarMedium);
            if (avatarMedium.getUrlList() != null) {
                Intrinsics.checkNotNull(user.getAvatarMedium());
                if (!C0G0D.LIZ(r0.getUrlList()).isEmpty()) {
                    return user.getAvatarMedium();
                }
            }
        }
        if (user.getAvatarThumb() != null) {
            UrlModel avatarThumb = user.getAvatarThumb();
            Intrinsics.checkNotNull(avatarThumb);
            if (avatarThumb.getUrlList() != null) {
                Intrinsics.checkNotNull(user.getAvatarThumb());
                if (!C0G0D.LIZ(r0.getUrlList()).isEmpty()) {
                    return user.getAvatarThumb();
                }
            }
        }
        return null;
    }
}
