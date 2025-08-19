package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339971Gbw {

    @SerializedName("play_share_id")
    public final String LIZ;

    @SerializedName("play_info")
    public final C2339991Gby LIZIZ;

    @SerializedName("master_coupon")
    public final C2340021Gc1 LIZJ;

    @SerializedName("guest_coupon")
    public final C2340021Gc1 LIZLLL;

    @SerializedName("from_user")
    public final C968970bDI LJ;

    @SerializedName("to_user")
    public final List<C968970bDI> LJFF;

    @SerializedName("status")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2339971Gbw)) {
            return false;
        }
        C2339971Gbw c2339971Gbw = (C2339971Gbw) obj;
        return Intrinsics.areEqual(this.LIZ, c2339971Gbw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2339971Gbw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2339971Gbw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2339971Gbw.LIZLLL) && Intrinsics.areEqual(this.LJ, c2339971Gbw.LJ) && Intrinsics.areEqual(this.LJFF, c2339971Gbw.LJFF) && this.LJI == c2339971Gbw.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2339991Gby c2339991Gby = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2339991Gby == null ? 0 : c2339991Gby.hashCode())) * 31;
        C2340021Gc1 c2340021Gc1 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2340021Gc1 == null ? 0 : c2340021Gc1.hashCode())) * 31;
        C2340021Gc1 c2340021Gc12 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2340021Gc12 == null ? 0 : c2340021Gc12.hashCode())) * 31;
        C968970bDI c968970bDI = this.LJ;
        int iHashCode5 = (iHashCode4 + (c968970bDI == null ? 0 : c968970bDI.hashCode())) * 31;
        List<C968970bDI> list = this.LJFF;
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

    public final C2339991Gby LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public C2339971Gbw(String str, C2339991Gby c2339991Gby, C2340021Gc1 c2340021Gc1, C2340021Gc1 c2340021Gc12, C968970bDI c968970bDI, List<C968970bDI> list, int i) {
        this.LIZ = str;
        this.LIZIZ = c2339991Gby;
        this.LIZJ = c2340021Gc1;
        this.LIZLLL = c2340021Gc12;
        this.LJ = c968970bDI;
        this.LJFF = list;
        this.LJI = i;
    }
}
