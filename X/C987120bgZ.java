package X;

import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.RedDotAnimationStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceStruct;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987120bgZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Map map, EventMapBuilder eventMapBuilder) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    eventMapBuilder.appendParam(str, value.toString());
                }
            }
        }
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, EntranceStruct entranceStruct, NearbyPageType nearbyPageType, boolean z, ElementGuideBubbleStruct elementGuideBubbleStruct) {
        RedDotAnimationStruct animation;
        int i;
        String name;
        String str;
        String str2;
        Map<String, Object> trackParams;
        String dotText;
        String str3;
        Map<String, Object> trackParams2;
        String dotText2;
        if (eventMapBuilder != null) {
            Map<String, Object> trackParams3 = entranceStruct.getTrackParams();
            if (trackParams3 != null) {
                LIZIZ(trackParams3, eventMapBuilder);
            }
            eventMapBuilder.appendParam("tool_has_red_dot", z ? 1 : 0);
            GrouponRedDotStruct redDot = entranceStruct.getRedDot();
            Integer numValueOf = null;
            if (redDot != null) {
                animation = redDot.getAnimation();
            } else {
                animation = null;
            }
            int i2 = 1;
            if (animation != null) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilder.appendParam("tool_has_animation", i);
            String str4 = "";
            if (z) {
                GrouponRedDotStruct redDot2 = entranceStruct.getRedDot();
                if (redDot2 != null) {
                    dotText = redDot2.getDotText();
                } else {
                    dotText = null;
                }
                if (DitoExtUtilsKt.isNotNullOrEmpty(dotText)) {
                    if (redDot2 == null || (dotText2 = redDot2.getDotText()) == null) {
                        dotText2 = "";
                    }
                    eventMapBuilder.appendParam("tool_red_dot_text", dotText2);
                    str3 = "num_dot";
                } else {
                    str3 = "yellow_dot";
                }
                eventMapBuilder.appendParam("tool_red_dot_type", str3);
                if (redDot2 != null && (trackParams2 = redDot2.getTrackParams()) != null) {
                    LIZIZ(trackParams2, eventMapBuilder);
                }
            }
            if (elementGuideBubbleStruct == null) {
                i2 = 0;
            }
            eventMapBuilder.appendParam("tool_has_bubble", i2);
            if (elementGuideBubbleStruct != null && (trackParams = elementGuideBubbleStruct.getTrackParams()) != null) {
                LIZIZ(trackParams, eventMapBuilder);
            }
            NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(nearbyPageType);
            if (cityBeanLIZIZ != null) {
                name = cityBeanLIZIZ.getName();
            } else {
                name = null;
            }
            eventMapBuilder.appendParam("current_location_city", name);
            eventMapBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyPageType));
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(nearbyPageType);
            if (c993790brKLJIIL == null || (str = c993790brKLJIIL.LJII) == null) {
                str = "";
            }
            eventMapBuilder.appendParam("bubble_type_category", str);
            C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(nearbyPageType);
            if (c993790brKLJIIL2 != null && (str2 = c993790brKLJIIL2.LJI) != null) {
                str4 = str2;
            }
            eventMapBuilder.appendParam("notice_category", str4);
            C993790brK c993790brKLJIIL3 = C989900bl3.LJIIL(nearbyPageType);
            if (c993790brKLJIIL3 != null) {
                numValueOf = Integer.valueOf(c993790brKLJIIL3.LJJI);
            }
            int iLIZIZ = C547560LSt.LIZIZ(0, numValueOf);
            if (iLIZIZ != 0) {
                eventMapBuilder.appendParam("bubble_type", iLIZIZ);
            }
            eventMapBuilder.appendParam("enter_from", nearbyPageType.getEnterFrom());
            eventMapBuilder.appendParam("life_extra_info", C987290bgq.LIZIZ(nearbyPageType));
        }
    }

    public static void LIZJ(final EntranceStruct entranceData, final NearbyPageType pageType, final boolean z, boolean z2, ElementGuideBubbleStruct elementGuideBubbleStruct, final Map map) {
        final ElementGuideBubbleStruct bubble = elementGuideBubbleStruct;
        Intrinsics.checkNotNullParameter(entranceData, "entranceData");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (z2) {
            bubble = entranceData.getBubble();
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bgd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                EntranceStruct entranceStruct = entranceData;
                NearbyPageType nearbyPageType = pageType;
                boolean z3 = z;
                ElementGuideBubbleStruct elementGuideBubbleStruct2 = bubble;
                Map<String, Object> map2 = map;
                C987120bgZ.LIZ(eventMapBuilderNewBuilder, entranceStruct, nearbyPageType, z3, elementGuideBubbleStruct2);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C987120bgZ.LIZIZ(map2, eventMapBuilderNewBuilder);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("fresh_transformer_show", mapBuilder);
            }
        });
    }
}
