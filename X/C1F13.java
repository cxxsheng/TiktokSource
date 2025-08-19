package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1F13, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F13 extends LazyDataBase {

    @SerializedName("switch")
    public boolean LIZ;

    @SerializedName("monitor_exposure_step")
    public boolean LJIIIZ;

    @SerializedName("is_ab_config_inner_enable")
    public boolean LJIIJJI;

    @SerializedName("bst_pipeline_manager_lateinit_fix")
    public int LJIILIIL;

    @SerializedName("fix_init_bugfix")
    public boolean LIZIZ = true;

    @SerializedName("max_node_count")
    public int LIZJ = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("sampling_frequency")
    public long LIZLLL = 16;

    @SerializedName("cover_view_self_discovery")
    public boolean LJ = true;

    @SerializedName("alog_upload_config")
    public C1F14 LJFF = new C1F14();

    @SerializedName("error_monitor_enable")
    public boolean LJI = true;

    @SerializedName("backup_event_Config")
    public C2304181F0z LJII = new C2304181F0z();

    @SerializedName("alpha_ignore_config")
    public C2304111F0s LJIIIIZZ = new C2304111F0s();

    @SerializedName("bst_alert_config")
    public C18DF LJIIJ = new LazyDataBase() { // from class: X.18DF

        @SerializedName("enable")
        public boolean LIZ;

        @SerializedName("app_log_enable")
        public boolean LIZIZ = true;

        @SerializedName("slardar_monitor_enable")
        public boolean LIZJ = true;

        @SerializedName("events")
        public List<String> LIZLLL = new ArrayList();

        @SerializedName("patterns")
        public List<Object> LJ = new ArrayList();

        @SerializedName("global_white_params")
        public List<String> LJFF = new ArrayList();

        @SerializedName("max_store_count_each_page")
        public int LJI = CameraPositionSearchWaitTime.DEFAULT;

        @SerializedName("max_match_count")
        public int LJII = 50;

        @SerializedName("max_app_log_count")
        public int LJIIIIZZ = 5;
    };

    @SerializedName("bst_sdk_leak_mem_fix")
    public int LJIIL = 1;

    public final boolean LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "cover_view_self_discovery", this, Boolean.valueOf(this.LJ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LJ;
        this.LJ = zBooleanValue;
        return zBooleanValue;
    }

    public final boolean LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "switch", this, Boolean.valueOf(this.LIZ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZ;
        this.LIZ = zBooleanValue;
        return zBooleanValue;
    }

    public final boolean LJFF() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "error_monitor_enable", this, Boolean.valueOf(this.LJI));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LJI;
        this.LJI = zBooleanValue;
        return zBooleanValue;
    }

    public final int LJI() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "bst_sdk_leak_mem_fix", this, Integer.valueOf(this.LJIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIIL;
        this.LJIIL = iIntValue;
        return iIntValue;
    }

    public final int LJII() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Integer.TYPE, "bst_pipeline_manager_lateinit_fix", this, Integer.valueOf(this.LJIILIIL));
        if (!(objLIZIZ instanceof Integer)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        int iIntValue = num != null ? num.intValue() : this.LJIILIIL;
        this.LJIILIIL = iIntValue;
        return iIntValue;
    }

    public final long LJIIIIZZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Long.TYPE, "sampling_frequency", this, Long.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Long)) {
            objLIZIZ = null;
        }
        Long l = (Long) objLIZIZ;
        long jLongValue = l != null ? l.longValue() : this.LIZLLL;
        this.LIZLLL = jLongValue;
        return jLongValue;
    }

    public final boolean LJIIIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "monitor_exposure_step", this, Boolean.valueOf(this.LJIIIZ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LJIIIZ;
        this.LJIIIZ = zBooleanValue;
        return zBooleanValue;
    }

    public final boolean LJIIJ() {
        return this.LJIIJJI;
    }

    public final C1F14 LIZ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJFF, "alog_upload_config");
        return this.LJFF;
    }

    public final C2304111F0s LIZIZ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJIIIIZZ, "alpha_ignore_config");
        return this.LJIIIIZZ;
    }

    public final C2304181F0z LIZJ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LJII, "backup_event_Config");
        return this.LJII;
    }
}
