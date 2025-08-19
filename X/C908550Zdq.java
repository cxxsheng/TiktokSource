package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Zdq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908550Zdq {

    @SerializedName("predict_actively_enable")
    public boolean LIZ;

    @SerializedName("time_equal_limit_enable")
    public boolean LIZJ;

    @SerializedName("bottom_type")
    public int LJIIJJI;

    @SerializedName("all_tab_predict_enable")
    public boolean LJIILJJIL;

    @SerializedName("show_toast_enable")
    public boolean LJIILL;

    @SerializedName("package_version")
    public String LJIILLIIL;

    @SerializedName("main_thread_predict_enable")
    public boolean LIZIZ = true;

    @SerializedName("max_wait_predict_duration")
    public long LIZLLL = PageSessionHandleDelay.DEFAULT;

    @SerializedName("report_enable")
    public boolean LJ = true;

    @SerializedName("predict_interval")
    public long LJFF = 5000;

    @SerializedName("run_event_list")
    public ArrayList<String> LJI = new ArrayList<>();

    @SerializedName("feed_feature_name_list")
    public ArrayList<String> LJII = new ArrayList<>();

    @SerializedName("feed_feature_default_value_list")
    public ArrayList<Object> LJIIIIZZ = new ArrayList<>();

    @SerializedName("feed_group_feature_list")
    public ArrayList<String> LJIIIZ = new ArrayList<>();

    @SerializedName("extra_params")
    public Map<String, ? extends Object> LJIIJ = MapsKt__MapsKt.emptyMap();

    @SerializedName("enter_delay")
    public long LJIIL = 300;

    @SerializedName("support_enter_from_merge_list")
    public List<String> LJIILIIL = CollectionsKt__CollectionsKt.arrayListOf("homepage_hot");

    public final boolean LIZ() {
        return this.LJIILJJIL;
    }

    public final int LIZIZ() {
        return this.LJIIJJI;
    }

    public final long LIZJ() {
        return this.LJIIL;
    }

    public final Map<String, Object> LIZLLL() {
        return this.LJIIJ;
    }

    public final ArrayList<String> LJ() {
        return this.LJII;
    }

    public final ArrayList<Object> LJFF() {
        return this.LJIIIIZZ;
    }

    public final ArrayList<String> LJI() {
        return this.LJIIIZ;
    }

    public final long LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LJIILLIIL;
    }

    public final boolean LJIIIZ() {
        return this.LIZIZ;
    }

    public final long LJIIJ() {
        return this.LJFF;
    }

    public final boolean LJIIJJI() {
        return this.LJ;
    }

    public final boolean LJIIL() {
        return this.LJIILL;
    }

    public final boolean LJIILIIL() {
        return this.LIZJ;
    }

    public final List<String> LJIILJJIL() {
        List<String> list = this.LJIILIIL;
        if (list == null) {
            return CollectionsKt__CollectionsKt.arrayListOf("homepage_hot");
        }
        return list;
    }

    public final boolean LJIILL() {
        ArrayList<String> arrayList;
        if (this.LIZ || ((arrayList = this.LJI) != null && (!arrayList.isEmpty()))) {
            return true;
        }
        return false;
    }
}
