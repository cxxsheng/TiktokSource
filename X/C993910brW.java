package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0brW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993910brW {
    public static final /* synthetic */ int LJJIIZI = 0;

    @SerializedName("location_permission")
    public boolean LIZIZ;

    @SerializedName("source")
    public int LIZJ;

    @SerializedName("nearby_skylight_style")
    public int LJFF;

    @SerializedName("roam_to_level")
    public int LJI;

    @SerializedName("new_diamond")
    public int LJII;

    @SerializedName("is_pad")
    public boolean LJIIIZ;

    @SerializedName("is_cold_start")
    public boolean LJIIJ;

    @SerializedName("first_pull_scene")
    public int LJIIJJI;

    @SerializedName("request_source")
    public int LJIILJJIL;

    @SerializedName("nearby_request_mode")
    public int LJIILL;

    @SerializedName("async_notice_flag")
    public boolean LJIJ;

    @SerializedName("async_expose_disable")
    public boolean LJIJI;

    @SerializedName("card_type")
    public int LJIJJLI;

    @SerializedName("enable_switch_feed_style")
    public boolean LJIL;

    @SerializedName("switch_pull_type")
    public int LJJ;

    @SerializedName("page_type")
    public int LJJI;

    @SerializedName("has_groupon_tab")
    public int LJJII;

    @SerializedName("city_code")
    public String LIZ = "";

    @SerializedName("roam_city_name")
    public String LIZLLL = "";

    @SerializedName("roam_city_code")
    public String LJ = "";

    @SerializedName("nearby_diamond_message")
    public String LJIIIIZZ = "";

    @SerializedName("diamond_trans_info")
    public String LJIIL = "";

    @SerializedName("guide_param")
    public String LJIILIIL = "";

    @SerializedName("tab_name")
    public String LJIILLIIL = "";

    @SerializedName("nearby_app_session")
    public String LJIIZILJ = "";

    @SerializedName("refresh_data")
    public String LJIJJ = "";

    @SerializedName("trans_param")
    public String LJJIFFI = "";

    @SerializedName("common_trans_info")
    public String LJJIII = "";

    @SerializedName("district_code")
    public String LJJIIJ = "";

    @SerializedName("float_info")
    public String LJJIIJZLJL = "";

    @SerializedName("lynx_request_param")
    public String LJJIIZ = "";

    public final int LIZ() {
        return this.LJIJJLI;
    }

    public final int LIZIZ() {
        return this.LJIIJJI;
    }

    public final Map<String, Object> LJJIJIIJI() {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), this);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            return C021S.LJIIJ(jSONObjectAnyToJSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.api.nea112", "tqma", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public final void LIZJ(String str) {
        this.LJIIZILJ = str;
    }

    public final void LIZLLL(boolean z) {
        this.LJIJI = z;
    }

    public final void LJ(boolean z) {
        this.LJIJ = z;
    }

    public final void LJFF(int i) {
        this.LJIJJLI = i;
    }

    public final void LJI(String str) {
        this.LIZ = str;
    }

    public final void LJII(boolean z) {
        this.LJIIJ = z;
    }

    public final void LJIIIIZZ(String str) {
        this.LJJIII = str;
    }

    public final void LJIIIZ(String str) {
        this.LJIIL = str;
    }

    public final void LJIIJ(int i) {
        this.LJII = i;
    }

    public final void LJIIJJI(String str) {
        this.LJJIIJ = str;
    }

    public final void LJIIL(boolean z) {
        this.LJIL = z;
    }

    public final void LJIILIIL(int i) {
        this.LJIIJJI = i;
    }

    public final void LJIILJJIL(String str) {
        this.LJJIIJZLJL = str;
    }

    public final void LJIILL(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIILLIIL(int i) {
        this.LJJII = i;
    }

    public final void LJIIZILJ(boolean z) {
        this.LIZIZ = z;
    }

    public final void LJIJ(String str) {
        this.LJJIIZ = str;
    }

    public final void LJIJI(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIJJ(int i) {
        this.LJIILL = i;
    }

    public final void LJIJJLI(boolean z) {
        this.LJIIIZ = z;
    }

    public final void LJIL(int i) {
        this.LJJI = i;
    }

    public final void LJJ(String str) {
        this.LJIJJ = str;
    }

    public final void LJJI(int i) {
        this.LJIILJJIL = i;
    }

    public final void LJJIFFI(String str) {
        this.LJ = str;
    }

    public final void LJJII(String str) {
        this.LIZLLL = str;
    }

    public final void LJJIII(int i) {
        this.LJI = i;
    }

    public final void LJJIIJ(int i) {
        this.LJFF = i;
    }

    public final void LJJIIJZLJL(int i) {
        this.LIZJ = i;
    }

    public final void LJJIIZ(int i) {
        this.LJJ = i;
    }

    public final void LJJIIZI(String str) {
        this.LJIILLIIL = str;
    }

    public final void LJJIJ(String str) {
        this.LJJIFFI = str;
    }
}
