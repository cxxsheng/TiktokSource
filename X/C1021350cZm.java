package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021350cZm {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("creation_id")
    public final String LIZIZ;

    @SerializedName("type")
    public final String LIZJ;

    @SerializedName("level")
    public final int LIZLLL;

    @SerializedName("duration")
    public final int LJ;

    @SerializedName("style")
    public final Integer LJFF;

    @SerializedName("resource")
    public final C409410Fui LJI;

    @SerializedName("cache")
    public final C1021540ca5 LJII;

    @SerializedName("rid")
    public final String LJIIIIZZ;

    @SerializedName("pitaya_trace_id")
    public final String LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIJ;

    @SerializedName("server_extra")
    public final String LJIIJJI;

    @SerializedName("trace_extra")
    public final String LJIIL;

    @SerializedName("strategies")
    public final List<C1790480waJ> LJIILIIL;

    @SerializedName("ui_show_style")
    public Integer LJIILJJIL;

    @SerializedName("showing_state")
    public int LJIILL;

    @SerializedName("valid_time")
    public final long LJIILLIIL;

    @SerializedName("red_dot_remove_timestamp")
    public final long LJIIZILJ;

    @SerializedName("dot_downgrade_time")
    public final long LJIJ;

    @SerializedName("limit_uid")
    public final String LJIJI;

    @SerializedName("limit_did")
    public final String LJIJJ;

    @SerializedName("not_remove_badge_user_change")
    public final int LJIJJLI;

    @SerializedName("skip_if_pre_block")
    public final int LJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021350cZm)) {
            return false;
        }
        C1021350cZm c1021350cZm = (C1021350cZm) obj;
        return Intrinsics.areEqual(this.LIZ, c1021350cZm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1021350cZm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1021350cZm.LIZJ) && this.LIZLLL == c1021350cZm.LIZLLL && this.LJ == c1021350cZm.LJ && Intrinsics.areEqual(this.LJFF, c1021350cZm.LJFF) && Intrinsics.areEqual(this.LJI, c1021350cZm.LJI) && Intrinsics.areEqual(this.LJII, c1021350cZm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1021350cZm.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1021350cZm.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1021350cZm.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1021350cZm.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1021350cZm.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1021350cZm.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1021350cZm.LJIILJJIL) && this.LJIILL == c1021350cZm.LJIILL && this.LJIILLIIL == c1021350cZm.LJIILLIIL && this.LJIIZILJ == c1021350cZm.LJIIZILJ && this.LJIJ == c1021350cZm.LJIJ && Intrinsics.areEqual(this.LJIJI, c1021350cZm.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1021350cZm.LJIJJ) && this.LJIJJLI == c1021350cZm.LJIJJLI && this.LJIL == c1021350cZm.LJIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        Integer num = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        C409410Fui c409410Fui = this.LJI;
        int iHashCode5 = (iHashCode4 + (c409410Fui == null ? 0 : c409410Fui.hashCode())) * 31;
        C1021540ca5 c1021540ca5 = this.LJII;
        int iHashCode6 = (iHashCode5 + (c1021540ca5 == null ? 0 : c1021540ca5.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<C1790480waJ> list = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LJIILJJIL;
        int iHashCode13 = (((iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LJIILL) * 31;
        long j = this.LJIILLIIL;
        int i = (iHashCode13 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIIZILJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str9 = this.LJIJI;
        int iHashCode14 = (i3 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIJJ;
        return ((((iHashCode14 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.LJIJJLI) * 31) + this.LJIL;
    }

    public final String toString() {
        return "MsgReachComponent(id=" + this.LIZ + ", creationId=" + this.LIZIZ + ", type=" + this.LIZJ + ", level=" + this.LIZLLL + ", duration=" + this.LJ + ", style=" + this.LJFF + ", resource=" + this.LJI + ", cacheConfig=" + this.LJII + ", rId=" + this.LJIIIIZZ + ", ptaId=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ", serverExtra=" + this.LJIIJJI + ", mobExtra=" + this.LJIIL + ", strategies=" + this.LJIILIIL + ", uiShowStyle=" + this.LJIILJJIL + ", showingState=" + this.LJIILL + ", validTime=" + this.LJIILLIIL + ", redDotRemoveTimestamp=" + this.LJIIZILJ + ", dotDowngradeTime=" + this.LJIJ + ", limitUid=" + this.LJIJI + ", limitDid=" + this.LJIJJ + ", notRemoveBadgeUserChange=" + this.LJIJJLI + ", skipIfPreBlock=" + this.LJIL + ')';
    }

    public final C1021540ca5 LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LJIJ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJIJJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIJI;
    }

    public final String LJIIIZ() {
        return this.LJIIL;
    }

    public final int LJIIJ() {
        return this.LJIJJLI;
    }

    public final String LJIIJJI() {
        return this.LJIIIZ;
    }

    public final String LJIIL() {
        return this.LJIIIIZZ;
    }

    public final long LJIILIIL() {
        return this.LJIIZILJ;
    }

    public final C409410Fui LJIILJJIL() {
        return this.LJI;
    }

    public final int LJIILL() {
        return this.LJIL;
    }

    public final List<C1790480waJ> LJIILLIIL() {
        return this.LJIILIIL;
    }

    public final Integer LJIIZILJ() {
        return this.LJFF;
    }

    public final String LJIJ() {
        return this.LIZJ;
    }

    public final Integer LJIJI() {
        return this.LJIILJJIL;
    }

    public final long LJIJJ() {
        return this.LJIILLIIL;
    }

    public C1021350cZm() {
        this(null, null, null, 0, 0, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, null, null, 0, 0);
    }

    public final void LJIJJLI(int i) {
        this.LJIILL = i;
    }

    public final void LJIL(Integer num) {
        this.LJIILJJIL = num;
    }

    public final C1021060cZJ LJJ(AbstractC1021500ca1 trigger, String tabId, String str, Object mrContextRef) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        String str3 = this.LIZ;
        if (str3 == null) {
            return null;
        }
        int i = this.LIZLLL;
        String str4 = this.LJIIJ;
        if (str2 == null) {
            str2 = "";
        }
        return new C1021060cZJ(str3, i, str4, str2, tabId, this, trigger, mrContextRef);
    }

    public C1021350cZm(String str, String str2, @MsgReachType String str3, int i, int i2, Integer num, C409410Fui c409410Fui, C1021540ca5 c1021540ca5, String str4, String str5, String str6, String str7, String str8, List<C1790480waJ> list, Integer num2, int i3, long j, long j2, long j3, String str9, String str10, int i4, int i5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = num;
        this.LJI = c409410Fui;
        this.LJII = c1021540ca5;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = str7;
        this.LJIIL = str8;
        this.LJIILIIL = list;
        this.LJIILJJIL = num2;
        this.LJIILL = i3;
        this.LJIILLIIL = j;
        this.LJIIZILJ = j2;
        this.LJIJ = j3;
        this.LJIJI = str9;
        this.LJIJJ = str10;
        this.LJIJJLI = i4;
        this.LJIL = i5;
    }
}
