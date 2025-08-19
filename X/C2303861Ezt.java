package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1Ezt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303861Ezt extends LazyDataBase {

    @SerializedName("enable_event_btm_map")
    public int LJIILIIL;

    @SerializedName("optimize_create_node")
    public int LJIIZILJ;

    @SerializedName("same_unit_params")
    public int LJIJ;

    @SerializedName("enable_btm_page_show_opt")
    public int LIZ = 1;

    @SerializedName("chain_map_size")
    public int LIZIZ = 20000;

    @SerializedName("event_map_size")
    public int LIZJ = 20000;

    @SerializedName("bcm_map_size")
    public int LIZLLL = 10000;

    @SerializedName("duration_map_size")
    public int LJ = 10000;

    @SerializedName("low_memory")
    public int LJFF = 1;

    @SerializedName("alog_thread_version")
    public int LJI = 2;

    @SerializedName("alog_sleep_timemillis")
    public long LJII = 5000;

    @SerializedName("event_check_sleep_alog_sleep_timemillis")
    public long LJIIIIZZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("event_queue_capacity")
    public int LJIIIZ = 3000;

    @SerializedName("enable_recovery_alog")
    public int LJIIJ = 1;

    @SerializedName("weak_fragment_view_map")
    public int LJIIJJI = 1;

    @SerializedName("unit_buffer_btm")
    public int LJIIL = 1;

    @SerializedName("page_tree_v2")
    public int LJIILJJIL = 1;

    @SerializedName("opt_tab")
    public int LJIILL = 1;

    @SerializedName("show_id_update_delay")
    public int LJIILLIIL = 1;

    @SerializedName("page_create_set_pre")
    public int LJIJI = 1;

    @SerializedName("generate_show_id_by_empty_host")
    public List<String> LJIJJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("err_close_list")
    public List<Integer> LJIJJLI = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("store_used_token_map")
    public int LJIL = 1;

    @SerializedName("error_code_config")
    public C2304071F0o LJJ = new C2304071F0o();

    public final long LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Long.TYPE, "alog_sleep_timemillis", this, Long.valueOf(this.LJII));
        if (!(objLIZIZ instanceof Long)) {
            objLIZIZ = null;
        }
        Long l = (Long) objLIZIZ;
        long jLongValue = l != null ? l.longValue() : this.LJII;
        this.LJII = jLongValue;
        return jLongValue;
    }

    public final int LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "alog_thread_version", this, Integer.valueOf(this.LJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJI;
        this.LJI = iIntValue;
        return iIntValue;
    }

    public final int LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "bcm_map_size", this, Integer.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZLLL;
        this.LIZLLL = iIntValue;
        return iIntValue;
    }

    public final int LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "chain_map_size", this, Integer.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZIZ;
        this.LIZIZ = iIntValue;
        return iIntValue;
    }

    public final int LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "duration_map_size", this, Integer.valueOf(this.LJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJ;
        this.LJ = iIntValue;
        return iIntValue;
    }

    public final int LJFF() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "enable_btm_page_show_opt", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }

    public final int LJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "enable_event_btm_map", this, Integer.valueOf(this.LJIILIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILIIL;
        this.LJIILIIL = iIntValue;
        return iIntValue;
    }

    public final int LJII() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "enable_recovery_alog", this, Integer.valueOf(this.LJIIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIJ;
        this.LJIIJ = iIntValue;
        return iIntValue;
    }

    public final List<Integer> LJIIIIZZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJIJJLI, Integer.TYPE, "err_close_list");
        this.LJIJJLI = arrayListLIZ;
        return arrayListLIZ;
    }

    public final long LJIIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Long.TYPE, "event_check_sleep_alog_sleep_timemillis", this, Long.valueOf(this.LJIIIIZZ));
        if (!(objLIZIZ instanceof Long)) {
            objLIZIZ = null;
        }
        Long l = (Long) objLIZIZ;
        long jLongValue = l != null ? l.longValue() : this.LJIIIIZZ;
        this.LJIIIIZZ = jLongValue;
        return jLongValue;
    }

    public final int LJIIJJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "event_map_size", this, Integer.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZJ;
        this.LIZJ = iIntValue;
        return iIntValue;
    }

    public final int LJIIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "event_queue_capacity", this, Integer.valueOf(this.LJIIIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIIZ;
        this.LJIIIZ = iIntValue;
        return iIntValue;
    }

    public final List<String> LJIILIIL() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJIJJ, String.class, "generate_show_id_by_empty_host");
        this.LJIJJ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final int LJIILJJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "low_memory", this, Integer.valueOf(this.LJFF));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJFF;
        this.LJFF = iIntValue;
        return iIntValue;
    }

    public final int LJIILL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "optimize_create_node", this, Integer.valueOf(this.LJIIZILJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIZILJ;
        this.LJIIZILJ = iIntValue;
        return iIntValue;
    }

    public final int LJIILLIIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "opt_tab", this, Integer.valueOf(this.LJIILL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILL;
        this.LJIILL = iIntValue;
        return iIntValue;
    }

    public final int LJIIZILJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "page_create_set_pre", this, Integer.valueOf(this.LJIJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIJI;
        this.LJIJI = iIntValue;
        return iIntValue;
    }

    public final int LJIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "page_tree_v2", this, Integer.valueOf(this.LJIILJJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILJJIL;
        this.LJIILJJIL = iIntValue;
        return iIntValue;
    }

    public final int LJIJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "same_unit_params", this, Integer.valueOf(this.LJIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIJ;
        this.LJIJ = iIntValue;
        return iIntValue;
    }

    public final int LJIJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "show_id_update_delay", this, Integer.valueOf(this.LJIILLIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILLIIL;
        this.LJIILLIIL = iIntValue;
        return iIntValue;
    }

    public final int LJIJJLI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "store_used_token_map", this, Integer.valueOf(this.LJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIL;
        this.LJIL = iIntValue;
        return iIntValue;
    }

    public final int LJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "unit_buffer_btm", this, Integer.valueOf(this.LJIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIL;
        this.LJIIL = iIntValue;
        return iIntValue;
    }

    public final int LJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "weak_fragment_view_map", this, Integer.valueOf(this.LJIIJJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIJJI;
        this.LJIIJJI = iIntValue;
        return iIntValue;
    }

    public final C2304071F0o LJIIIZ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJJ, "error_code_config");
        return this.LJJ;
    }
}
