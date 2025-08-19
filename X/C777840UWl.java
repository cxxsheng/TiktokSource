package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0UWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777840UWl {

    @SerializedName("switch")
    public final int LIZ = 1;

    @SerializedName("path_allowlist")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/ecom", "/cart", "/aftersale", "/order", "/supermarket", "/aweme/v1/store", "/aweme/v2/sku", "/aweme/v2/search", "/aweme/v1/general/search", "/aweme/v2/shop", "/aweme/v3/shop", "/aweme/v2/commerce"});

    @SerializedName("prefetch_url_btm_config")
    public final Map<String, String> LIZJ = MapsKt__MapsKt.emptyMap();

    @SerializedName("report_network_path")
    public final int LIZLLL;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }
}
