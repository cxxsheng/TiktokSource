package X;

import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;

/* renamed from: X.0zvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918960zvX implements InterfaceC19373110k2, InterfaceC19371310jk, InterfaceC19372210jt {
    public final User LIZ;

    @Override // X.InterfaceC19373110k2
    public final UserCertInfo LIZIZ() {
        User user = this.LIZ;
        if (user != null) {
            return user.getAccountCertInfoStruct();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final String LIZJ() {
        User user = this.LIZ;
        if (user != null) {
            return user.roomData;
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final String LIZLLL() {
        User user = this.LIZ;
        if (user != null) {
            return user.getWeiboVerify();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final UrlModel LJFF() {
        User user = this.LIZ;
        if (user != null) {
            return user.avatar168x168;
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final UrlModel getAvatarMedium() {
        User user = this.LIZ;
        if (user != null) {
            return user.getAvatarMedium();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final UrlModel getAvatarThumb() {
        User user = this.LIZ;
        if (user != null) {
            return user.getAvatarThumb();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final String getCustomVerify() {
        User user = this.LIZ;
        if (user != null) {
            return user.getCustomVerify();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final String getEnterpriseVerifyReason() {
        User user = this.LIZ;
        if (user != null) {
            return user.getEnterpriseVerifyReason();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final String getNickname() {
        User user = this.LIZ;
        if (user != null) {
            return user.getNickname();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final String getRemarkName() {
        User user = this.LIZ;
        if (user != null) {
            return user.getRemarkName();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final String getRequestId() {
        User user = this.LIZ;
        if (user != null) {
            return user.getRequestId();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final String getSecUid() {
        User user = this.LIZ;
        if (user != null) {
            return user.getSecUid();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final String getUid() {
        User user = this.LIZ;
        if (user != null) {
            return user.getUid();
        }
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final int LIZ() {
        Integer numValueOf;
        User user = this.LIZ;
        if (user != null) {
            numValueOf = Integer.valueOf(user.getVerificationType());
        } else {
            numValueOf = null;
        }
        return NullableExtensionsKt.atLeastZeroInt(numValueOf);
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final int getFollowStatus() {
        Integer numValueOf;
        User user = this.LIZ;
        if (user != null) {
            numValueOf = Integer.valueOf(user.getFollowStatus());
        } else {
            numValueOf = null;
        }
        return NullableExtensionsKt.atLeastZeroInt(numValueOf);
    }

    @Override // X.InterfaceC19373110k2
    public final long getRoomId() {
        Long lValueOf;
        User user = this.LIZ;
        if (user != null) {
            lValueOf = Long.valueOf(user.roomId);
        } else {
            lValueOf = null;
        }
        return NullableExtensionsKt.LIZIZ(lValueOf);
    }

    public C1918960zvX(User user) {
        this.LIZ = user;
    }

    @Override // X.InterfaceC19371310jk
    public final void LJ(String str) {
        User user = this.LIZ;
        if (user != null) {
            user.setRemarkName(str);
        }
    }

    @Override // X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final void setFollowStatus(int i) {
        User user = this.LIZ;
        if (user != null) {
            user.setFollowStatus(i);
        }
    }
}
