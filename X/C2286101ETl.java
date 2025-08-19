package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.1ETl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2286101ETl extends C874160YAx {

    @SerializedName("search_keyword")
    public String LIZIZ;

    @SerializedName("search_id")
    public String LIZJ;

    @SerializedName("lynx_session_id")
    public Integer LIZLLL;

    @SerializedName("rank")
    public Integer LJ;

    @SerializedName("gecko_id")
    public String LJFF;

    @SerializedName("is_reuse")
    public Integer LJI;

    @SerializedName("schema")
    public String LJII;

    @SerializedName("trace_list")
    public List<String> LJIIIIZZ;

    @SerializedName("error_extra")
    public Map<String, Object> LJIIIZ;

    public final void LIZIZ(Map<String, Object> map) {
        this.LJIIIZ = map;
    }

    public final void LIZJ(String str) {
        this.LJFF = str;
    }

    public final void LIZLLL(Integer num) {
        this.LJ = num;
    }

    public final void LJ(Integer num) {
        this.LJI = num;
    }

    public final void LJFF(String str) {
        this.LJII = str;
    }

    public final void LJI(String str) {
        this.LIZJ = str;
    }

    public final void LJII(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIIIZZ(Integer num) {
        this.LIZLLL = num;
    }

    public final void LJIIIZ(List<String> list) {
        this.LJIIIIZZ = list;
    }
}
