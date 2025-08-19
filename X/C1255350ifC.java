package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0ifC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255350ifC {

    @SerializedName("gd_label")
    public final List<String> LIZ;

    @SerializedName("timeout")
    public final long LIZIZ;

    @SerializedName("rule_list")
    public final Map<String, List<C037R>> LIZJ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final Map<String, List<C037R>> LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C1255350ifC() {
        this(CollectionsKt__CollectionsJVMKt.listOf("fdslh"), 15000L, MapsKt__MapsKt.mapOf(TuplesKt.to("feed", CollectionsKt__CollectionsJVMKt.listOf(new C037R("video_play", null, null))), TuplesKt.to("aweme/push_detail", CollectionsKt__CollectionsJVMKt.listOf(new C037R("video_play", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("aweme_id", "$gids"), TuplesKt.to("enter_from", "homepage_hot")), null))), TuplesKt.to("playlet", CollectionsKt__CollectionsJVMKt.listOf(new C037R("selection_panel_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("playlet_id", "$playlet_id")), null))), TuplesKt.to("mall/xtab", CollectionsKt__CollectionsJVMKt.listOf(new C037R("enter_product_detail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("product_id", "$delivery_value")), null))), TuplesKt.to("polaris/lynxview_popup", CollectionsKt__CollectionsJVMKt.listOf(new C037R("adlog_popup_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("gd_label", "$gd_label")), null))), TuplesKt.to("polaris/lynx_popup", CollectionsKt__CollectionsJVMKt.listOf(new C037R("adlog_popup_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("gd_label", "$gd_label")), null)))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1255350ifC(List<String> list, long j, Map<String, ? extends List<C037R>> map) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = map;
    }
}
