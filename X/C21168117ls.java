package X;

import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.CustomChargeDeal;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21168117ls {

    @SerializedName("request_page")
    public final String LIZ;

    @SerializedName("charge_reason")
    public final String LIZIZ;

    @SerializedName("event_module")
    public final String LIZJ;

    @SerializedName("is_recommend")
    public final Integer LIZLLL;

    @SerializedName("source")
    public final Integer LJ;

    @SerializedName("business_scene")
    public final Integer LJFF;

    @SerializedName("common_diamond")
    public final ChargeDeal LJI;

    @SerializedName("customized_diamond")
    public final CustomChargeDeal LJII;

    @SerializedName("custom_price")
    public final long LJIIIIZZ;

    @SerializedName("args")
    public C21169517m6 LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJIIJ;

    @SerializedName("guide_source")
    public final String LJIIJJI;

    @SerializedName("recharge_channel")
    public final C21176317nC LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21168117ls)) {
            return false;
        }
        C21168117ls c21168117ls = (C21168117ls) obj;
        return Intrinsics.areEqual(this.LIZ, c21168117ls.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21168117ls.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21168117ls.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21168117ls.LIZLLL) && Intrinsics.areEqual(this.LJ, c21168117ls.LJ) && Intrinsics.areEqual(this.LJFF, c21168117ls.LJFF) && Intrinsics.areEqual(this.LJI, c21168117ls.LJI) && Intrinsics.areEqual(this.LJII, c21168117ls.LJII) && this.LJIIIIZZ == c21168117ls.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c21168117ls.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c21168117ls.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c21168117ls.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c21168117ls.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        ChargeDeal chargeDeal = this.LJI;
        int iHashCode7 = (iHashCode6 + (chargeDeal == null ? 0 : chargeDeal.hashCode())) * 31;
        CustomChargeDeal customChargeDeal = this.LJII;
        int iHashCode8 = customChargeDeal == null ? 0 : customChargeDeal.hashCode();
        long j = this.LJIIIIZZ;
        int i = (((iHashCode7 + iHashCode8) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        C21169517m6 c21169517m6 = this.LJIIIZ;
        int iHashCode9 = (i + (c21169517m6 == null ? 0 : c21169517m6.hashCode())) * 31;
        Map<String, String> map = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C21176317nC c21176317nC = this.LJIIL;
        return iHashCode11 + (c21176317nC != null ? c21176317nC.hashCode() : 0);
    }

    public final String toString() {
        return "Param(requestPage=" + this.LIZ + ", chargeReason=" + this.LIZIZ + ", eventModule=" + this.LIZJ + ", isRecommend=" + this.LIZLLL + ", chargeOrderSource=" + this.LJ + ", businessScene=" + this.LJFF + ", diamondData=" + this.LJI + ", customizedDiamond=" + this.LJII + ", customPrice=" + this.LJIIIIZZ + ", args=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ", guideSource=" + this.LJIIJJI + ", rechargeChannel=" + this.LJIIL + ')';
    }

    public final C21169517m6 LIZ() {
        return this.LJIIIZ;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LJIIIIZZ;
    }

    public final CustomChargeDeal LJFF() {
        return this.LJII;
    }

    public final ChargeDeal LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final Map<String, String> LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final C21176317nC LJIIJ() {
        return this.LJIIL;
    }

    public final String LJIIJJI() {
        return this.LIZ;
    }

    public final Integer LJIIL() {
        return this.LIZLLL;
    }

    public C21168117ls(String requestPage, String str, String str2, Integer num, Integer num2, Integer num3, ChargeDeal chargeDeal, CustomChargeDeal customChargeDeal, long j, C21169517m6 c21169517m6, Map<String, String> map, String str3, C21176317nC c21176317nC) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.LIZ = requestPage;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = chargeDeal;
        this.LJII = customChargeDeal;
        this.LJIIIIZZ = j;
        this.LJIIIZ = c21169517m6;
        this.LJIIJ = map;
        this.LJIIJJI = str3;
        this.LJIIL = c21176317nC;
    }
}
