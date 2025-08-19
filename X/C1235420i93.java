package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0i93, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235420i93 extends C1235560i9H {

    @SerializedName("checkin_scheme")
    public final String LJFF;

    @SerializedName("checkin_host")
    public final String LJI;

    @SerializedName("checkin_path")
    public final String LJII;

    @SerializedName("checkin_query_keys")
    public String LJIIIIZZ;

    @SerializedName("checkin_query_infos")
    public String LJIIIZ;

    @SerializedName("checkin_query")
    public Map<String, String> LJIIJ;

    @SerializedName("checkin_policy_name")
    public final String LJIIJJI;

    @SerializedName("checkin_shield_action")
    public final String LJIIL;

    @SerializedName("platform")
    public final String LJIILIIL;

    @SerializedName("container")
    public final String LJIILJJIL;

    @SerializedName("biz_tag")
    public final String LJIILL;

    @SerializedName("from_3rd")
    public final boolean LJIILLIIL;

    @SerializedName("seclink_installed")
    public final boolean LJIIZILJ;

    @SerializedName("seclink_risk")
    public final int LJIJ;

    @SerializedName("hybrid_action")
    public final String LJIJI;

    @SerializedName("hybrid_seclink_newly_installed")
    public final int LJIJJ;

    @SerializedName("hybrid_strategy")
    public final String LJIJJLI;

    @SerializedName("hybrid_seclink_scene")
    public final String LJIL;

    @SerializedName("seclink_middle_page")
    public final int LJJ;

    @SerializedName("hybrid_method")
    public final String LJJI;

    public final void LIZJ(Map<String, String> map) {
        this.LJIIJ = map;
    }

    public final void LIZLLL(String str) {
        this.LJIIIZ = str;
    }

    public final void LJ(String str) {
        this.LJIIIIZZ = str;
    }

    public C1235420i93(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7, String str8, String str9, String str10, boolean z, boolean z2, int i, String str11, int i2, String str12, String str13, int i3, String str14, String str15, long j, String str16, long j2) {
        super(str15, j2, j, str16, "");
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = map;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
        this.LJIILIIL = str8;
        this.LJIILJJIL = str9;
        this.LJIILL = str10;
        this.LJIILLIIL = z;
        this.LJIIZILJ = z2;
        this.LJIJ = i;
        this.LJIJI = str11;
        this.LJIJJ = i2;
        this.LJIJJLI = str12;
        this.LJIL = str13;
        this.LJJ = i3;
        this.LJJI = str14;
    }
}
