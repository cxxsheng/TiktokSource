package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983970bbU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(NearbyPageType pageType, ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        int bubbleCategory = bubble.getBubbleCategory();
        if (bubbleCategory != 1) {
            if (bubbleCategory == 2) {
                LJII(pageType, bubble, "fresh_tool_bubble_show", null);
                return;
            }
            return;
        }
        LJIIIIZZ(pageType, bubble, "fresh_tool_intro_show", null);
    }

    public static void LJI(NearbyPageType pageType, ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        C978470bSc c978470bSc = new C978470bSc("groupon_top_tool_bubble", NearbyBaseMonitorType.REPORT_TEA);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "expose"));
        NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
        c978470bSc.LIZLLL(mapMutableMapOf, nearbyMonitorParameterType);
        c978470bSc.LIZLLL(LIZ(pageType, bubble), nearbyMonitorParameterType);
        c978470bSc.report();
    }

    public static Map LIZ(NearbyPageType nearbyPageType, ElementGuideBubbleStruct elementGuideBubbleStruct) {
        String style;
        Integer numValueOf;
        String target;
        Pair[] pairArr = new Pair[5];
        String name = null;
        if (elementGuideBubbleStruct != null) {
            style = elementGuideBubbleStruct.getStyle();
        } else {
            style = null;
        }
        pairArr[0] = TuplesKt.to("type", style);
        if (elementGuideBubbleStruct != null) {
            numValueOf = Integer.valueOf(elementGuideBubbleStruct.getBubbleCategory());
        } else {
            numValueOf = null;
        }
        pairArr[1] = TuplesKt.to("category", String.valueOf(numValueOf));
        pairArr[2] = TuplesKt.to("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyPageType));
        if (elementGuideBubbleStruct != null) {
            target = elementGuideBubbleStruct.getTarget();
        } else {
            target = null;
        }
        pairArr[3] = TuplesKt.to("entrance_name", target);
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(nearbyPageType);
        if (cityBeanLIZIZ != null) {
            name = cityBeanLIZIZ.getName();
        }
        pairArr[4] = TuplesKt.to("current_location_city", name);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static void LIZIZ(NearbyPageType pageType, ElementGuideBubbleStruct bubble, String str) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        int bubbleCategory = bubble.getBubbleCategory();
        if (bubbleCategory != 1) {
            if (bubbleCategory == 2) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("tool_bubble_click_type", str);
                LJII(pageType, bubble, "fresh_tool_bubble_click", linkedHashMap);
                return;
            }
            return;
        }
        LJIIIIZZ(pageType, bubble, "fresh_tool_intro_click", null);
    }

    public static void LJFF(NearbyPageType pageType, ElementGuideBubbleStruct elementGuideBubbleStruct, String reason) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C978470bSc c978470bSc = new C978470bSc("groupon_top_tool_bubble_failed_reason", NearbyBaseMonitorType.REPORT_TEA);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "expose"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason));
        NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
        c978470bSc.LIZLLL(mapMutableMapOf, nearbyMonitorParameterType);
        c978470bSc.LIZLLL(LIZ(pageType, elementGuideBubbleStruct), nearbyMonitorParameterType);
        c978470bSc.report();
    }

    public static void LIZJ(NearbyPageType pageType, ElementGuideBubbleStruct bubble, String str) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        int bubbleCategory = bubble.getBubbleCategory();
        if (bubbleCategory != 1) {
            if (bubbleCategory != 2) {
                if (bubbleCategory == 4) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("disappear_reason", str);
                    LJII(pageType, bubble, "homepage_life_tab_bubble_disappear", linkedHashMap);
                    return;
                }
                return;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("disappear_reason", str);
            LJII(pageType, bubble, "fresh_tool_bubble_disappear", linkedHashMap2);
            return;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("disappear_reason", str);
        LJIIIIZZ(pageType, bubble, "fresh_tool_intro_disappear", linkedHashMap3);
    }

    public static void LJ(NearbyPageType pageType, C978470bSc closeTechMonitor, ElementGuideBubbleStruct bubble, String action) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(closeTechMonitor, "closeTechMonitor");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        Intrinsics.checkNotNullParameter(action, "action");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", action));
        NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
        closeTechMonitor.LIZLLL(mapMutableMapOf, nearbyMonitorParameterType);
        closeTechMonitor.LIZLLL(LIZ(pageType, bubble), nearbyMonitorParameterType);
        closeTechMonitor.LJ();
    }

    public static void LJIIIIZZ(NearbyPageType nearbyPageType, ElementGuideBubbleStruct elementGuideBubbleStruct, String str, Map map) {
        C1B2O fragment;
        HashMap map2 = new HashMap();
        map2.put("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyPageType));
        if (map != null) {
            map2.putAll(map);
        }
        C978920bTL.LJ(map2, elementGuideBubbleStruct.getTrackParams());
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(nearbyPageType);
        if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            C1008860cFd.LJIIJJI(fragment, "c47327.d972561", map2);
        }
        C1002310c54.LIZJ(str, map2);
    }

    public static void LJII(NearbyPageType nearbyPageType, ElementGuideBubbleStruct elementGuideBubbleStruct, String str, Map map) {
        String str2;
        String name;
        String str3;
        C1B2O fragment;
        boolean zAreEqual = Intrinsics.areEqual(elementGuideBubbleStruct.getStyle(), "guide_tips");
        HashMap map2 = new HashMap();
        map2.put("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyPageType));
        if (zAreEqual) {
            str2 = "toast";
        } else {
            str2 = "bubble";
        }
        map2.put("tool_notice_category", str2);
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(nearbyPageType);
        if (cityBeanLIZIZ == null || (name = cityBeanLIZIZ.getName()) == null) {
            name = "";
        }
        map2.put("current_location_city", name);
        map2.put("life_extra_info", C987290bgq.LIZIZ(nearbyPageType));
        if (map != null) {
            map2.putAll(map);
        }
        C978920bTL.LJ(map2, elementGuideBubbleStruct.getTrackParams());
        if (zAreEqual) {
            str3 = "c47327.d246158";
        } else {
            str3 = "c47327.d482502";
        }
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(nearbyPageType);
        if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            C1008860cFd.LJIIJJI(fragment, str3, map2);
        }
        C1002310c54.LIZJ(str, map2);
    }
}
