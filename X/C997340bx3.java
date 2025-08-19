package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bx3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997340bx3 {
    public static final Set<String> LIZ = new HashSet();

    public static void LIZ(Aweme aweme, NearbyPageType pageType, String str, int i) {
        String aid;
        Integer numValueOf = null;
        if ((i & 8) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_id", aid);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("error_code", -1);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(pageType));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_feed_dual_preview_failed", mapBuilder);
    }

    public static void LIZIZ(Aweme aweme, NearbyPageType pageType, NearbyC2CardData nearbyC2CardData, Map map) {
        String str;
        String aid;
        Integer numValueOf;
        String str2;
        HashMap<String, String> nearbyTrackParam;
        HashMap<String, String> nearbyTrackParam2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        int positionInModule$default = 0;
        if (aweme != null && aweme.isLive()) {
            str = "live";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        if (aweme != null && aweme.isMultiImage()) {
            str = "picture";
        }
        String str3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_id", aid);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(pageType));
        eventMapBuilderNewBuilder.appendParam("enter_from", pageType.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType));
        eventMapBuilderNewBuilder.appendParam("feed_type", str);
        if (nearbyC2CardData != null) {
            positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null);
        }
        eventMapBuilderNewBuilder.appendParam("show_order", String.valueOf(positionInModule$default + 1));
        if (aweme != null && (nearbyTrackParam2 = aweme.getNearbyTrackParam()) != null) {
            str2 = nearbyTrackParam2.get("poi_device_distance_m");
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", str2);
        eventMapBuilderNewBuilder.appendParam("tab_city", NearbyC2CardMobUtils.LJII(pageType));
        if (aweme != null && (nearbyTrackParam = aweme.getNearbyTrackParam()) != null) {
            str3 = nearbyTrackParam.get("tab_city_code");
        }
        eventMapBuilderNewBuilder.appendParam("tab_city_code", str3);
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_feed_dual_preview_start", mapBuilder);
    }
}
