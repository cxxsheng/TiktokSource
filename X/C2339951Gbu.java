package X;

import com.bytedance.locallife.live.lifemodel.PlayInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gbu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339951Gbu {

    @SerializedName("play_share_id")
    public final String LIZ;

    @SerializedName("play_info")
    public final PlayInfo LIZIZ;

    @SerializedName("master_coupon")
    public final C2340001Gbz LIZJ;

    @SerializedName("guest_coupon")
    public final C2340001Gbz LIZLLL;

    @SerializedName("from_user")
    public final C968980bDJ LJ;

    @SerializedName("to_user")
    public final List<C968980bDJ> LJFF;

    @SerializedName("status")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2339951Gbu)) {
            return false;
        }
        C2339951Gbu c2339951Gbu = (C2339951Gbu) obj;
        return Intrinsics.areEqual(this.LIZ, c2339951Gbu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2339951Gbu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2339951Gbu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2339951Gbu.LIZLLL) && Intrinsics.areEqual(this.LJ, c2339951Gbu.LJ) && Intrinsics.areEqual(this.LJFF, c2339951Gbu.LJFF) && this.LJI == c2339951Gbu.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PlayInfo playInfo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (playInfo == null ? 0 : playInfo.hashCode())) * 31;
        C2340001Gbz c2340001Gbz = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2340001Gbz == null ? 0 : c2340001Gbz.hashCode())) * 31;
        C2340001Gbz c2340001Gbz2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2340001Gbz2 == null ? 0 : c2340001Gbz2.hashCode())) * 31;
        C968980bDJ c968980bDJ = this.LJ;
        int iHashCode5 = (iHashCode4 + (c968980bDJ == null ? 0 : c968980bDJ.hashCode())) * 31;
        List<C968980bDJ> list = this.LJFF;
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

    public final C968980bDJ LIZ() {
        return this.LJ;
    }

    public final C2340001Gbz LIZIZ() {
        return this.LIZLLL;
    }

    public final PlayInfo LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final List<C968980bDJ> LJ() {
        return this.LJFF;
    }

    public C2339951Gbu(String str, PlayInfo playInfo, C2340001Gbz c2340001Gbz, C2340001Gbz c2340001Gbz2, C968980bDJ c968980bDJ, List<C968980bDJ> list, int i) {
        this.LIZ = str;
        this.LIZIZ = playInfo;
        this.LIZJ = c2340001Gbz;
        this.LIZLLL = c2340001Gbz2;
        this.LJ = c968980bDJ;
        this.LJFF = list;
        this.LJI = i;
    }
}
