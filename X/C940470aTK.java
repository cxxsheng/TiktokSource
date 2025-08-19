package X;

import android.content.Context;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aTK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940470aTK {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ(FeedItem feedItem, String enterFromMerge, String enterMethod) {
        boolean z;
        Appointment appointment;
        String anchorIdStr;
        String string;
        String string2;
        Room room;
        Room room2;
        Room room3;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HashMap map = new HashMap();
        map.put("enter_from_merge", enterFromMerge);
        map.put("enter_method", enterMethod);
        int compoundSceneType = 0;
        if (feedItem.getRoom() != null) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (!z ? (appointment = feedItem.appointment) == null || (anchorIdStr = appointment.getAnchorIdStr()) == null : (room3 = feedItem.getRoom()) == null || (anchorIdStr = room3.getAnchorId()) == null) {
            anchorIdStr = "";
        }
        map.put("anchor_id", anchorIdStr);
        if (feedItem.getRoom() == null || (room2 = feedItem.getRoom()) == null || (string = Long.valueOf(room2.getId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        Appointment appointment2 = feedItem.appointment;
        if (appointment2 == null || (string2 = Long.valueOf(appointment2.appointmentId).toString()) == null) {
            string2 = "";
        }
        map.put("appointment_id", string2);
        map.put("action_type", "click");
        String strRequestId = feedItem.requestId();
        if (strRequestId == null) {
            strRequestId = "";
        }
        map.put("request_id", strRequestId);
        Room room4 = feedItem.getRoom();
        if (room4 != null) {
            map.put("visibility_range", String.valueOf(room4.visibilityRange));
        }
        String strLogPb = feedItem.logPb();
        if (strLogPb != null) {
            str = strLogPb;
        }
        map.put("log_pb", str);
        if (feedItem.getRoom() != null && (room = feedItem.getRoom()) != null && room.isMergeVSRoom()) {
            C930870aDq c930870aDq = LiveVSLog.p;
            Room room5 = feedItem.getRoom();
            Intrinsics.checkNotNullExpressionValue(room5, "getRoom(...)");
            c930870aDq.getClass();
            map.putAll(C930870aDq.LIZIZ(room5).LIZ());
            map.put("vs_screen_type", "portrait");
        }
        map.put("is_ad", String.valueOf(feedItem.isAd));
        Room room6 = feedItem.getRoom();
        if (room6 != null) {
            compoundSceneType = room6.getCompoundSceneType();
        }
        map.put("dual_live_type", String.valueOf(compoundSceneType));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(true ^ mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return map;
    }

    public static HashMap LIZIZ(FeedItem feedItem, Context context, String enterFromMerge, String enterMethod) {
        String str;
        String anchorIdStr;
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HashMap mapLIZ = LIZ(feedItem, enterFromMerge, enterMethod);
        Appointment appointment = feedItem.appointment;
        if (appointment != null && Intrinsics.areEqual(appointment.isReserved, Boolean.TRUE)) {
            str = "booking";
        } else {
            str = "not_booking";
        }
        mapLIZ.put("booking_status", str);
        Appointment appointment2 = feedItem.appointment;
        String str3 = "";
        if (appointment2 == null || (anchorIdStr = appointment2.getAnchorIdStr()) == null) {
            anchorIdStr = "";
        }
        mapLIZ.put("booking_anchor_id", anchorIdStr);
        Appointment appointment3 = feedItem.appointment;
        if (appointment3 != null && (string = Long.valueOf(appointment3.appointmentId).toString()) != null) {
            str3 = string;
        }
        mapLIZ.put("appointment_id", str3);
        mapLIZ.put("announce_type", "single");
        boolean zLJFF = NotificationManager.LIZ().LJFF();
        if (C0HDD.LIZJ(context)) {
            if (zLJFF) {
                str2 = "inner_and_outer";
            } else {
                str2 = "outer";
            }
        } else if (zLJFF) {
            str2 = "inner";
        } else {
            str2 = "none";
        }
        mapLIZ.put("push_open_type", str2);
        return mapLIZ;
    }
}
