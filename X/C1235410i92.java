package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0i92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235410i92 extends C1235560i9H {

    @SerializedName("from_external_biz")
    public final String LJFF;

    @SerializedName("from_page")
    public final String LJI;

    @SerializedName("to_page")
    public final String LJII;

    @SerializedName("checkin_scheme")
    public final String LJIIIIZZ;

    @SerializedName("checkin_host")
    public final String LJIIIZ;

    @SerializedName("checkin_path")
    public final String LJIIJ;

    @SerializedName("checkin_query_keys")
    public String LJIIJJI;

    @SerializedName("checkin_query_infos")
    public String LJIIL;

    @SerializedName("checkin_query")
    public Map<String, String> LJIILIIL;

    @SerializedName("checkin_policy_name")
    public final String LJIILJJIL;

    @SerializedName("checkin_shield_action")
    public final String LJIILL;

    @SerializedName("checkin_action_result")
    public final String LJIILLIIL;

    @SerializedName("checkout_scheme")
    public final String LJIIZILJ;

    @SerializedName("checkout_host")
    public final String LJIJ;

    @SerializedName("checkout_path")
    public final String LJIJI;

    @SerializedName("checkout_query_keys")
    public String LJIJJ;

    @SerializedName("checkout_query_infos")
    public String LJIJJLI;

    @SerializedName("checkout_query")
    public Map<String, String> LJIL;

    @SerializedName("trace_risk")
    public final int LJJ;

    @SerializedName("checkout_policy_name")
    public final String LJJI;

    @SerializedName("checkout_shield_action")
    public final String LJJIFFI;

    @SerializedName("checkout_action_result")
    public final String LJJII;

    @SerializedName("from_calling_package")
    public final String LJJIII;

    @SerializedName("scene_result_name")
    public final String LJJIIJ;

    @SerializedName("scene_result_info")
    public final Map<String, Object> LJJIIJZLJL;

    @SerializedName("picked_params")
    public final List<String> LJJIIZ;

    @SerializedName("scene_self")
    public final Boolean LJJIIZI;

    @SerializedName("scene_stack")
    public final List<C1235330i8u> LJJIJ;

    @SerializedName("is_from_self")
    public final boolean LJJIJIIJI;

    @SerializedName("source")
    public final String LJJIJIIJIL;

    public final void LIZJ(Map<String, String> map) {
        this.LJIILIIL = map;
    }

    public final void LIZLLL(String str) {
        this.LJIIL = str;
    }

    public final void LJ(String str) {
        this.LJIIJJI = str;
    }

    public final void LJFF(Map<String, String> map) {
        this.LJIL = map;
    }

    public final void LJI(String str) {
        this.LJIJJLI = str;
    }

    public final void LJII(String str) {
        this.LJIJJ = str;
    }

    public C1235410i92(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Map<String, String> map2, int i, String str17, String str18, String str19, String str20, String str21, Map<String, ? extends Object> map3, List<String> list, Boolean bool, List<C1235330i8u> list2, boolean z, String str22, String str23, long j, String str24, long j2, String str25) {
        super(str23, j2, j, str24, str25);
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = str7;
        this.LJIIL = str8;
        this.LJIILIIL = map;
        this.LJIILJJIL = str9;
        this.LJIILL = str10;
        this.LJIILLIIL = str11;
        this.LJIIZILJ = str12;
        this.LJIJ = str13;
        this.LJIJI = str14;
        this.LJIJJ = str15;
        this.LJIJJLI = str16;
        this.LJIL = map2;
        this.LJJ = i;
        this.LJJI = str17;
        this.LJJIFFI = str18;
        this.LJJII = str19;
        this.LJJIII = str20;
        this.LJJIIJ = str21;
        this.LJJIIJZLJL = map3;
        this.LJJIIZ = list;
        this.LJJIIZI = bool;
        this.LJJIJ = list2;
        this.LJJIJIIJI = z;
        this.LJJIJIIJIL = str22;
    }
}
