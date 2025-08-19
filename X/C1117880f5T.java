package X;

import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0f5T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117880f5T {

    @SerializedName("white_list")
    public final HashMap<String, List<String>> LIZ;

    @SerializedName("black_list")
    public final HashMap<String, List<String>> LIZIZ;

    public final HashMap<String, List<String>> LIZ() {
        return this.LIZIZ;
    }

    public final HashMap<String, List<String>> LIZIZ() {
        return this.LIZ;
    }

    public C1117880f5T() {
        HashMap<String, List<String>> map = new HashMap<>();
        map.put(AppWidgetKey.LIVE_MIUI_SMALL_WPP_WIDGET.getValue(), CollectionsKt__CollectionsJVMKt.listOf("xiaomi"));
        map.put(AppWidgetKey.SEARCH_MIUI_WIDGET.getValue(), CollectionsKt__CollectionsJVMKt.listOf("xiaomi"));
        map.put(AppWidgetKey.TASK_PAGE_MIUI_WIDGET.getValue(), CollectionsKt__CollectionsJVMKt.listOf("xiaomi"));
        map.put(AppWidgetKey.MALL_MIUI_WIDGET.getValue(), CollectionsKt__CollectionsJVMKt.listOf("xiaomi"));
        map.put(AppWidgetKey.FEED_MIUI_WIDGET.getValue(), CollectionsKt__CollectionsJVMKt.listOf("xiaomi"));
        this.LIZ = map;
        HashMap<String, List<String>> map2 = new HashMap<>();
        map2.put(AppWidgetKey.TASK_PAGE_APP_WIDGET_11.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"xiaomi", "vivo"}));
        map2.put(AppWidgetKey.TASK_PAGE_APP_WIDGET_41.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"xiaomi", "vivo"}));
        this.LIZIZ = map2;
    }
}
