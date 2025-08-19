package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildContainerConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildSearchTabConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import java.util.List;

/* renamed from: X.0ZHR, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZHR implements InterfaceC897940Z4j {

    @SerializedName("build_page")
    public final boolean LIZIZ;

    @SerializedName("feed_type")
    public final Integer LIZJ;

    @SerializedName("search_type_int")
    public Integer LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;

    @SerializedName("container_modules")
    public final JsonObject LJIIL;

    @SerializedName("register_module_configs")
    public final List<PageConfig.RegisterModuleConfig> LJIILIIL;

    @SerializedName("network_request_path")
    public String LIZ = "";

    @SerializedName("container_type")
    public final int LIZLLL = 1;

    @SerializedName("search_container_config")
    public final BuildSearchTabConfig LJ = new BuildSearchTabConfig();

    @SerializedName("container_config")
    public final BuildContainerConfig LJFF = new BuildContainerConfig();

    @SerializedName("card_config")
    public final CardConfig LJI = new CardConfig();

    @SerializedName("identifier")
    public String LJII = "";

    @SerializedName("search_label")
    public String LJIIIIZZ = "";

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final CardConfig LIZIZ() {
        return this.LJI;
    }

    public final BuildContainerConfig LIZJ() {
        return this.LJFF;
    }

    public final JsonObject LIZLLL() {
        return this.LJIIL;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final List<PageConfig.RegisterModuleConfig> LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final BuildSearchTabConfig LJIIIZ() {
        return this.LJ;
    }

    public final String LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final Integer LJIIJJI() {
        return this.LJIIIZ;
    }

    public C0ZHR() {
        new Object() { // from class: X.0ZI9
        };
    }
}
