package X;

import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115O, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115O {
    @JvmStatic
    public static User LIZIZ(LocalBasicUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        User user2 = new User();
        user2.setUid(user.getUid());
        user2.setSecUid(user.getSecUid());
        user2.setNickname(user.getNickName());
        user2.setAvatarThumb(user.getAvatarThumb());
        user2.setFollowStatus(user.getFollowStatus());
        user2.setUniqueId(user.getUniqueId());
        user2.setShortId(user.getShortId());
        user2.setRemarkName(user.getRemarkName());
        user2.setSignature(user.getSignature());
        user2.setVerificationType(user.getVerificationType());
        user2.setCustomVerify(user.getCustomVerify());
        user2.setEnterpriseVerifyReason(user.getEnterpriseVerifyReason());
        user2.accountCertInfo = user.getAccountCertInfo();
        user2.setSecret(user.isSecret());
        return user2;
    }

    @JvmStatic
    public static IMUser LIZ(LocalBasicUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        IMUser iMUser = new IMUser();
        iMUser.setUid(user.getUid());
        iMUser.setSecUid(user.getSecUid());
        iMUser.setNickName(user.getNickName());
        iMUser.setNickNamePinyin(user.getNickNamePinYin());
        iMUser.setNickNameInitial(user.getNickNamePinYinInitial());
        iMUser.setAvatarThumb(user.getAvatarThumb());
        iMUser.setFollowStatus(user.getFollowStatus());
        iMUser.setUniqueId(user.getUniqueId());
        iMUser.setShortId(user.getShortId());
        iMUser.setRemarkName(user.getRemarkName());
        iMUser.setRemarkPinyin(user.getRemarkNamePinYin());
        iMUser.setRemarkInitial(user.getRemarkNamePinYinInitial());
        iMUser.setSignature(user.getSignature());
        iMUser.setVerificationType(user.getVerificationType());
        iMUser.setCustomVerify(user.getCustomVerify());
        iMUser.setEnterpriseVerifyReason(user.getEnterpriseVerifyReason());
        iMUser.setAccountCertInfo(user.getAccountCertInfo());
        iMUser.setSecret(iMUser.isSecret());
        return iMUser;
    }
}
