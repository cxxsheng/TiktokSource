package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.11jD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19622811jD {

    @SerializedName("game_attr_config")
    public List<? extends Map<String, ? extends Object>> LIZ;

    @SerializedName("game_info_config")
    public List<? extends Map<String, ? extends Object>> LIZIZ;

    public final List<Map<String, Object>> LIZ() {
        return this.LIZIZ;
    }

    public C19622811jD() {
        Boolean bool = Boolean.TRUE;
        this.LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Map[]{MapsKt__MapsKt.mapOf(TuplesKt.to("key", "game_name"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "android_package_version"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "android_package_name"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "ios_bundle_id"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "game_category"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "ios_app_store_id"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "developer"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "sdk_type"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "sdk_version"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "game_stage"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "is_biz"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "biz_id"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "biz_mode"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "biz_type"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "biz_extra"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "game_platform"), TuplesKt.to("report_enable", bool)), MapsKt__MapsKt.mapOf(TuplesKt.to("key", "settle_cloud"), TuplesKt.to("report_enable", bool))});
    }
}
