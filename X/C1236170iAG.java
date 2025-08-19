package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236170iAG {
    public final transient Map<String, Object> LIZ = new LinkedHashMap();

    @SerializedName("version")
    public final int LIZIZ;

    @SerializedName("event_name")
    public final String LIZJ;

    @SerializedName("hook_method")
    public final String LIZLLL;

    @SerializedName("thread_name")
    public final String LJ;

    @SerializedName("process_name")
    public final String LJFF;

    @SerializedName("happens_time")
    public final long LJI;

    @SerializedName("sec_result_level")
    public final int LJII;

    @SerializedName("sec_result_action")
    public final String LJIIIIZZ;

    @SerializedName("current_page")
    public final String LJIIIZ;

    @SerializedName("foreground_page_list")
    public final String LJIIJ;

    @SerializedName("hybrid_page_id")
    public String LJIIJJI;

    @SerializedName("hybrid_page_type")
    public final String LJIIL;

    @SerializedName("cert_token")
    public final String LJIILIIL;

    @SerializedName("guess_package")
    public final String LJIILJJIL;

    @SerializedName("jump_url")
    public final String LJIILL;

    @SerializedName("jump_url_scheme")
    public final String LJIILLIIL;

    @SerializedName("jump_url_host")
    public final String LJIIZILJ;

    @SerializedName("jump_action")
    public final String LJIJ;

    @SerializedName("traffic_data_type")
    public final String LJIJI;

    @SerializedName("traffic_category")
    public final String LJIJJ;

    @SerializedName("jump_class")
    public final String LJIJJLI;

    @SerializedName("extra_data")
    public final Map<String, Object> LJIL;

    @SerializedName("perf_global_ct")
    public final Long LJJ;

    @SerializedName("stack_trace")
    public final String LJJI;

    @SerializedName("popup_action")
    public String LJJIFFI;

    @SerializedName("hit_scene")
    public String LJJII;

    @SerializedName("ug_last_id")
    public String LJJIII;

    @SerializedName("ug_present_id")
    public String LJJIIJ;

    public final Map<String, String> LIZIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("event_name", this.LIZJ), TuplesKt.to("sec_result_action", this.LJIIIIZZ), TuplesKt.to("sec_result_level", String.valueOf(this.LJII)), TuplesKt.to("cert_token", String.valueOf(this.LJIILIIL)));
    }

    public final JSONObject LIZJ() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject(C1242220iK1.LIZJ(this));
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        if (AppMonitor.INSTANCE.isAppBackground()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("self_enter_background", str);
        Boolean bool = C1236620iAz.LIZJ;
        if (bool != null) {
            jSONObject.put("jump_global_switch", bool.booleanValue() ? 1 : 0);
        }
        return jSONObject;
    }

    public final void LIZ(Map<String, ? extends Object> map) {
        String string;
        Object obj;
        this.LIZ.put("business_info", C1242220iK1.LIZJ(map));
        if (map != null && (obj = map.get("__CONTAINER_LOAD_URL__")) != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        this.LJIIJJI = string;
    }

    public C1236170iAG(int i, String str, String str2, String str3, String str4, long j, int i2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, Map<String, ? extends Object> map, Long l, String str19, String str20, String str21, String str22, String str23) {
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = j;
        this.LJII = i2;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
        this.LJIIJJI = str8;
        this.LJIIL = str9;
        this.LJIILIIL = str10;
        this.LJIILJJIL = str11;
        this.LJIILL = str12;
        this.LJIILLIIL = str13;
        this.LJIIZILJ = str14;
        this.LJIJ = str15;
        this.LJIJI = str16;
        this.LJIJJ = str17;
        this.LJIJJLI = str18;
        this.LJIL = map;
        this.LJJ = l;
        this.LJJI = str19;
        this.LJJIFFI = str20;
        this.LJJII = str21;
        this.LJJIII = str22;
        this.LJJIIJ = str23;
    }
}
