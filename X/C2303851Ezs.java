package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.1Ezs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303851Ezs extends LazyDataBase {

    @SerializedName("fix_aop")
    public int LJIJI;

    @SerializedName("fix_enter_new_page")
    public int LJJIFFI;

    @SerializedName("clear_error_gecko")
    public int LJJJJJ;

    @SerializedName("judge_top_activity")
    public final int LIZ = 1;

    @SerializedName("fix_page_buffer_null")
    public final int LIZIZ = 1;

    @SerializedName("fix_back_activity_resume_filter")
    public int LIZJ = 1;

    @SerializedName("fix_background_resume_filter")
    public int LIZLLL = 1;

    @SerializedName("fix_back_ground")
    public int LJ = 1;

    @SerializedName("fix_register_page_when_no_resume")
    public int LJFF = 1;

    @SerializedName("fix_fe_register_resume")
    public int LJI = 2;

    @SerializedName("fix_post_resume")
    public int LJII = 1;

    @SerializedName("fix_back_internal")
    public int LJIIIIZZ = 1;

    @SerializedName("fix_back_process")
    public int LJIIIZ = 1;

    @SerializedName("fix_enter_page_filter_same_page")
    public int LJIIJ = 1;

    @SerializedName("fix_poll_buffer")
    public int LJIIJJI = 1;

    @SerializedName("fix_unknown_event")
    public int LJIIL = 3;

    @SerializedName("fix_unknown_pre")
    public int LJIILIIL = 1;

    @SerializedName("fix_unknown_pre_2")
    public int LJIILJJIL = 1;

    @SerializedName("app_observe_v2")
    public int LJIILL = 1;

    @SerializedName("fix_page_show_gap")
    public int LJIILLIIL = 2;

    @SerializedName("fix_refresh_show_id")
    public int LJIIZILJ = 1;

    @SerializedName("fix_disableUserVisibleHint")
    public int LJIJ = 1;

    @SerializedName("fix_poll_self_buffer")
    public int LJIJJ = 1;

    @SerializedName("fix_filter_top_activity")
    public int LJIJJLI = 1;

    @SerializedName("fix_decor_view")
    public int LJIL = 1;

    @SerializedName("fix_fragment_view")
    public int LJJ = 1;

    @SerializedName("disable_userVisibleHintAOP")
    public int LJJI = 1;

    @SerializedName("fix_reuse")
    public int LJJII = 2;

    @SerializedName("fix_show_api")
    public int LJJIII = 1;

    @SerializedName("fix_back_resumer_sort")
    public int LJJIIJ = 1;

    @SerializedName("fix_back_internal_sort")
    public int LJJIIJZLJL = 1;

    @SerializedName("fix_back_internal_parent")
    public int LJJIIZ = 1;

    @SerializedName("fix_native_state")
    public int LJJIIZI = 1;

    @SerializedName("fix_enterPage")
    public int LJJIJ = 1;

    @SerializedName("fix_auto")
    public int LJJIJIIJI = 1;

    @SerializedName("fix_register_delay")
    public int LJJIJIIJIL = 1;

    @SerializedName("fix_multi_top_activity")
    public int LJJIJIL = 1;

    @SerializedName("fix_last_page_show")
    public int LJJIJL = 1;

    @SerializedName("fix_add_node")
    public int LJJIJLIJ = 1;

    @SerializedName("fix_bcm_description_big_size")
    public int LJJIL = 1;

    @SerializedName("fix_page_params")
    public int LJJIZ = 1;

    @SerializedName("fix_page_params_event")
    public int LJJJ = 1;

    @SerializedName("empty_btm_return")
    public int LJJJI = 1;

    @SerializedName("fix_pre_node")
    public int LJJJIL = 1;

    @SerializedName("fix_page_info_stack")
    public int LJJJJ = 1;

    @SerializedName("fix_annie_preload")
    public int LJJJJI = 1;

    @SerializedName("fix_native_status")
    public int LJJJJIZL = 1;

    @SerializedName("fix_bcm_page_info")
    public int LJJJJJL = 1;

    @SerializedName("fix_source_token_error")
    public int LJJJJL = 1;

    @SerializedName("fix_bcm_value_not_convert")
    public int LJJJJLI = 1;

    @SerializedName("backup_top_page")
    public List<String> LJJJJLL = CollectionsKt__CollectionsJVMKt.listOf("a1128.b9768");

    public final int LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "app_observe_v2", this, Integer.valueOf(this.LJIILL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILL;
        this.LJIILL = iIntValue;
        return iIntValue;
    }

    public final List<String> LIZIZ() {
        ArrayList arrayListLIZ = C2304121F0t.LIZ(this, this.LJJJJLL, String.class, "backup_top_page");
        this.LJJJJLL = arrayListLIZ;
        return arrayListLIZ;
    }

    public final int LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "clear_error_gecko", this, Integer.valueOf(this.LJJJJJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJJ;
        this.LJJJJJ = iIntValue;
        return iIntValue;
    }

    public final int LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "disable_userVisibleHintAOP", this, Integer.valueOf(this.LJJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJI;
        this.LJJI = iIntValue;
        return iIntValue;
    }

    public final int LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "empty_btm_return", this, Integer.valueOf(this.LJJJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJI;
        this.LJJJI = iIntValue;
        return iIntValue;
    }

    public final int LJFF() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_add_node", this, Integer.valueOf(this.LJJIJLIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIJLIJ;
        this.LJJIJLIJ = iIntValue;
        return iIntValue;
    }

    public final int LJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_annie_preload", this, Integer.valueOf(this.LJJJJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJI;
        this.LJJJJI = iIntValue;
        return iIntValue;
    }

    public final int LJII() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_auto", this, Integer.valueOf(this.LJJIJIIJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIJIIJI;
        this.LJJIJIIJI = iIntValue;
        return iIntValue;
    }

    public final int LJIIIIZZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_back_ground", this, Integer.valueOf(this.LJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJ;
        this.LJ = iIntValue;
        return iIntValue;
    }

    public final int LJIIIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_back_internal", this, Integer.valueOf(this.LJIIIIZZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIIIZZ;
        this.LJIIIIZZ = iIntValue;
        return iIntValue;
    }

    public final int LJIIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_back_internal_parent", this, Integer.valueOf(this.LJJIIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIIZ;
        this.LJJIIZ = iIntValue;
        return iIntValue;
    }

    public final int LJIIJJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_back_internal_sort", this, Integer.valueOf(this.LJJIIJZLJL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIIJZLJL;
        this.LJJIIJZLJL = iIntValue;
        return iIntValue;
    }

    public final int LJIIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_back_process", this, Integer.valueOf(this.LJIIIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIIZ;
        this.LJIIIZ = iIntValue;
        return iIntValue;
    }

    public final int LJIILIIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_back_resumer_sort", this, Integer.valueOf(this.LJJIIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIIJ;
        this.LJJIIJ = iIntValue;
        return iIntValue;
    }

    public final int LJIILJJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_background_resume_filter", this, Integer.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZLLL;
        this.LIZLLL = iIntValue;
        return iIntValue;
    }

    public final int LJIILL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_bcm_description_big_size", this, Integer.valueOf(this.LJJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIL;
        this.LJJIL = iIntValue;
        return iIntValue;
    }

    public final int LJIILLIIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_bcm_page_info", this, Integer.valueOf(this.LJJJJJL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJJL;
        this.LJJJJJL = iIntValue;
        return iIntValue;
    }

    public final int LJIIZILJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_bcm_value_not_convert", this, Integer.valueOf(this.LJJJJLI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJLI;
        this.LJJJJLI = iIntValue;
        return iIntValue;
    }

    public final int LJIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_decor_view", this, Integer.valueOf(this.LJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIL;
        this.LJIL = iIntValue;
        return iIntValue;
    }

    public final int LJIJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_disableUserVisibleHint", this, Integer.valueOf(this.LJIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIJ;
        this.LJIJ = iIntValue;
        return iIntValue;
    }

    public final int LJIJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_enter_new_page", this, Integer.valueOf(this.LJJIFFI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIFFI;
        this.LJJIFFI = iIntValue;
        return iIntValue;
    }

    public final int LJIJJLI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_enterPage", this, Integer.valueOf(this.LJJIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIJ;
        this.LJJIJ = iIntValue;
        return iIntValue;
    }

    public final int LJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_enter_page_filter_same_page", this, Integer.valueOf(this.LJIIJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIJ;
        this.LJIIJ = iIntValue;
        return iIntValue;
    }

    public final int LJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_fe_register_resume", this, Integer.valueOf(this.LJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJI;
        this.LJI = iIntValue;
        return iIntValue;
    }

    public final int LJJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_fragment_view", this, Integer.valueOf(this.LJJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJ;
        this.LJJ = iIntValue;
        return iIntValue;
    }

    public final int LJJIFFI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_last_page_show", this, Integer.valueOf(this.LJJIJL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIJL;
        this.LJJIJL = iIntValue;
        return iIntValue;
    }

    public final int LJJII() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_multi_top_activity", this, Integer.valueOf(this.LJJIJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIJIL;
        this.LJJIJIL = iIntValue;
        return iIntValue;
    }

    public final int LJJIII() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_native_state", this, Integer.valueOf(this.LJJIIZI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIIZI;
        this.LJJIIZI = iIntValue;
        return iIntValue;
    }

    public final int LJJIIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_native_status", this, Integer.valueOf(this.LJJJJIZL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJIZL;
        this.LJJJJIZL = iIntValue;
        return iIntValue;
    }

    public final int LJJIIJZLJL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_page_buffer_null", this, Integer.valueOf(this.LIZIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZIZ;
        this.LIZIZ = iIntValue;
        return iIntValue;
    }

    public final int LJJIIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_page_info_stack", this, Integer.valueOf(this.LJJJJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJ;
        this.LJJJJ = iIntValue;
        return iIntValue;
    }

    public final int LJJIIZI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_page_params", this, Integer.valueOf(this.LJJIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIZ;
        this.LJJIZ = iIntValue;
        return iIntValue;
    }

    public final int LJJIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_page_params_event", this, Integer.valueOf(this.LJJJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJ;
        this.LJJJ = iIntValue;
        return iIntValue;
    }

    public final int LJJIJIIJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_page_show_gap", this, Integer.valueOf(this.LJIILLIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILLIIL;
        this.LJIILLIIL = iIntValue;
        return iIntValue;
    }

    public final int LJJIJIIJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_poll_buffer", this, Integer.valueOf(this.LJIIJJI));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIJJI;
        this.LJIIJJI = iIntValue;
        return iIntValue;
    }

    public final int LJJIJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_poll_self_buffer", this, Integer.valueOf(this.LJIJJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIJJ;
        this.LJIJJ = iIntValue;
        return iIntValue;
    }

    public final int LJJIJL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_post_resume", this, Integer.valueOf(this.LJII));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJII;
        this.LJII = iIntValue;
        return iIntValue;
    }

    public final int LJJIJLIJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_pre_node", this, Integer.valueOf(this.LJJJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJIL;
        this.LJJJIL = iIntValue;
        return iIntValue;
    }

    public final int LJJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_refresh_show_id", this, Integer.valueOf(this.LJIIZILJ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIZILJ;
        this.LJIIZILJ = iIntValue;
        return iIntValue;
    }

    public final int LJJIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_register_delay", this, Integer.valueOf(this.LJJIJIIJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIJIIJIL;
        this.LJJIJIIJIL = iIntValue;
        return iIntValue;
    }

    public final int LJJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_register_page_when_no_resume", this, Integer.valueOf(this.LJFF));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJFF;
        this.LJFF = iIntValue;
        return iIntValue;
    }

    public final int LJJJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_reuse", this, Integer.valueOf(this.LJJII));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJII;
        this.LJJII = iIntValue;
        return iIntValue;
    }

    public final int LJJJIL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_show_api", this, Integer.valueOf(this.LJJIII));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJIII;
        this.LJJIII = iIntValue;
        return iIntValue;
    }

    public final int LJJJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_source_token_error", this, Integer.valueOf(this.LJJJJL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJJJJL;
        this.LJJJJL = iIntValue;
        return iIntValue;
    }

    public final int LJJJJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_unknown_event", this, Integer.valueOf(this.LJIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIL;
        this.LJIIL = iIntValue;
        return iIntValue;
    }

    public final int LJJJJIZL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_unknown_pre", this, Integer.valueOf(this.LJIILIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILIIL;
        this.LJIILIIL = iIntValue;
        return iIntValue;
    }

    public final int LJJJJJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "fix_unknown_pre_2", this, Integer.valueOf(this.LJIILJJIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILJJIL;
        this.LJIILJJIL = iIntValue;
        return iIntValue;
    }

    public final int LJJJJJL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "judge_top_activity", this, Integer.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LIZ;
        this.LIZ = iIntValue;
        return iIntValue;
    }
}
