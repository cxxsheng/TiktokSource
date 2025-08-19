package X;

import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10k0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19372910k0 {
    public static final User LIZ(InterfaceC19373110k2 interfaceC19373110k2) {
        if (interfaceC19373110k2 == null) {
            return null;
        }
        if (interfaceC19373110k2 instanceof C1918960zvX) {
            return ((C1918960zvX) interfaceC19373110k2).LIZ;
        }
        User user = new User();
        user.setUid(interfaceC19373110k2.getUid());
        user.setSecUid(interfaceC19373110k2.getSecUid());
        user.setNickname(interfaceC19373110k2.getNickname());
        user.setRemarkName(interfaceC19373110k2.getRemarkName());
        user.roomId = interfaceC19373110k2.getRoomId();
        user.setFollowStatus(interfaceC19373110k2.getFollowStatus());
        user.roomData = interfaceC19373110k2.LIZJ();
        user.avatar168x168 = interfaceC19373110k2.LJFF();
        user.setAvatarThumb(interfaceC19373110k2.getAvatarThumb());
        user.setAvatarMedium(interfaceC19373110k2.getAvatarMedium());
        user.setCustomVerify(interfaceC19373110k2.getCustomVerify());
        user.setEnterpriseVerifyReason(interfaceC19373110k2.getEnterpriseVerifyReason());
        user.setAccountCertInfoStruct(interfaceC19373110k2.LIZIZ());
        user.setVerificationType(interfaceC19373110k2.LIZ());
        user.setWeiboVerify(interfaceC19373110k2.LIZLLL());
        user.setRequestId(interfaceC19373110k2.getRequestId());
        return user;
    }
}
