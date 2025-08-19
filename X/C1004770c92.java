package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponVersionFlagAB;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004770c92 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        if (nearbyGeneralBubbleStruct != null) {
            Integer bubbleAction = nearbyGeneralBubbleStruct.getBubbleAction();
            int value = NearbyGeneralBubbleAction.ACTION_SHOW_BUBBLE.getValue();
            if (bubbleAction != null && bubbleAction.intValue() == value && nearbyGeneralBubbleStruct.getNotDotUndertake() != 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Map LIZIZ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        String source;
        String migrateExtra;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (nearbyGeneralBubbleStruct == null || (source = nearbyGeneralBubbleStruct.getSource()) == null) {
            source = "unknown";
        }
        linkedHashMap.put("biz_source", source);
        linkedHashMap.put("has_undertake_dot", Integer.valueOf(LIZ(nearbyGeneralBubbleStruct) ? 1 : 0));
        linkedHashMap.put("aweme_homepage_reach_key_version_flag", Integer.valueOf(MsgReachGrouponVersionFlagAB.LIZ()));
        if (nearbyGeneralBubbleStruct == null || (migrateExtra = nearbyGeneralBubbleStruct.getMigrateExtra()) == null) {
            migrateExtra = "";
        }
        linkedHashMap.put("migrate_extra", migrateExtra);
        return linkedHashMap;
    }

    public static void LJ(NearbyGeneralBubbleStruct dslStruct) {
        String grouponDotComponentId;
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        int iLIZ = MsgReachGrouponVersionFlagAB.LIZ();
        if (iLIZ == 0) {
            return;
        }
        Integer bubbleAction = dslStruct.getBubbleAction();
        int value = NearbyGeneralBubbleAction.ACTION_SHOW_BUBBLE.getValue();
        if (bubbleAction != null && bubbleAction.intValue() == value) {
            grouponDotComponentId = dslStruct.getGrouponBubbleComponentId();
        } else {
            int value2 = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
            if (bubbleAction != null && bubbleAction.intValue() == value2) {
                grouponDotComponentId = dslStruct.getGrouponDotComponentId();
            } else {
                grouponDotComponentId = null;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("component_id", grouponDotComponentId);
        eventMapBuilderNewBuilder.appendParam("bubble_id", dslStruct.getBubbleId());
        eventMapBuilderNewBuilder.appendParam("bubble_action", dslStruct.getBubbleAction());
        eventMapBuilderNewBuilder.appendParam("bubble_type_category", dslStruct.getBubbleTypeCategory());
        eventMapBuilderNewBuilder.appendParam("notice_category", dslStruct.getNoticeCategory());
        eventMapBuilderNewBuilder.appendParam("has_undertake_dot", LIZ(dslStruct) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("page_type", dslStruct.getPageType());
        eventMapBuilderNewBuilder.appendParam("has_groupon_tab", C2401111IsM.LIZIZ.z7() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("biz_source", dslStruct.getSource());
        eventMapBuilderNewBuilder.appendParam("aweme_homepage_reach_key_version_flag", iLIZ);
        eventMapBuilderNewBuilder.appendParam("migrate_extra", dslStruct.getMigrateExtra());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mr_groupon_short_link_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.notmaintenance.bottomtab.msgreach.MsgReachGrouponBuyMobHelper", "com.ss.android.ugc.aweme.notmaintenance.bottomtab.msgreach.MsgReachGrouponBuyMobHelper", "mobShortLinkMonitor", "(Lcom/ss/android/ugc/aweme/homepage/api/data/NearbyGeneralBubbleStruct;)V", "0");
    }

    public static Map LIZJ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, boolean z, boolean z2) {
        String source;
        String migrateExtra;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (nearbyGeneralBubbleStruct == null || (source = nearbyGeneralBubbleStruct.getSource()) == null) {
            source = "unknown";
        }
        linkedHashMap.put("biz_source", source);
        linkedHashMap.put("from_downgrade_refresh", Integer.valueOf(z ? 1 : 0));
        linkedHashMap.put("from_undertake", Integer.valueOf(LIZ(nearbyGeneralBubbleStruct) ? 1 : 0));
        linkedHashMap.put("from_cache", Integer.valueOf(z2 ? 1 : 0));
        linkedHashMap.put("aweme_homepage_reach_key_version_flag", Integer.valueOf(MsgReachGrouponVersionFlagAB.LIZ()));
        if (nearbyGeneralBubbleStruct == null || (migrateExtra = nearbyGeneralBubbleStruct.getMigrateExtra()) == null) {
            migrateExtra = "";
        }
        linkedHashMap.put("migrate_extra", migrateExtra);
        return linkedHashMap;
    }

    public static void LIZLLL(String componentId, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, boolean z, Integer num) {
        String bubbleId;
        Integer bubbleAction;
        String bubbleTypeCategory;
        String noticeCategory;
        int i;
        String source;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        int iLIZ = MsgReachGrouponVersionFlagAB.LIZ();
        if (iLIZ == 0) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        String migrateExtra = null;
        if (nearbyGeneralBubbleStruct != null) {
            bubbleId = nearbyGeneralBubbleStruct.getBubbleId();
        } else {
            bubbleId = null;
        }
        eventMapBuilderNewBuilder.appendParam("bubble_id", bubbleId);
        if (nearbyGeneralBubbleStruct != null) {
            bubbleAction = nearbyGeneralBubbleStruct.getBubbleAction();
        } else {
            bubbleAction = null;
        }
        eventMapBuilderNewBuilder.appendParam("bubble_action", bubbleAction);
        if (nearbyGeneralBubbleStruct != null) {
            bubbleTypeCategory = nearbyGeneralBubbleStruct.getBubbleTypeCategory();
        } else {
            bubbleTypeCategory = null;
        }
        eventMapBuilderNewBuilder.appendParam("bubble_type_category", bubbleTypeCategory);
        if (nearbyGeneralBubbleStruct != null) {
            noticeCategory = nearbyGeneralBubbleStruct.getNoticeCategory();
        } else {
            noticeCategory = null;
        }
        eventMapBuilderNewBuilder.appendParam("notice_category", noticeCategory);
        eventMapBuilderNewBuilder.appendParam("has_undertake_dot", LIZ(nearbyGeneralBubbleStruct) ? 1 : 0);
        int i2 = 1;
        if (nearbyGeneralBubbleStruct != null && nearbyGeneralBubbleStruct.isRebootDot()) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_reboot_recover", i);
        if (nearbyGeneralBubbleStruct == null || (source = nearbyGeneralBubbleStruct.getSource()) == null) {
            source = "unknown";
        }
        eventMapBuilderNewBuilder.appendParam("biz_source", source);
        eventMapBuilderNewBuilder.appendParam("aweme_homepage_reach_key_version_flag", iLIZ);
        eventMapBuilderNewBuilder.appendParam("is_remove", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("dot_remove_type", num);
        if (nearbyGeneralBubbleStruct != null) {
            migrateExtra = nearbyGeneralBubbleStruct.getMigrateExtra();
        }
        eventMapBuilderNewBuilder.appendParam("migrate_extra", migrateExtra);
        if (nearbyGeneralBubbleStruct == null || !nearbyGeneralBubbleStruct.isDotAfterBubbleDismiss()) {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("from_undertake", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mr_groupon_model_receive", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.notmaintenance.bottomtab.msgreach.MsgReachGrouponBuyMobHelper", "com.ss.android.ugc.aweme.notmaintenance.bottomtab.msgreach.MsgReachGrouponBuyMobHelper", "mobModelReceive", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/homepage/api/data/NearbyGeneralBubbleStruct;ZLjava/lang/Integer;)V", "0");
    }
}
