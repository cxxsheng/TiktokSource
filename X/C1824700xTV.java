package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824700xTV {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("sec_user_id")
    public final String LIZIZ;

    @SerializedName("avatar_url")
    public final C20956082t LIZJ;

    @SerializedName("nick_name")
    public final String LIZLLL;

    @SerializedName("remark_name")
    public final String LJ;

    @SerializedName("gender")
    public final int LJFF;

    @SerializedName("follow_status")
    public final int LJI;

    @SerializedName("follower_status")
    public int LJII;

    @SerializedName("room_id")
    public final Long LJIIIIZZ;

    @SerializedName("is_block")
    public final boolean LJIIIZ;

    @SerializedName("is_blocked")
    public final boolean LJIIJ;

    @SerializedName("is_secret")
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1824700xTV)) {
            return false;
        }
        C1824700xTV c1824700xTV = (C1824700xTV) obj;
        return Intrinsics.areEqual(this.LIZ, c1824700xTV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1824700xTV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1824700xTV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1824700xTV.LIZLLL) && Intrinsics.areEqual(this.LJ, c1824700xTV.LJ) && this.LJFF == c1824700xTV.LJFF && this.LJI == c1824700xTV.LJI && this.LJII == c1824700xTV.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1824700xTV.LJIIIIZZ) && this.LJIIIZ == c1824700xTV.LJIIIZ && this.LJIIJ == c1824700xTV.LJIIJ && this.LJIIJJI == c1824700xTV.LJIIJJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C20956082t c20956082t = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c20956082t == null ? 0 : c20956082t.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31;
        Long l = this.LJIIIIZZ;
        return ((((((iHashCode5 + (l != null ? l.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "XrUserModel(userId=" + this.LIZ + ", secUserId=" + this.LIZIZ + ", avatarUrl=" + this.LIZJ + ", nickName=" + this.LIZLLL + ", remarkName=" + this.LJ + ", gender=" + this.LJFF + ", followStatus=" + this.LJI + ", followerStatus=" + this.LJII + ", broadCaseRoomId=" + this.LJIIIIZZ + ", isBlocking=" + this.LJIIIZ + ", isBlocked=" + this.LJIIJ + ", isSecret=" + this.LJIIJJI + ')';
    }

    public final C20956082t LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final boolean LJII() {
        return this.LJIIJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIJ() {
        return this.LJIIJJI;
    }

    static {
        new Object() { // from class: X.0xTW
        };
    }

    public final String LIZJ() {
        String str = this.LJ;
        if (str != null && str.length() != 0) {
            return this.LJ;
        }
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        int i = this.LJI;
        if (i == 2 || (i == 1 && this.LJII == 1)) {
            return true;
        }
        return false;
    }

    public C1824700xTV() {
        this(null, null, null, null, null, 0, 0, 0, null, false, false, false);
    }

    public C1824700xTV(String str, String str2, C20956082t c20956082t, String str3, String str4, int i, int i2, int i3, Long l, boolean z, boolean z2, boolean z3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c20956082t;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = l;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = z3;
    }
}
