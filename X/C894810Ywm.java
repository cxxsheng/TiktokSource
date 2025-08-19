package X;

import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* renamed from: X.0Ywm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894810Ywm extends C874160YAx {

    @SerializedName("search_keyword")
    public String LIZIZ;

    @SerializedName("search_id")
    public String LIZJ;

    @SerializedName("lynx_session_id")
    public Integer LIZLLL;

    @SerializedName("schema")
    public String LJ;

    @SerializedName("rank")
    public Integer LJFF;

    @SerializedName("gecko_id")
    public String LJI;

    @SerializedName("is_reuse")
    public Boolean LJII;

    @SerializedName("is_async")
    public Boolean LJIIIIZZ;

    @SerializedName("is_cached")
    public Boolean LJIIIZ;

    @SerializedName("is_first_request")
    public Integer LJIIJ;

    @SerializedName("is_hit_forecast")
    public Integer LJIIJJI;

    @SerializedName("error_extra")
    public JSONObject LJIIL;

    public final void LIZIZ(Boolean bool) {
        this.LJIIIIZZ = bool;
    }

    public final void LIZJ(Boolean bool) {
        this.LJIIIZ = bool;
    }

    public final void LIZLLL(JSONObject jSONObject) {
        this.LJIIL = jSONObject;
    }

    public final void LJ(Integer num) {
        this.LJIIJ = num;
    }

    public final void LJFF(String str) {
        this.LJI = str;
    }

    public final void LJI(Integer num) {
        this.LJIIJJI = num;
    }

    public final void LJII(Integer num) {
        this.LJFF = num;
    }

    public final void LJIIIIZZ(Boolean bool) {
        this.LJII = bool;
    }

    public final void LJIIIZ(String str) {
        this.LJ = str;
    }

    public final void LJIIJ(String str) {
        this.LIZJ = str;
    }

    public final void LJIIJJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIL(Integer num) {
        this.LIZLLL = num;
    }
}
