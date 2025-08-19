package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20741315zE {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (C0GCZ.LIZ[pageType.ordinal()] != 1 || !C994500bsT.LIZ()) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
        if (schemaInfo == null) {
            return;
        }
        HashMap map = new HashMap();
        if (BdpApiUtils.isMicroGameSchema(schema)) {
            map.put("_param_for_special", "micro_game");
        }
        if (BdpApiUtils.isMicroAppSchema(schema)) {
            map.put("_param_for_special", "micro_app");
        }
        map.put("mp_id", schemaInfo.getAppId());
        map.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
        map.put("enter_from", "homepage_fresh");
        map.put("position", "top_fixed");
        C1002310c54.LIZJ("mp_click", map);
    }

    public static void LIZJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
        if (schemaInfo == null) {
            return;
        }
        HashMap map = new HashMap();
        if (BdpApiUtils.isMicroGameSchema(schema)) {
            map.put("_param_for_special", "micro_game");
        }
        if (BdpApiUtils.isMicroAppSchema(schema)) {
            map.put("_param_for_special", "micro_app");
        }
        map.put("mp_id", schemaInfo.getAppId());
        map.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
        map.put("enter_from", "homepage_fresh");
        map.put("position", "top_fixed");
        C1002310c54.LIZJ("mp_show", map);
    }

    public static void LIZLLL(NearbyPageType pageType, String str, String str2) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C979750bUg.LJIIJ(pageType));
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        if (StringUtilKt.isNotNullOrEmpty(str2)) {
            eventMapBuilderNewBuilder.appendParam("current_location_city", str2);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("all_transformer_show", mapBuilder);
    }
}
