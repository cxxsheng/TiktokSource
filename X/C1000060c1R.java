package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000060c1R {
    public static final HashMap<String, String> LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_nearby", "auto_time"), TuplesKt.to("click_order", "click_order"), TuplesKt.to("click_collect", "click_collection"), TuplesKt.to("click_diamond", "click_pindao"), TuplesKt.to("make_deal", "fresh_order"), TuplesKt.to("play_finish", "finish_video"), TuplesKt.to("click_anchor", "click_poi_anchor"), TuplesKt.to("click_groupon_anchor", "click_product_anchor"), TuplesKt.to("homepage_life_click", "homepage_life_click"));

    public static void LIZ(String lifeActionType, String enterFrom, Map map) {
        Set<Map.Entry> setEntrySet;
        Intrinsics.checkNotNullParameter(lifeActionType, "lifeActionType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("life_act_type", lifeActionType);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_eidt_tab_trigger", mapBuilder);
    }
}
