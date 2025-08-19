package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.IndicatorInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yGf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855180yGf {

    @SerializedName("has_activity")
    public boolean LIZ;

    @SerializedName("user_type")
    public int LIZIZ;

    @SerializedName("exp_type")
    public int LIZJ;

    @SerializedName("has_top_redpack_entry")
    public boolean LIZLLL;

    @SerializedName("has_cell_entry")
    public boolean LJ;

    @SerializedName("has_action_bar_entry")
    public boolean LJFF;

    @SerializedName("indicator_info")
    public IndicatorInfo LJI;

    @SerializedName("cell_entry_enable_display")
    public int LJII;

    @SerializedName("invite_list_btn_info")
    public C1844390xzG LJIIIIZZ;

    @SerializedName("acb_template_key")
    public String LJIIIZ;

    public final String LIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final IndicatorInfo LJ() {
        return this.LJI;
    }

    public final C1844390xzG LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        if (this.LIZJ == 2) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int iHashCode;
        int iHashCode2;
        int i4 = 1231;
        if (this.LIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i5 = ((i * 31) + this.LIZIZ) * 31;
        if (this.LIZLLL) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i6 = (i5 + i2) * 31;
        if (this.LJ) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i7 = (i6 + i3) * 31;
        if (!this.LJFF) {
            i4 = 1237;
        }
        int i8 = (i7 + i4) * 31;
        IndicatorInfo indicatorInfo = this.LJI;
        int iHashCode3 = 0;
        if (indicatorInfo != null) {
            iHashCode = indicatorInfo.hashCode();
        } else {
            iHashCode = 0;
        }
        int i9 = (((i8 + iHashCode) * 31) + this.LJII) * 31;
        C1844390xzG c1844390xzG = this.LJIIIIZZ;
        if (c1844390xzG != null) {
            iHashCode2 = c1844390xzG.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i10 = (i9 + iHashCode2) * 31;
        String str = this.LJIIIZ;
        if (str != null) {
            iHashCode3 = str.hashCode();
        }
        return i10 + iHashCode3;
    }

    public final void LJIIIIZZ(String str) {
        this.LJIIIZ = str;
    }

    public final void LJIIIZ(IndicatorInfo indicatorInfo) {
        this.LJI = indicatorInfo;
    }

    public final void LJIIJ(C1844390xzG c1844390xzG) {
        this.LJIIIIZZ = c1844390xzG;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855180yGf)) {
            return false;
        }
        C1855180yGf c1855180yGf = (C1855180yGf) obj;
        if (this.LIZ == c1855180yGf.LIZ && this.LIZIZ == c1855180yGf.LIZIZ && this.LIZLLL == c1855180yGf.LIZLLL && this.LJ == c1855180yGf.LJ && this.LJFF == c1855180yGf.LJFF && Intrinsics.areEqual(this.LJI, c1855180yGf.LJI) && this.LJII == c1855180yGf.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1855180yGf.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1855180yGf.LJIIIZ)) {
            return true;
        }
        return false;
    }
}
