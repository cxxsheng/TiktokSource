package X;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194866115p {
    public static User LIZ(IMUser imUser) {
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        User user = new User();
        user.setUid(imUser.getUid());
        user.setNickname(imUser.getNickName());
        user.setSignature(imUser.getSignature());
        user.setAvatarThumb(imUser.getAvatarThumb());
        user.setUniqueId(imUser.getUniqueId());
        user.setShortId(imUser.getShortId());
        user.setFollowStatus(imUser.getFollowStatus());
        user.setCustomVerify(imUser.getCustomVerify());
        user.setWeiboVerify(imUser.getWeiboVerify());
        user.setEnterpriseVerifyReason(imUser.getEnterpriseVerifyReason());
        user.setVerificationType(imUser.getVerificationType());
        user.setRemarkName(UserNameUtils.LIZLLL(imUser));
        user.isBlock = imUser.isBlock();
        user.setSecUid(imUser.getSecUid());
        user.setRegion("");
        return user;
    }
}
