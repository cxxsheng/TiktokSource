package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;

/* renamed from: X.1Ezn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303801Ezn extends LazyDataBase {

    @SerializedName("switch")
    public int LIZ = 1;

    @SerializedName("update_btm_page_enabled")
    public int LIZIZ = 1;

    @SerializedName("call_v2_api")
    public int LIZJ = 1;

    @SerializedName("enable_jsb_create_source_btm_token")
    public int LIZLLL = 1;

    @SerializedName("use_on_attach_view_cb")
    public int LJ = 1;

    @SerializedName("call_v2_api_mall")
    public int LJFF = 1;

    @SerializedName("report_procedure_to_app_log")
    public int LJI;

    @SerializedName("report_router_app_log")
    public int LJII;

    public final int LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "call_v2_api", this, Integer.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZJ;
        this.LIZJ = iIntValue;
        return iIntValue;
    }

    public final int LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "call_v2_api_mall", this, Integer.valueOf(this.LJFF));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJFF;
        this.LJFF = iIntValue;
        return iIntValue;
    }

    public final int LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "enable_jsb_create_source_btm_token", this, Integer.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZLLL;
        this.LIZLLL = iIntValue;
        return iIntValue;
    }

    public final int LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "update_btm_page_enabled", this, Integer.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZIZ;
        this.LIZIZ = iIntValue;
        return iIntValue;
    }

    public final int LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "report_procedure_to_app_log", this, Integer.valueOf(this.LJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJI;
        this.LJI = iIntValue;
        return iIntValue;
    }

    public final int LJFF() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "report_router_app_log", this, Integer.valueOf(this.LJII));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJII;
        this.LJII = iIntValue;
        return iIntValue;
    }

    public final int LJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "switch", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }

    public final int LJII() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "use_on_attach_view_cb", this, Integer.valueOf(this.LJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJ;
        this.LJ = iIntValue;
        return iIntValue;
    }
}
