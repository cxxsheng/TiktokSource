package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IWX, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IWX {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("bottom_interactive")
    public final int LIZIZ;

    @SerializedName("entrance_in_panel")
    public final int LIZJ;

    @SerializedName("entrance_in_marquee")
    public final int LIZLLL;

    @SerializedName("entrance_replace_marquee")
    public final int LJ;

    @SerializedName("entrance_bottom_action")
    public final int LJFF;

    @SerializedName("entrance_show_delay")
    public final int LJI;

    @SerializedName("bottom_action_priority")
    public final int LJII;

    @SerializedName("nav_bar_anim")
    public int LJIIIIZZ;

    @SerializedName("menu_search_entrance")
    public int LJIIIZ;

    @SerializedName("menu_forward_entrance")
    public int LJIIJ;

    @SerializedName("long_press_panel_aitext_entrance_title")
    public String LJIIJJI;

    @SerializedName("aitext_panel_title")
    public String LJIIL;

    @SerializedName("aitext_panel_text_area_bottom_tips")
    public String LJIILIIL;

    @SerializedName("forward_sentence_title")
    public String LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IWX)) {
            return false;
        }
        C1IWX c1iwx = (C1IWX) obj;
        return this.LIZ == c1iwx.LIZ && this.LIZIZ == c1iwx.LIZIZ && this.LIZJ == c1iwx.LIZJ && this.LIZLLL == c1iwx.LIZLLL && this.LJ == c1iwx.LJ && this.LJFF == c1iwx.LJFF && this.LJI == c1iwx.LJI && this.LJII == c1iwx.LJII && this.LJIIIIZZ == c1iwx.LJIIIIZZ && this.LJIIIZ == c1iwx.LJIIIZ && this.LJIIJ == c1iwx.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1iwx.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1iwx.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1iwx.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1iwx.LJIILJJIL);
    }

    public final int hashCode() {
        int i = ((((((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31;
        String str = this.LJIIJJI;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILIIL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIILJJIL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "Config(enable=" + this.LIZ + ", bottomInteractive=" + this.LIZIZ + ", entranceInPanel=" + this.LIZJ + ", entranceInMarquee=" + this.LIZLLL + ", entranceReplaceMarquee=" + this.LJ + ", entranceInBottomAction=" + this.LJFF + ", entranceShowDelay=" + this.LJI + ", bottomActionPriority=" + this.LJII + ", navBarAnimation=" + this.LJIIIIZZ + ", menuSearchEntrance=" + this.LJIIIZ + ", menuForwardEntrance=" + this.LJIIJ + ", lppAITextEntranceTitle=" + this.LJIIJJI + ", aiTextPanelTitle=" + this.LJIIL + ", aiTextPanelBottomTips=" + this.LJIILIIL + ", forwardSentenceTitle=" + this.LJIILJJIL + ')';
    }

    public final String LIZ() {
        return this.LJIILIIL;
    }

    public final String LIZIZ() {
        return this.LJIIL;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }

    public final String LJIIJ() {
        return this.LJIILJJIL;
    }

    public final String LJIIJJI() {
        return this.LJIIJJI;
    }

    public final int LJIIL() {
        return this.LJIIJ;
    }

    public final int LJIILIIL() {
        return this.LJIIIZ;
    }

    public C1IWX() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null);
    }

    public C1IWX(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, String str, String str2, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = i9;
        this.LJIIIZ = i10;
        this.LJIIJ = i11;
        this.LJIIJJI = str;
        this.LJIIL = str2;
        this.LJIILIIL = str3;
        this.LJIILJJIL = str4;
    }
}
