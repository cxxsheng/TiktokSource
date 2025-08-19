package X;

import com.bytedance.android.livesdkapi.depend.model.CustomChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.IChargeDeal;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21167117li {

    @SerializedName("diamond_data")
    public final IChargeDeal LIZ;

    @SerializedName("customized_diamonds")
    public final List<CustomChargeDeal> LIZIZ;

    @SerializedName("room_id")
    public final long LIZJ;

    @SerializedName("request_page")
    public final String LIZLLL;

    @SerializedName("charge_reason")
    public final String LJ;

    @SerializedName("charge_scene")
    public final String LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJI;

    @SerializedName("previous_gift_id")
    public final long LJII;

    @SerializedName("previous_gift_money")
    public final long LJIIIIZZ;

    @SerializedName("previous_pay_money")
    public final long LJIIIZ;

    @SerializedName("money_diff")
    public final long LJIIJ;

    @SerializedName("previous_gift_type")
    public final String LJIIJJI;

    @SerializedName("recommend_package")
    public final int LJIIL;

    @SerializedName("is_recommend_package")
    public final boolean LJIILIIL;

    @SerializedName("event_module")
    public final String LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21167117li)) {
            return false;
        }
        C21167117li c21167117li = (C21167117li) obj;
        return Intrinsics.areEqual(this.LIZ, c21167117li.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21167117li.LIZIZ) && this.LIZJ == c21167117li.LIZJ && Intrinsics.areEqual(this.LIZLLL, c21167117li.LIZLLL) && Intrinsics.areEqual(this.LJ, c21167117li.LJ) && Intrinsics.areEqual(this.LJFF, c21167117li.LJFF) && Intrinsics.areEqual(this.LJI, c21167117li.LJI) && this.LJII == c21167117li.LJII && this.LJIIIIZZ == c21167117li.LJIIIIZZ && this.LJIIIZ == c21167117li.LJIIIZ && this.LJIIJ == c21167117li.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c21167117li.LJIIJJI) && this.LJIIL == c21167117li.LJIIL && this.LJIILIIL == c21167117li.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c21167117li.LJIILJJIL);
    }

    public final int hashCode() {
        IChargeDeal iChargeDeal = this.LIZ;
        int iHashCode = (iChargeDeal == null ? 0 : iChargeDeal.hashCode()) * 31;
        List<CustomChargeDeal> list = this.LIZIZ;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        long j = this.LIZJ;
        int iHashCode3 = (((((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        Map<String, String> map = this.LJI;
        int iHashCode4 = map != null ? map.hashCode() : 0;
        long j2 = this.LJII;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIIIIZZ;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIIZ;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIIJ;
        return ((((((((i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL.hashCode();
    }

    public final String toString() {
        return "Param(diamondData=" + this.LIZ + ", customizedDiamonds=" + this.LIZIZ + ", roomId=" + this.LIZJ + ", requestPage=" + this.LIZLLL + ", chargeReason=" + this.LJ + ", chargeScene=" + this.LJFF + ", extra=" + this.LJI + ", previousGiftId=" + this.LJII + ", previousGiftMoney=" + this.LJIIIIZZ + ", previousPayMoney=" + this.LJIIIZ + ", moneyDiff=" + this.LJIIJ + ", previousGiftType=" + this.LJIIJJI + ", recommendPackage=" + this.LJIIL + ", isRecommendPackage=" + this.LJIILIIL + ", eventModule=" + this.LJIILJJIL + ')';
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final List<CustomChargeDeal> LIZJ() {
        return this.LIZIZ;
    }

    public final IChargeDeal LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJIILJJIL;
    }

    public final Map<String, String> LJFF() {
        return this.LJI;
    }

    public final long LJI() {
        return this.LJIIJ;
    }

    public final long LJII() {
        return this.LJII;
    }

    public final long LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final long LJIIJ() {
        return this.LJIIIZ;
    }

    public final int LJIIJJI() {
        return this.LJIIL;
    }

    public final String LJIIL() {
        return this.LIZLLL;
    }

    public final boolean LJIILIIL() {
        return this.LJIILIIL;
    }

    public C21167117li() {
        this(null, null, 0L, "", "", "", null, 0L, 0L, 0L, 0L, "", 0, true, "recommend");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21167117li(IChargeDeal iChargeDeal, List<? extends CustomChargeDeal> list, long j, String requestPage, String chargeReason, String chargeScene, Map<String, String> map, long j2, long j3, long j4, long j5, String previousGiftType, int i, boolean z, String eventModule) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(chargeReason, "chargeReason");
        Intrinsics.checkNotNullParameter(chargeScene, "chargeScene");
        Intrinsics.checkNotNullParameter(previousGiftType, "previousGiftType");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        this.LIZ = iChargeDeal;
        this.LIZIZ = list;
        this.LIZJ = j;
        this.LIZLLL = requestPage;
        this.LJ = chargeReason;
        this.LJFF = chargeScene;
        this.LJI = map;
        this.LJII = j2;
        this.LJIIIIZZ = j3;
        this.LJIIIZ = j4;
        this.LJIIJ = j5;
        this.LJIIJJI = previousGiftType;
        this.LJIIL = i;
        this.LJIILIIL = z;
        this.LJIILJJIL = eventModule;
    }
}
