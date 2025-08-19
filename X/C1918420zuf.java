package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;

/* renamed from: X.0zuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918420zuf {
    public static C1918430zug LIZ(User user) {
        if (user == null) {
            return null;
        }
        return new C1918430zug(user.getUid(), user.getSecUid(), user.getNickname(), user.getSignature(), user.getAvatarThumb(), Integer.valueOf(user.getFollowStatus()), Integer.valueOf(user.getFollowerStatus()), user.getUniqueId(), user.getShortId(), user.getWeiboVerify(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), UserNameUtils.LIZLLL(user), Boolean.valueOf(user.isBlock), user.getContactName(), Integer.valueOf(user.getCommerceUserLevel()), Boolean.valueOf(user.isWithCommerceEntry()), user.isHasUnreadStory(), C19391710n2.LIZIZ.LJJIIJ(user), user.getAccountCertInfoStruct());
    }

    public static User LIZIZ(C1918430zug c1918430zug) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        boolean zBooleanValue;
        int iIntValue4;
        boolean zBooleanValue2;
        if (c1918430zug == null) {
            return null;
        }
        User user = new User();
        user.setUid(c1918430zug.LJIILL());
        user.setSecUid(c1918430zug.LJIIL());
        user.setNickname(c1918430zug.LJIIIZ());
        user.setSignature(c1918430zug.LJIILJJIL());
        user.setAvatarThumb(c1918430zug.LIZIZ());
        Integer numLJI = c1918430zug.LJI();
        boolean zBooleanValue3 = false;
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        user.setFollowStatus(iIntValue);
        Integer numLJII = c1918430zug.LJII();
        if (numLJII != null) {
            iIntValue2 = numLJII.intValue();
        } else {
            iIntValue2 = 0;
        }
        user.setFollowerStatus(iIntValue2);
        user.setUniqueId(c1918430zug.LJIILLIIL());
        user.setShortId(c1918430zug.LJIILIIL());
        user.setWeiboVerify(c1918430zug.LJIJ());
        user.setCustomVerify(c1918430zug.LJ());
        user.setEnterpriseVerifyReason(c1918430zug.LJFF());
        Integer numLJIIZILJ = c1918430zug.LJIIZILJ();
        if (numLJIIZILJ != null) {
            iIntValue3 = numLJIIZILJ.intValue();
        } else {
            iIntValue3 = 0;
        }
        user.setVerificationType(iIntValue3);
        user.setRemarkName(c1918430zug.LJIIJJI());
        Boolean boolLJIJJ = c1918430zug.LJIJJ();
        if (boolLJIJJ != null) {
            zBooleanValue = boolLJIJJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        user.isBlock = zBooleanValue;
        user.setContactName(c1918430zug.LIZLLL());
        Integer numLIZJ = c1918430zug.LIZJ();
        if (numLIZJ != null) {
            iIntValue4 = numLIZJ.intValue();
        } else {
            iIntValue4 = 0;
        }
        user.setCommerceUserLevel(iIntValue4);
        Boolean boolLJIJI = c1918430zug.LJIJI();
        if (boolLJIJI != null) {
            zBooleanValue2 = boolLJIJI.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        user.setWithCommerceEntry(zBooleanValue2);
        Boolean boolLJIIIIZZ = c1918430zug.LJIIIIZZ();
        if (boolLJIIIIZZ != null) {
            zBooleanValue3 = boolLJIIIIZZ.booleanValue();
        }
        user.setHasUnreadStory(zBooleanValue3);
        user.setRecommendReason(c1918430zug.LJIIJ());
        user.setAccountCertInfoStruct(c1918430zug.LIZ());
        return user;
    }
}
