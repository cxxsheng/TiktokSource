package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gbv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339961Gbv {

    @SerializedName("play_share_id")
    public final String LIZ;

    @SerializedName("play_info")
    public final C2339981Gbx LIZIZ;

    @SerializedName("master_coupon")
    public final C2340011Gc0 LIZJ;

    @SerializedName("guest_coupon")
    public final C2340011Gc0 LIZLLL;

    @SerializedName("from_user")
    public final C968990bDK LJ;

    @SerializedName("to_user")
    public final List<C968990bDK> LJFF;

    @SerializedName("status")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2339961Gbv)) {
            return false;
        }
        C2339961Gbv c2339961Gbv = (C2339961Gbv) obj;
        return Intrinsics.areEqual(this.LIZ, c2339961Gbv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2339961Gbv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2339961Gbv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2339961Gbv.LIZLLL) && Intrinsics.areEqual(this.LJ, c2339961Gbv.LJ) && Intrinsics.areEqual(this.LJFF, c2339961Gbv.LJFF) && this.LJI == c2339961Gbv.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2339981Gbx c2339981Gbx = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2339981Gbx == null ? 0 : c2339981Gbx.hashCode())) * 31;
        C2340011Gc0 c2340011Gc0 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2340011Gc0 == null ? 0 : c2340011Gc0.hashCode())) * 31;
        C2340011Gc0 c2340011Gc02 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2340011Gc02 == null ? 0 : c2340011Gc02.hashCode())) * 31;
        C968990bDK c968990bDK = this.LJ;
        int iHashCode5 = (iHashCode4 + (c968990bDK == null ? 0 : c968990bDK.hashCode())) * 31;
        List<C968990bDK> list = this.LJFF;
        return ((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePlayInfo(playShareId=");
        sb.append(this.LIZ);
        sb.append(", playInfo=");
        sb.append(this.LIZIZ);
        sb.append(", masterCoupon=");
        sb.append(this.LIZJ);
        sb.append(", guestCoupon=");
        sb.append(this.LIZLLL);
        sb.append(", fromUserInfo=");
        sb.append(this.LJ);
        sb.append(", toUserInfo=");
        sb.append(this.LJFF);
        sb.append(", status=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C968990bDK LIZ() {
        return this.LJ;
    }

    public final C2340011Gc0 LIZIZ() {
        return this.LIZLLL;
    }

    public final C2339981Gbx LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final List<C968990bDK> LJ() {
        return this.LJFF;
    }

    public C2339961Gbv(String str, C2339981Gbx c2339981Gbx, C2340011Gc0 c2340011Gc0, C2340011Gc0 c2340011Gc02, C968990bDK c968990bDK, List<C968990bDK> list, int i) {
        this.LIZ = str;
        this.LIZIZ = c2339981Gbx;
        this.LIZJ = c2340011Gc0;
        this.LIZLLL = c2340011Gc02;
        this.LJ = c968990bDK;
        this.LJFF = list;
        this.LJI = i;
    }
}
