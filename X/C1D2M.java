package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2M, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D2M implements InterfaceC19373110k2, InterfaceC19371310jk, InterfaceC19372210jt {
    public final RelationLabelUser LIZ;

    @Override // X.InterfaceC19373110k2
    public final int LIZ() {
        return 0;
    }

    @Override // X.InterfaceC19373110k2
    public final UserCertInfo LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final String LIZJ() {
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final String LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC19371310jk
    public final void LJ(String str) {
    }

    @Override // X.InterfaceC19373110k2
    public final String getCustomVerify() {
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final String getEnterpriseVerifyReason() {
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final String getRequestId() {
        return null;
    }

    @Override // X.InterfaceC19373110k2
    public final long getRoomId() {
        return 0L;
    }

    @Override // X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final void setFollowStatus(int i) {
    }

    @Override // X.InterfaceC19373110k2
    public final UrlModel LJFF() {
        return this.LIZ.getAvatarThumb();
    }

    @Override // X.InterfaceC19373110k2
    public final UrlModel getAvatarMedium() {
        return this.LIZ.getAvatarLarger();
    }

    @Override // X.InterfaceC19373110k2
    public final UrlModel getAvatarThumb() {
        return this.LIZ.getAvatarThumb();
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final int getFollowStatus() {
        return this.LIZ.getFollowStatus();
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final String getNickname() {
        return this.LIZ.getNickName();
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final String getRemarkName() {
        return this.LIZ.getRemarkName();
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final String getSecUid() {
        String secUid = this.LIZ.getSecUid();
        secUid.toString();
        return secUid;
    }

    @Override // X.InterfaceC19373110k2, X.InterfaceC19371310jk, X.InterfaceC19372210jt
    public final String getUid() {
        return String.valueOf(this.LIZ.getUid());
    }

    public C1D2M(RelationLabelUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
    }
}
