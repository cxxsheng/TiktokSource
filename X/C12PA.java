package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.12PA, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12PA {

    @SerializedName("auto_guide_max_time")
    public long LIZ = 5;

    @SerializedName("auto_guide_interval_time")
    public long LIZIZ = 1;

    @SerializedName("install_fail_efficient_time")
    public long LIZJ = 300;

    @SerializedName("installing_benefit_list")
    public List<String> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"超高音质，极致体验", "精准推荐，告别歌荒", "抖音收藏，同步畅听"});

    @SerializedName("auto_guide_on_sys_success_delay_time")
    public long LJ = 3;

    @SerializedName("auto_guide_on_sys_success_toast")
    public String LJFF = "即将打开汽水音乐";

    @SerializedName("install_success_btn_text")
    public String LJI = "打开汽水音乐";

    @SerializedName("session_install_white_list")
    public final List<C19548211Th> LJII = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("session_install_no_install_right_white_list")
    public final List<C19548211Th> LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("session_install_black_list")
    public final List<C19548211Th> LJIIIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C19548211Th[]{new C19548211Th("", "", "", "", "miui", "", "", ""), new C19548211Th("", "", "", "", "", "", "", "pgp110"), new C19548211Th("", "", "", "", "", "", "", "20288001"), new C19548211Th("", "", "", "", "", "", "", "15Pro Max")});

    @SerializedName("open_luna_installed_detect_opt")
    public final boolean LJIIJ;

    @SerializedName("session_install_fail_scene_opt")
    public final boolean LJIIJJI;

    public final List<C19548211Th> LIZ() {
        return this.LJIIIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public final List<C19548211Th> LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJIIJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final List<C19548211Th> LJIIIZ() {
        return this.LJII;
    }
}
