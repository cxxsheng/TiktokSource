package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0zud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918400zud implements C0TIK {
    public final User LIZ;

    @Override // X.C0TIK
    public final int LIZIZ() {
        return this.LIZ.getDxUpgradedType();
    }

    @Override // X.C0TIK
    public final boolean LIZJ() {
        return this.LIZ.isSecondStage();
    }

    @Override // X.C0TIK
    public final boolean LIZLLL() {
        return this.LIZ.isHideSearch();
    }

    @Override // X.C0TIK
    public final Integer LJ() {
        return this.LIZ.getUserAge();
    }

    @Override // X.C0TIK
    public final String LJFF() {
        return this.LIZ.getSchoolName();
    }

    @Override // X.C0TIK
    public final int LJI() {
        return this.LIZ.getFriendCount();
    }

    @Override // X.C0TIK
    public final boolean LJII() {
        return this.LIZ.canChangedXGPermission();
    }

    @Override // X.C0TIK
    public final boolean LJIIIIZZ() {
        return this.LIZ.isDxVisibleSetPermission();
    }

    @Override // X.C0TIK
    public final long LJIIIZ() {
        return this.LIZ.getXgUserId();
    }

    @Override // X.C0TIK
    public final boolean LJIIJ() {
        return this.LIZ.isFlowcardMember();
    }

    @Override // X.C0TIK
    public final UrlModel getAvatarMedium() {
        return this.LIZ.getAvatarMedium();
    }

    @Override // X.C0TIK
    public final UrlModel getAvatarThumb() {
        return this.LIZ.getAvatarThumb();
    }

    @Override // X.C0TIK
    public final String getBirthday() {
        return this.LIZ.getBirthday();
    }

    @Override // X.C0TIK
    public final String getCity() {
        return this.LIZ.getCity();
    }

    @Override // X.C0TIK
    public final int getFollowerCount() {
        return this.LIZ.getFollowerCount();
    }

    @Override // X.C0TIK
    public final int getFollowingCount() {
        return this.LIZ.getFollowingCount();
    }

    @Override // X.C0TIK
    public final String getNickname() {
        return this.LIZ.getNickname();
    }

    @Override // X.C0TIK
    public final String getSecUid() {
        return this.LIZ.getSecUid();
    }

    @Override // X.C0TIK
    public final String getShortId() {
        return this.LIZ.getShortId();
    }

    @Override // X.C0TIK
    public final String getSignature() {
        return this.LIZ.getSignature();
    }

    @Override // X.C0TIK
    public final String getUid() {
        return this.LIZ.getUid();
    }

    @Override // X.C0TIK
    public final String getUniqueId() {
        return this.LIZ.getUniqueId();
    }

    @Override // X.C0TIK
    public final boolean isSecret() {
        return this.LIZ.isSecret();
    }

    @Override // X.C0TIK
    public final boolean LIZ() {
        if (this.LIZ.roomId > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0TIK
    public final Integer getGender() {
        return Integer.valueOf(this.LIZ.getGender());
    }

    public C1918400zud(User user) {
        this.LIZ = user;
    }
}
