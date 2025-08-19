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

/* renamed from: X.0bPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976680bPj {
    public static final /* synthetic */ int LJJIII = 0;

    @SerializedName("page_type")
    public int LIZ;

    @SerializedName("location_permission")
    public int LIZIZ;

    @SerializedName("first_pull_scene")
    public int LIZJ;

    @SerializedName("pull_type")
    public int LIZLLL;

    @SerializedName("load_brush")
    public int LJIIJJI;

    @SerializedName("received_cnt")
    public int LJJ;

    @SerializedName("float_info")
    public String LJJIFFI;

    @SerializedName("local_cache_aweme_ids")
    public String LJ = "";

    @SerializedName("feed_origin_gid_info")
    public String LJFF = "";

    @SerializedName("city")
    public String LJI = "";

    @SerializedName("district_code")
    public String LJII = "";

    @SerializedName("roam_city_name")
    public String LJIIIIZZ = "";

    @SerializedName("roam_city_code")
    public String LJIIIZ = "";

    @SerializedName("guide_param")
    public String LJIIJ = "";

    @SerializedName("nearby_app_session")
    public String LJIIL = "";

    @SerializedName("video_cover_shrink")
    public String LJIILIIL = "";

    @SerializedName("user_avatar_shrink")
    public String LJIILJJIL = "";

    @SerializedName("groupon_session_id")
    public String LJIILL = "";

    @SerializedName("latest_impression")
    public String LJIILLIIL = "";

    @SerializedName("enter_from")
    public String LJIIZILJ = "";

    @SerializedName("feed_debug_insert_list")
    public String LJIJ = "";

    @SerializedName("life_mall_track_params")
    public String LJIJI = "";

    @SerializedName("preload_show_items")
    public String LJIJJ = "";

    @SerializedName("return_from")
    public String LJIJJLI = "";

    @SerializedName("trans_param")
    public String LJIL = "";

    @SerializedName("common_trans_info")
    public String LJJI = "";

    @SerializedName("lynx_request_param")
    public String LJJII = "";

    public final void LJIIJJI() {
        this.LJIJI = null;
    }

    public final Map<String, Object> LJJIII() {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), this);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            return C021S.LJIIJ(jSONObjectAnyToJSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.api.nea164", "tqma", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public final void LIZ(String str) {
        this.LJIIL = str;
    }

    public final void LIZIZ(String str) {
        this.LJI = str;
    }

    public final void LIZJ(String str) {
        this.LJJI = str;
    }

    public final void LIZLLL(String str) {
        this.LJII = str;
    }

    public final void LJ(String str) {
        this.LJIIZILJ = str;
    }

    public final void LJFF(String str) {
        this.LJIJ = str;
    }

    public final void LJI(String str) {
        this.LJFF = str;
    }

    public final void LJII(int i) {
        this.LIZJ = i;
    }

    public final void LJIIIIZZ(String str) {
        this.LJJIFFI = str;
    }

    public final void LJIIIZ(String str) {
        this.LJIIJ = str;
    }

    public final void LJIIJ(String str) {
        this.LJIILLIIL = str;
    }

    public final void LJIIL(int i) {
        this.LJIIJJI = i;
    }

    public final void LJIILIIL(String str) {
        this.LJ = str;
    }

    public final void LJIILJJIL(String str) {
        this.LJIJJ = str;
    }

    public final void LJIILL(int i) {
        this.LIZIZ = i;
    }

    public final void LJIILLIIL(String str) {
        this.LJJII = str;
    }

    public final void LJIIZILJ(int i) {
        this.LIZ = i;
    }

    public final void LJIJ(int i) {
        this.LIZLLL = i;
    }

    public final void LJIJI(int i) {
        this.LJJ = i;
    }

    public final void LJIJJ(String str) {
        this.LJIJJLI = str;
    }

    public final void LJIJJLI(String str) {
        this.LJIIIZ = str;
    }

    public final void LJIL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJJ(String str) {
        this.LJIILL = str;
    }

    public final void LJJI(String str) {
        this.LJIL = str;
    }

    public final void LJJIFFI(String str) {
        this.LJIILJJIL = str;
    }

    public final void LJJII(String str) {
        this.LJIILIIL = str;
    }
}
