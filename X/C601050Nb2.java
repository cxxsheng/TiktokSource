package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601050Nb2 {

    @SerializedName("room_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("cover")
    public final ECUrlModel LIZJ;

    @SerializedName("stream_data")
    public final String LIZLLL;

    @SerializedName("enter_url")
    public final String LJ;

    @SerializedName("anchor_id")
    public final String LJFF;

    @SerializedName("pop_url")
    public final String LJI;

    @SerializedName("live_gift")
    public final C21001084m LJII;

    @SerializedName("live_product")
    public final C601040Nb1 LJIIIIZZ;

    @SerializedName("live_type")
    public final Integer LJIIIZ;

    @SerializedName("has_live_tab")
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C601050Nb2)) {
            return false;
        }
        C601050Nb2 c601050Nb2 = (C601050Nb2) obj;
        return Intrinsics.areEqual(this.LIZ, c601050Nb2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c601050Nb2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c601050Nb2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c601050Nb2.LIZLLL) && Intrinsics.areEqual(this.LJ, c601050Nb2.LJ) && Intrinsics.areEqual(this.LJFF, c601050Nb2.LJFF) && Intrinsics.areEqual(this.LJI, c601050Nb2.LJI) && Intrinsics.areEqual(this.LJII, c601050Nb2.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c601050Nb2.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c601050Nb2.LJIIIZ) && this.LJIIJ == c601050Nb2.LJIIJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        C21001084m c21001084m = this.LJII;
        int iHashCode8 = (iHashCode7 + (c21001084m == null ? 0 : c21001084m.hashCode())) * 31;
        C601040Nb1 c601040Nb1 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c601040Nb1 == null ? 0 : c601040Nb1.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        return ((iHashCode9 + (num != null ? num.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "WindowV3LiveRoomDTO(roomId=" + this.LIZ + ", title=" + this.LIZIZ + ", cover=" + this.LIZJ + ", streamData=" + this.LIZLLL + ", enterUrl=" + this.LJ + ", anchorId=" + this.LJFF + ", popUrl=" + this.LJI + ", liveGift=" + this.LJII + ", liveProduct=" + this.LJIIIIZZ + ", liveType=" + this.LJIIIZ + ", hasLiveTab=" + this.LJIIJ + ')';
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LJIIJ;
    }

    public final C21001084m LJ() {
        return this.LJII;
    }

    public final C601040Nb1 LJFF() {
        return this.LJIIIIZZ;
    }

    public final Integer LJI() {
        return this.LJIIIZ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LIZ;
    }

    public final String LJIIIZ() {
        return this.LIZLLL;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    public C601050Nb2() {
        this(null, null, null, null, null, null, null, null, null, null, false);
    }

    public C601050Nb2(String str, String str2, ECUrlModel eCUrlModel, String str3, String str4, String str5, String str6, C21001084m c21001084m, C601040Nb1 c601040Nb1, Integer num, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = eCUrlModel;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = c21001084m;
        this.LJIIIIZZ = c601040Nb1;
        this.LJIIIZ = num;
        this.LJIIJ = z;
    }
}
