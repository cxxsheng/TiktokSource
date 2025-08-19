package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.12fR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19854212fR {

    @SerializedName("open_online_monitor")
    public Boolean LIZ;

    @SerializedName("disable_features")
    public Map<String, String[]> LIZIZ;

    @SerializedName("open_manifest_cache_int")
    public Integer LIZJ;

    @SerializedName("open_manifest_cache_pages")
    public List<String> LIZLLL;

    @SerializedName("open_default_resource_preload")
    public Boolean LJ;

    @SerializedName("open_parse_link")
    public Boolean LJFF;

    @SerializedName("open_multi_thread_int")
    public Integer LJI;

    @SerializedName("open_html_switch_preload")
    public Boolean LJII;

    @SerializedName("open_html_set_cache_key")
    public Boolean LJIIIIZZ;

    public final Map<String, String[]> LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final Boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final Boolean LIZLLL() {
        return this.LJII;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final List<String> LJFF() {
        return this.LIZLLL;
    }

    public final Integer LJI() {
        return this.LJI;
    }

    public final Boolean LJII() {
        return this.LIZ;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJFF;
    }

    public C19854212fR() {
        Boolean bool = Boolean.TRUE;
        this.LIZ = bool;
        this.LIZJ = 5000;
        this.LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/wallet/webcast/webview/caijing_h5_coupon/template/pages/list/index.html", "lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/wallet/h5/webcast/caijing_h5_point/template/home/index.html"});
        this.LJ = bool;
        this.LJFF = bool;
        this.LJI = 5000;
        this.LJII = Boolean.FALSE;
        this.LJIIIIZZ = bool;
    }
}
