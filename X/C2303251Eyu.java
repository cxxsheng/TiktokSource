package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1Eyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303251Eyu extends LazyDataBase {

    @SerializedName("enable_sdk_thread_pool")
    public final boolean LIZJ;

    @SerializedName("fe_switch")
    public boolean LJI;

    @SerializedName("bcm_check_switch")
    public boolean LJII;

    @SerializedName("bcm_check_pop_dialog_switch")
    public boolean LJIIJ;

    @SerializedName("unknown_dialog_frag_switch")
    public int LJIILLIIL;

    @SerializedName("alog_bcm_stack_max_length")
    public int LJIIZILJ;

    @SerializedName("upload_alog_switch")
    public int LJIJI;

    @SerializedName("check_event_switch")
    public int LJJIIJ;

    @SerializedName("enable_bcm_report")
    public int LJJIIZI;

    @SerializedName("enable_duplicate_enter_page")
    public int LJJJJLI;

    @SerializedName("remove_instance_id")
    public final int LIZ = 1;

    @SerializedName("buffer_timeout")
    public final long LIZIZ = 5000;

    @SerializedName("start_node_next_page_wait_time")
    public final long LIZLLL = 500;

    @SerializedName("initial_node")
    public int LJ = 1;

    @SerializedName("aLog")
    public int LJFF = 1;

    @SerializedName("bcm_check_v2")
    public C2303161Eyl LJIIIIZZ = new C2303161Eyl();

    @SerializedName("load_bcm_params_switch")
    public boolean LJIIIZ = true;

    @SerializedName("show_id_chain_switch")
    public int LJIIJJI = 3;

    @SerializedName("instance_id_switch")
    public int LJIIL = 3;

    @SerializedName("enter_page_wait_start_node")
    public boolean LJIILIIL = true;

    @SerializedName("reissued_enter_page_when_page_show")
    public boolean LJIILJJIL = true;

    @SerializedName("unknown_switch")
    public int LJIILL = 1;

    @SerializedName("last_btmId_switch")
    public int LJIJ = 1;

    @SerializedName("upload_alog_errCode_list")
    public List<Integer> LJIJJ = new ArrayList();

    @SerializedName("upload_alog_gap_seconds")
    public long LJIJJLI = 300;

    @SerializedName("upload_times_per_err")
    public int LJIL = 5;

    @SerializedName("schema_path")
    public C2303801Ezn LJJ = new C2303801Ezn();

    @SerializedName("page_need_check_previous_unknown")
    public List<String> LJJI = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("prefix_need_check_unknown")
    public List<String> LJJIFFI = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("pre_cd_non_null")
    public List<Object> LJJII = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("incorrect_btm_pre")
    public List<Object> LJJIII = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("errcode_2015_timemillis")
    public long LJJIIJZLJL = 2000;

    @SerializedName("remove_enter_page")
    public int LJJIIZ = 1;

    @SerializedName("bcm_biz_key_whitelist")
    public C2303141Eyj LJJIJ = new C2303141Eyj();

    @SerializedName("token_repeat_use")
    public int LJJIJIIJI = 1;

    @SerializedName("bcm_chain_in_logger")
    public C2303121Eyh LJJIJIIJIL = new C2303121Eyh();

    @SerializedName("push_into_link")
    public int LJJIJIL = 1;

    @SerializedName("bst_group_type_check_pages")
    public List<String> LJJIJL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b8094.c0.d0", "a1.b5267.c0.d0", "a1.b7411.c0.d0"});

    @SerializedName("update_bst_group_type_check")
    public int LJJIJLIJ = 1;

    @SerializedName("btm_quality")
    public C2303151Eyk LJJIL = new C2303151Eyk();

    @SerializedName("add_token_in_chain")
    public int LJJIZ = 1;

    @SerializedName("logger_backup_add_btm")
    public C2303261Eyv LJJJ = new C2303261Eyv();

    @SerializedName("track_core_event_name")
    public List<String> LJJJI = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("unknown_page_monitor")
    public C18DG LJJJIL = new LazyDataBase() { // from class: X.18DG

        @SerializedName("enable")
        public final boolean LIZ = true;

        @SerializedName("monitor_threshold")
        public final int LIZIZ = 10;
    };

    @SerializedName("show_unknown_page_scheme")
    public int LJJJJ = 1;

    @SerializedName("remove_page_id")
    public int LJJJJI = 1;

    @SerializedName("new_btm_show_id")
    public int LJJJJIZL = 1;

    @SerializedName("enable_predefine_btm_show_id")
    public boolean LJJJJJ = true;

    @SerializedName("enable_top_page_query")
    public int LJJJJJL = 1;

    @SerializedName("virtual_node")
    public C2303811Ezo LJJJJL = new C2303811Ezo();

    public final int LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "aLog", this, Integer.valueOf(this.LJFF));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJFF;
        this.LJFF = iIntValue;
        return iIntValue;
    }

    public final int LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "add_token_in_chain", this, Integer.valueOf(this.LJJIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIZ;
        this.LJJIZ = iIntValue;
        return iIntValue;
    }

    public final int LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "alog_bcm_stack_max_length", this, Integer.valueOf(this.LJIIZILJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIZILJ;
        this.LJIIZILJ = iIntValue;
        return iIntValue;
    }

    public final boolean LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "bcm_check_switch", this, Boolean.valueOf(this.LJII));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LJII;
        this.LJII = zBooleanValue;
        return zBooleanValue;
    }

    public final List<String> LJI() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJJIJL, String.class, "bst_group_type_check_pages");
        this.LJJIJL = arrayListLIZ;
        return arrayListLIZ;
    }

    public final long LJIIIIZZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Long.TYPE, "buffer_timeout", this, Long.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Long)) {
            objLIZIZ = null;
        }
        Long l = (Long) objLIZIZ;
        long jLongValue = l != null ? l.longValue() : this.LIZIZ;
        this.LIZIZ = jLongValue;
        return jLongValue;
    }

    public final int LJIIIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "check_event_switch", this, Integer.valueOf(this.LJJIIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIIJ;
        this.LJJIIJ = iIntValue;
        return iIntValue;
    }

    public final int LJIIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "enable_bcm_report", this, Integer.valueOf(this.LJJIIZI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIIZI;
        this.LJJIIZI = iIntValue;
        return iIntValue;
    }

    public final int LJIIJJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "enable_duplicate_enter_page", this, Integer.valueOf(this.LJJJJLI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJLI;
        this.LJJJJLI = iIntValue;
        return iIntValue;
    }

    public final boolean LJIIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "enable_predefine_btm_show_id", this, Boolean.valueOf(this.LJJJJJ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LJJJJJ;
        this.LJJJJJ = zBooleanValue;
        return zBooleanValue;
    }

    public final int LJIILIIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "push_into_link", this, Integer.valueOf(this.LJJIJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIJIL;
        this.LJJIJIL = iIntValue;
        return iIntValue;
    }

    public final boolean LJIILJJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "enable_sdk_thread_pool", this, Boolean.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZJ;
        this.LIZJ = zBooleanValue;
        return zBooleanValue;
    }

    public final int LJIILL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "initial_node", this, Integer.valueOf(this.LJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJ;
        this.LJ = iIntValue;
        return iIntValue;
    }

    public final int LJIILLIIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "enable_top_page_query", this, Integer.valueOf(this.LJJJJJL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJJL;
        this.LJJJJJL = iIntValue;
        return iIntValue;
    }

    public final boolean LJIIZILJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "enter_page_wait_start_node", this, Boolean.valueOf(this.LJIILIIL));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LJIILIIL;
        this.LJIILIIL = zBooleanValue;
        return zBooleanValue;
    }

    public final long LJIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Long.TYPE, "errcode_2015_timemillis", this, Long.valueOf(this.LJJIIJZLJL));
        if (!(objLIZIZ instanceof Long)) {
            objLIZIZ = null;
        }
        Long l = (Long) objLIZIZ;
        long jLongValue = l != null ? l.longValue() : this.LJJIIJZLJL;
        this.LJJIIJZLJL = jLongValue;
        return jLongValue;
    }

    public final boolean LJIJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "fe_switch", this, Boolean.valueOf(this.LJI));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LJI;
        this.LJI = zBooleanValue;
        return zBooleanValue;
    }

    public final int LJIJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "instance_id_switch", this, Integer.valueOf(this.LJIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIL;
        this.LJIIL = iIntValue;
        return iIntValue;
    }

    public final int LJIJJLI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "last_btmId_switch", this, Integer.valueOf(this.LJIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIJ;
        this.LJIJ = iIntValue;
        return iIntValue;
    }

    public final boolean LJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "load_bcm_params_switch", this, Boolean.valueOf(this.LJIIIZ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LJIIIZ;
        this.LJIIIZ = zBooleanValue;
        return zBooleanValue;
    }

    public final int LJJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "new_btm_show_id", this, Integer.valueOf(this.LJJJJIZL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJIZL;
        this.LJJJJIZL = iIntValue;
        return iIntValue;
    }

    public final List<String> LJJIFFI() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJJIFFI, String.class, "prefix_need_check_unknown");
        this.LJJIFFI = arrayListLIZ;
        return arrayListLIZ;
    }

    public final List<String> LJJII() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJJI, String.class, "page_need_check_previous_unknown");
        this.LJJI = arrayListLIZ;
        return arrayListLIZ;
    }

    public final boolean LJJIII() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "reissued_enter_page_when_page_show", this, Boolean.valueOf(this.LJIILJJIL));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LJIILJJIL;
        this.LJIILJJIL = zBooleanValue;
        return zBooleanValue;
    }

    public final int LJJIIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "remove_enter_page", this, Integer.valueOf(this.LJJIIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIIZ;
        this.LJJIIZ = iIntValue;
        return iIntValue;
    }

    public final int LJJIIJZLJL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "remove_instance_id", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }

    public final int LJJIIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "remove_page_id", this, Integer.valueOf(this.LJJJJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJI;
        this.LJJJJI = iIntValue;
        return iIntValue;
    }

    public final int LJJIJIIJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "show_id_chain_switch", this, Integer.valueOf(this.LJIIJJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIJJI;
        this.LJIIJJI = iIntValue;
        return iIntValue;
    }

    public final int LJJIJIIJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "show_unknown_page_scheme", this, Integer.valueOf(this.LJJJJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJ;
        this.LJJJJ = iIntValue;
        return iIntValue;
    }

    public final long LJJIJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Long.TYPE, "start_node_next_page_wait_time", this, Long.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Long)) {
            objLIZIZ = null;
        }
        Long l = (Long) objLIZIZ;
        long jLongValue = l != null ? l.longValue() : this.LIZLLL;
        this.LIZLLL = jLongValue;
        return jLongValue;
    }

    public final int LJJIJL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "token_repeat_use", this, Integer.valueOf(this.LJJIJIIJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIJIIJI;
        this.LJJIJIIJI = iIntValue;
        return iIntValue;
    }

    public final int LJJIJLIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "unknown_dialog_frag_switch", this, Integer.valueOf(this.LJIILLIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILLIIL;
        this.LJIILLIIL = iIntValue;
        return iIntValue;
    }

    public final int LJJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "unknown_switch", this, Integer.valueOf(this.LJIILL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILL;
        this.LJIILL = iIntValue;
        return iIntValue;
    }

    public final int LJJIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "update_bst_group_type_check", this, Integer.valueOf(this.LJJIJLIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIJLIJ;
        this.LJJIJLIJ = iIntValue;
        return iIntValue;
    }

    public final int LJJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "upload_alog_switch", this, Integer.valueOf(this.LJIJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIJI;
        this.LJIJI = iIntValue;
        return iIntValue;
    }

    public final List<Integer> LJJJI() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJIJJ, Integer.TYPE, "upload_alog_errCode_list");
        this.LJIJJ = arrayListLIZ;
        return arrayListLIZ;
    }

    public final long LJJJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Long.TYPE, "upload_alog_gap_seconds", this, Long.valueOf(this.LJIJJLI));
        if (!(objLIZIZ instanceof Long)) {
            objLIZIZ = null;
        }
        Long l = (Long) objLIZIZ;
        long jLongValue = l != null ? l.longValue() : this.LJIJJLI;
        this.LJIJJLI = jLongValue;
        return jLongValue;
    }

    public final int LJJJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "upload_times_per_err", this, Integer.valueOf(this.LJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIL;
        this.LJIL = iIntValue;
        return iIntValue;
    }

    public final C2303141Eyj LIZLLL() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJJIJ, "bcm_biz_key_whitelist");
        return this.LJJIJ;
    }

    public final C2303161Eyl LJFF() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJIIIIZZ, "bcm_check_v2");
        return this.LJIIIIZZ;
    }

    public final C2303151Eyk LJII() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJJIL, "btm_quality");
        return this.LJJIL;
    }

    public final C2303261Eyv LJJ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJJJ, "logger_backup_add_btm");
        return this.LJJJ;
    }

    public final C2303121Eyh LJJIIZI() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJJIJIIJIL, "bcm_chain_in_logger");
        return this.LJJIJIIJIL;
    }

    public final C2303801Ezn LJJIJ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJJ, "schema_path");
        return this.LJJ;
    }

    public final C2303811Ezo LJJJJI() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJJJJL, "virtual_node");
        return this.LJJJJL;
    }
}
