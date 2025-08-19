package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341861Gez {

    @SerializedName("update_type")
    public final int LIZ;

    @SerializedName("push_time")
    public final long LIZIZ;

    @SerializedName("refresh_groupon_info")
    public final C777220UUb LIZJ;

    @SerializedName("updated_groupon_info_v2")
    public final C967870bBW LIZLLL;

    @SerializedName("draw_lottery_result")
    public final C968560bCd LJ;

    @SerializedName("life_lottery_draw")
    public final C968560bCd LJFF;

    @SerializedName("atmosphere_info")
    public final C2342461Gfx LJI;

    @SerializedName("agg_card_operate_info")
    public final C0A8R LJII;

    @SerializedName("card_ids")
    public final List<String> LJIIIIZZ;

    @SerializedName("refresh_single_card")
    public final boolean LJIIIZ;
    public String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341861Gez)) {
            return false;
        }
        C2341861Gez c2341861Gez = (C2341861Gez) obj;
        return this.LIZ == c2341861Gez.LIZ && this.LIZIZ == c2341861Gez.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2341861Gez.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2341861Gez.LIZLLL) && Intrinsics.areEqual(this.LJ, c2341861Gez.LJ) && Intrinsics.areEqual(this.LJFF, c2341861Gez.LJFF) && Intrinsics.areEqual(this.LJI, c2341861Gez.LJI) && Intrinsics.areEqual(this.LJII, c2341861Gez.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2341861Gez.LJIIIIZZ) && this.LJIIIZ == c2341861Gez.LJIIIZ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        C777220UUb c777220UUb = this.LIZJ;
        int iHashCode = (i2 + (c777220UUb == null ? 0 : c777220UUb.hashCode())) * 31;
        C967870bBW c967870bBW = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c967870bBW == null ? 0 : c967870bBW.hashCode())) * 31;
        C968560bCd c968560bCd = this.LJ;
        int iHashCode3 = (iHashCode2 + (c968560bCd == null ? 0 : c968560bCd.hashCode())) * 31;
        C968560bCd c968560bCd2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c968560bCd2 == null ? 0 : c968560bCd2.hashCode())) * 31;
        C2342461Gfx c2342461Gfx = this.LJI;
        int iHashCode5 = (iHashCode4 + (c2342461Gfx == null ? 0 : c2342461Gfx.hashCode())) * 31;
        C0A8R c0a8r = this.LJII;
        int iHashCode6 = (iHashCode5 + (c0a8r == null ? 0 : c0a8r.hashCode())) * 31;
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

    public final C2342461Gfx LIZ() {
        return this.LJI;
    }

    public final List<String> LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final C968560bCd LIZJ() {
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

    public final C967870bBW LJI() {
        return this.LIZLLL;
    }

    public C2341861Gez() {
        this(-1, -1L, null, null, null, null, null, null, null, false);
    }

    public C2341861Gez(int i, long j, C777220UUb c777220UUb, C967870bBW c967870bBW, C968560bCd c968560bCd, C968560bCd c968560bCd2, C2342461Gfx c2342461Gfx, C0A8R c0a8r, List<String> list, boolean z) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = c777220UUb;
        this.LIZLLL = c967870bBW;
        this.LJ = c968560bCd;
        this.LJFF = c968560bCd2;
        this.LJI = c2342461Gfx;
        this.LJII = c0a8r;
        this.LJIIIIZZ = list;
        this.LJIIIZ = z;
        this.LJIIJ = "";
    }
}
