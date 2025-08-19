package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03uR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1034803uR {

    @SerializedName("has_next")
    public final int LIZ;

    @SerializedName("next_cycle_time")
    public final Long LIZIZ;

    @SerializedName("next_token")
    public final String LIZJ;

    @SerializedName("gold_amount")
    public final Integer LIZLLL;

    @SerializedName("bubble")
    public final C1107550eoo LJ;

    @SerializedName("toast")
    public final C1106630enK LJFF;

    @SerializedName("pendant_update")
    public final Boolean LJI;

    @SerializedName("coin_pendant_conf")
    public final CoinPendantConf LJII;

    @SerializedName("prompts")
    public final String LJIIIIZZ;

    @SerializedName("delay_task_list")
    public final List<Object> LJIIIZ;

    @SerializedName("delay_request_interval")
    public final Long LJIIJ;

    @SerializedName("live_block_config")
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1034803uR)) {
            return false;
        }
        C1034803uR c1034803uR = (C1034803uR) obj;
        return this.LIZ == c1034803uR.LIZ && Intrinsics.areEqual(this.LIZIZ, c1034803uR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1034803uR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1034803uR.LIZLLL) && Intrinsics.areEqual(this.LJ, c1034803uR.LJ) && Intrinsics.areEqual(this.LJFF, c1034803uR.LJFF) && Intrinsics.areEqual(this.LJI, c1034803uR.LJI) && Intrinsics.areEqual(this.LJII, c1034803uR.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1034803uR.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1034803uR.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1034803uR.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1034803uR.LJIIJJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Long l = this.LIZIZ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C1107550eoo c1107550eoo = this.LJ;
        int iHashCode4 = (iHashCode3 + (c1107550eoo == null ? 0 : c1107550eoo.hashCode())) * 31;
        C1106630enK c1106630enK = this.LJFF;
        int iHashCode5 = (iHashCode4 + (c1106630enK == null ? 0 : c1106630enK.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        CoinPendantConf coinPendantConf = this.LJII;
        int iHashCode7 = (iHashCode6 + (coinPendantConf == null ? 0 : coinPendantConf.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Object> list = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        Long l2 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        return iHashCode10 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "CoinTaskData(hasNext=" + this.LIZ + ", nextCycleTime=" + this.LIZIZ + ", nextToken=" + this.LIZJ + ", goldAmount=" + this.LIZLLL + ", coinBubbleData=" + this.LJ + ", coinToast=" + this.LJFF + ", pendantUpdate=" + this.LJI + ", coinPendantConf=" + this.LJII + ", prompts=" + this.LJIIIIZZ + ", delayTaskList=" + this.LJIIIZ + ", delayRequestInterval=" + this.LJIIJ + ", liveBlockConfig=" + this.LJIIJJI + ')';
    }

    public final C1107550eoo LIZ() {
        return this.LJ;
    }

    public final CoinPendantConf LIZIZ() {
        return this.LJII;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJIIJJI;
    }

    public final Long LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final Boolean LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C1034803uR() {
        this(0, 0L, "", 0, null, null, Boolean.FALSE, null, null, null, null, null);
    }

    public C1034803uR(int i, Long l, String str, Integer num, C1107550eoo c1107550eoo, C1106630enK c1106630enK, Boolean bool, CoinPendantConf coinPendantConf, String str2, List<Object> list, Long l2, String str3) {
        this.LIZ = i;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = c1107550eoo;
        this.LJFF = c1106630enK;
        this.LJI = bool;
        this.LJII = coinPendantConf;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = list;
        this.LJIIJ = l2;
        this.LJIIJJI = str3;
    }
}
