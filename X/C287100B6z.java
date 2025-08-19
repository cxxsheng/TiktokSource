package X;

import com.bytedance.android.livesdkapi.depend.model.live.VerticalTypeInfo;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0B6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287100B6z {

    @SerializedName("origin_enter_from")
    public String LIZ;

    @SerializedName("enter_from")
    public String LIZIZ;

    @SerializedName("origin_enter_method")
    public String LIZJ;

    @SerializedName("enter_method")
    public String LIZLLL;

    @SerializedName("is_from_match_room")
    public boolean LJ;

    @SerializedName("room_id")
    public String LJFF;

    @SerializedName("should_show_follow_default_tab")
    public boolean LJI;

    @SerializedName("is_personal_recommend_switch_on")
    public boolean LJII;

    @SerializedName("is_pad")
    public boolean LJIIIIZZ;

    @SerializedName("is_landscape")
    public boolean LJIIIZ;

    @SerializedName("is_from_nearby_tv")
    public boolean LJIIJ;

    @SerializedName("city_code")
    public String LJIIJJI;

    @SerializedName("city_name")
    public String LJIIL;

    @SerializedName("nearby_city_code")
    public String LJIILIIL;

    @SerializedName("viewed_room_details")
    public String LJIILJJIL;

    @SerializedName("viewed_history")
    public String LJIILL;

    @SerializedName("vertical_type_info")
    public VerticalTypeInfo LJIILLIIL;

    @SerializedName("has_vs_program_entrance")
    public boolean LJIIZILJ;

    @SerializedName("insert_room_reason")
    public Integer LJIJ;

    @SerializedName("default_tab_id")
    public Long LJIJI;

    @SerializedName("cover_content_category")
    public String LJIJJ;

    @SerializedName("smart_client_preload")
    public boolean LJIJJLI;

    @SerializedName("init_timestamp")
    public long LJIL;

    public C287100B6z() {
        this(null, null, null, null, false, null, false, false, false, false, false, null, null, null, null, null, null, false, null, null, null, false, 0L);
    }

    public C287100B6z(String str, String str2, String str3, String str4, boolean z, String str5, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str6, String str7, String str8, String str9, String str10, VerticalTypeInfo verticalTypeInfo, boolean z7, Integer num, Long l, String str11, boolean z8, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = z;
        this.LJFF = str5;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = z5;
        this.LJIIJ = z6;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
        this.LJIILIIL = str8;
        this.LJIILJJIL = str9;
        this.LJIILL = str10;
        this.LJIILLIIL = verticalTypeInfo;
        this.LJIIZILJ = z7;
        this.LJIJ = num;
        this.LJIJI = l;
        this.LJIJJ = str11;
        this.LJIJJLI = z8;
        this.LJIL = j;
    }
}
