package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W50, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W50 {
    public static final Map<String, String> LIZ;

    static {
        String str;
        Pair[] pairArr = new Pair[22];
        pairArr[0] = TuplesKt.to("receive_push_range", "push");
        pairArr[1] = TuplesKt.to("follow_new_video_push", "follow_new_video_push");
        pairArr[2] = TuplesKt.to("friend_new_video_push", "friend_new_video_push");
        pairArr[3] = TuplesKt.to("recommend_video_push", "recommend_video_push");
        pairArr[4] = TuplesKt.to("hot_topics_push", "hot_video_push");
        pairArr[5] = TuplesKt.to("friend_room_push", "friend_room_push");
        pairArr[6] = TuplesKt.to("official_push", "official_push");
        pairArr[7] = TuplesKt.to("activity_push", "activity_push");
        pairArr[8] = TuplesKt.to("pigeon_kefu_outside_push", "customer_service_push");
        pairArr[9] = TuplesKt.to("pigeon_poi_cs_push", "poi_im_customer_service_push");
        pairArr[10] = TuplesKt.to("logistics_push", "order_push");
        pairArr[11] = TuplesKt.to("view_history_push", "view_history_push");
        pairArr[12] = TuplesKt.to("profile_visitor_push", "profile_visitor_push");
        pairArr[13] = TuplesKt.to("im_other_user_push", "multi_account_message_accept");
        pairArr[14] = TuplesKt.to("urge_update_push", "urge_update_push");
        pairArr[15] = TuplesKt.to("shoot_push", "shoot_video_push");
        pairArr[16] = TuplesKt.to("urge_update_push", "urge_update_push");
        if (!C232900oO.LIZ()) {
            str = "when_to_push";
        } else {
            str = "top_banner_inner_push";
        }
        pairArr[17] = TuplesKt.to("when_to_push", str);
        pairArr[18] = TuplesKt.to("recommend_live_push", "live_rec_push");
        pairArr[19] = TuplesKt.to("follow_live_push", "follow_only_live_push");
        pairArr[20] = TuplesKt.to("friend_live_push", "social_friend_only_live_push");
        pairArr[21] = TuplesKt.to("mate_apply_push", "friend_request_push");
        LIZ = MapsKt__MapsKt.mapOf(pairArr);
    }

    public static void LIZJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "notification_setting");
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        eventMapBuilderNewBuilder.appendParam("guide_type", "modal_view");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("out_app_notify_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.mob.NoticeSettingMobHelper", "com.ss.android.ugc.aweme.setting.mob.NoticeSettingMobHelper", "mobOutAppNotifyGuide", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZ(int i, String itemTag) {
        String strRelease;
        boolean z;
        Intrinsics.checkNotNullParameter(itemTag, "itemTag");
        String str = LIZ.get(itemTag);
        if (str != null) {
            itemTag = str;
        }
        if (i != 0) {
            z = true;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("social_friend_only_");
                    sb.append(itemTag);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("follow_only_");
                    sb2.append(itemTag);
                    strRelease = StringBuilderCache.release(sb2);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("all_");
                sb3.append(itemTag);
                strRelease = StringBuilderCache.release(sb3);
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("no_");
            sb4.append(itemTag);
            strRelease = StringBuilderCache.release(sb4);
            z = false;
        }
        LIZLLL(strRelease, z, "notification_setting");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.setting.model.PushPermissionGuideResponse r10, int r11, java.lang.String r12) {
        /*
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r6 = "out_app_notify_guide"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "notification_setting"
            r3.appendParam(r1, r0)
            java.lang.String r5 = "event_type"
            r3.appendParam(r5, r12)
            java.lang.String r1 = "guide_type"
            java.lang.String r0 = "modal_view"
            r3.appendParam(r1, r0)
            java.lang.String r4 = ""
            if (r11 == 0) goto L79
            r0 = 1
            if (r11 == r0) goto L76
            r0 = 2
            if (r11 == r0) goto L73
            r0 = 3
            if (r11 == r0) goto L79
            r1 = r4
        L31:
            java.lang.String r0 = "selection_type"
            r3.appendParam(r0, r1)
            long r1 = r10.getGroupId()
            java.lang.String r0 = "group_id"
            r3.appendParam(r0, r1)
            java.lang.String r2 = "rule_id"
            long r0 = r10.LJFF()
            r3.appendParam(r2, r0)
            java.util.Map r0 = r10.getExtraData()
            r1 = 0
            if (r0 == 0) goto L53
            java.lang.Object r1 = r0.get(r5)
        L53:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L5c
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L5c
            r4 = r1
        L5c:
            java.lang.String r0 = "show_reason"
            r3.appendParam(r0, r4)
            java.util.Map r7 = r3.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.setting.mob.NoticeSettingMobHelper"
            java.lang.String r9 = "com.ss.android.ugc.aweme.setting.mob.NoticeSettingMobHelper"
            java.lang.String r10 = "mobOutAppNotifyGuide"
            java.lang.String r11 = "(Lcom/ss/android/ugc/aweme/setting/model/PushPermissionGuideResponse;ILjava/lang/String;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        L73:
            java.lang.String r1 = "only_follow"
            goto L31
        L76:
            java.lang.String r1 = "all"
            goto L31
        L79:
            java.lang.String r1 = "only_friend"
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0W50.LIZIZ(com.ss.android.ugc.aweme.setting.model.PushPermissionGuideResponse, int, java.lang.String):void");
    }

    public static void LIZLLL(String tag, boolean z, String enterFrom) {
        String str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String str2 = LIZ.get(tag);
        if (str2 != null) {
            tag = str2;
        }
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("label", tag);
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (TextUtils.equals(tag, "live_push")) {
            eventMapBuilderNewBuilder.appendParam("request_page", "setting");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.mob.NoticeSettingMobHelper", "com.ss.android.ugc.aweme.setting.mob.NoticeSettingMobHelper", "mobPushEvent", "(Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }
}
