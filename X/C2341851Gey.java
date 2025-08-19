package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341851Gey {

    @SerializedName("update_type")
    public final int LIZ;

    @SerializedName("push_time")
    public final long LIZIZ;

    @SerializedName("refresh_groupon_info")
    public final C777210UUa LIZJ;

    @SerializedName("updated_groupon_info_v2")
    public final C967860bBV LIZLLL;

    @SerializedName("draw_lottery_result")
    public final C968550bCc LJ;

    @SerializedName("life_lottery_draw")
    public final C968550bCc LJFF;

    @SerializedName("atmosphere_info")
    public final C2342451Gfw LJI;

    @SerializedName("agg_card_operate_info")
    public final C0A8Q LJII;

    @SerializedName("card_ids")
    public final List<String> LJIIIIZZ;

    @SerializedName("refresh_single_card")
    public final boolean LJIIIZ;
    public String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341851Gey)) {
            return false;
        }
        C2341851Gey c2341851Gey = (C2341851Gey) obj;
        return this.LIZ == c2341851Gey.LIZ && this.LIZIZ == c2341851Gey.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2341851Gey.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2341851Gey.LIZLLL) && Intrinsics.areEqual(this.LJ, c2341851Gey.LJ) && Intrinsics.areEqual(this.LJFF, c2341851Gey.LJFF) && Intrinsics.areEqual(this.LJI, c2341851Gey.LJI) && Intrinsics.areEqual(this.LJII, c2341851Gey.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2341851Gey.LJIIIIZZ) && this.LJIIIZ == c2341851Gey.LJIIIZ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        C777210UUa c777210UUa = this.LIZJ;
        int iHashCode = (i2 + (c777210UUa == null ? 0 : c777210UUa.hashCode())) * 31;
        C967860bBV c967860bBV = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c967860bBV == null ? 0 : c967860bBV.hashCode())) * 31;
        C968550bCc c968550bCc = this.LJ;
        int iHashCode3 = (iHashCode2 + (c968550bCc == null ? 0 : c968550bCc.hashCode())) * 31;
        C968550bCc c968550bCc2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c968550bCc2 == null ? 0 : c968550bCc2.hashCode())) * 31;
        C2342451Gfw c2342451Gfw = this.LJI;
        int iHashCode5 = (iHashCode4 + (c2342451Gfw == null ? 0 : c2342451Gfw.hashCode())) * 31;
        C0A8Q c0a8q = this.LJII;
        int iHashCode6 = (iHashCode5 + (c0a8q == null ? 0 : c0a8q.hashCode())) * 31;
        List<String> list = this.LJIIIIZZ;
        return ((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageBody(updateType=");
        sb.append(this.LIZ);
        sb.append(", pushTime=");
        sb.append(this.LIZIZ);
        sb.append(", refreshGrouponInfo=");
        sb.append(this.LIZJ);
        sb.append(", updatedGrouponInfoV2=");
        sb.append(this.LIZLLL);
        sb.append(", drawLotteryResult=");
        sb.append(this.LJ);
        sb.append(", lifeLotteryDraw=");
        sb.append(this.LJFF);
        sb.append(", atmosphereInfo=");
        sb.append(this.LJI);
        sb.append(", aggCardOperateInfo=");
        sb.append(this.LJII);
        sb.append(", cardIds=");
        sb.append(this.LJIIIIZZ);
        sb.append(", refreshSingleCard=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2342451Gfw LIZ() {
        return this.LJI;
    }

    public final List<String> LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final C968550bCc LIZJ() {
        return this.LJFF;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJIIIZ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final C967860bBV LJI() {
        return this.LIZLLL;
    }

    public C2341851Gey() {
        this(-1, -1L, null, null, null, null, null, null, null, false);
    }

    public C2341851Gey(int i, long j, C777210UUa c777210UUa, C967860bBV c967860bBV, C968550bCc c968550bCc, C968550bCc c968550bCc2, C2342451Gfw c2342451Gfw, C0A8Q c0a8q, List<String> list, boolean z) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = c777210UUa;
        this.LIZLLL = c967860bBV;
        this.LJ = c968550bCc;
        this.LJFF = c968550bCc2;
        this.LJI = c2342451Gfw;
        this.LJII = c0a8q;
        this.LJIIIIZZ = list;
        this.LJIIIZ = z;
        this.LJIIJ = "";
    }
}
