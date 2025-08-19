package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104950ekc {

    @SerializedName("do_task")
    public final C1104940ekb LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("sub_title")
    public final String LIZJ;

    @SerializedName("action_type")
    public final String LIZLLL;

    @SerializedName("sync_action")
    public final String LJ;

    @SerializedName("award_info")
    public final C1104960ekd LJFF;

    @SerializedName("button")
    public final C02IC LJI;

    @SerializedName("task_id")
    public final String LJII;

    @SerializedName("icon")
    public final String LJIIIIZZ;

    @SerializedName("popup_schema")
    public final String LJIIIZ;

    @SerializedName("message")
    public final String LJIIJ;

    @SerializedName("bubble_data")
    public final C1107550eoo LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104950ekc)) {
            return false;
        }
        C1104950ekc c1104950ekc = (C1104950ekc) obj;
        return Intrinsics.areEqual(this.LIZ, c1104950ekc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104950ekc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104950ekc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104950ekc.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104950ekc.LJ) && Intrinsics.areEqual(this.LJFF, c1104950ekc.LJFF) && Intrinsics.areEqual(this.LJI, c1104950ekc.LJI) && Intrinsics.areEqual(this.LJII, c1104950ekc.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1104950ekc.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1104950ekc.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1104950ekc.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1104950ekc.LJIIJJI);
    }

    public final int hashCode() {
        C1104940ekb c1104940ekb = this.LIZ;
        int iHashCode = (c1104940ekb == null ? 0 : c1104940ekb.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1104960ekd c1104960ekd = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1104960ekd == null ? 0 : c1104960ekd.hashCode())) * 31;
        C02IC c02ic = this.LJI;
        int iHashCode7 = (iHashCode6 + (c02ic == null ? 0 : c02ic.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        return ((iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.LJIIJJI.hashCode();
    }

    public final String toString() {
        return "CoinDoActionResp(doTask=" + this.LIZ + ", title=" + this.LIZIZ + ", subTitle=" + this.LIZJ + ", actionType=" + this.LIZLLL + ", syncAction=" + this.LJ + ", awardInfo=" + this.LJFF + ", button=" + this.LJI + ", taskId=" + this.LJII + ", icon=" + this.LJIIIIZZ + ", schema=" + this.LJIIIZ + ", message=" + this.LJIIJ + ", bubbleData=" + this.LJIIJJI + ')';
    }

    public final C1104960ekd LIZ() {
        return this.LJFF;
    }

    public final C1107550eoo LIZIZ() {
        return this.LJIIJJI;
    }

    public final C02IC LIZJ() {
        return this.LJI;
    }

    public final C1104940ekb LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJIIJ;
    }

    public final String LJI() {
        return this.LJIIIZ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public C1104950ekc(C1104940ekb c1104940ekb, String str, String str2, String str3, String str4, C1104960ekd c1104960ekd, C02IC c02ic, String str5, String str6, String str7, String str8, C1107550eoo bubbleData) {
        Intrinsics.checkNotNullParameter(bubbleData, "bubbleData");
        this.LIZ = c1104940ekb;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = c1104960ekd;
        this.LJI = c02ic;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = bubbleData;
    }
}
