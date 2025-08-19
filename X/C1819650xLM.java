package X;

import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xLM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819650xLM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String reason, XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        XrRtcLogger.LIZ.LJFF("video_call_dev_security_exception_v2", reason, null);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("msg", reason);
        eventMapBuilderNewBuilder.appendParam("role", roomInfo.LIZ);
        String strLJIIZILJ = roomInfo.LJIIZILJ();
        if (strLJIIZILJ == null) {
            strLJIIZILJ = "";
        }
        eventMapBuilderNewBuilder.appendParam("room_id", strLJIIZILJ);
        eventMapBuilderNewBuilder.appendParam("room_state", roomInfo.LJJIL);
        eventMapBuilderNewBuilder.appendParam("media_type", roomInfo.LJIILIIL());
        XrEnvImpl.LIZ.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_call_dev_security_exception_v2", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.monitor.XrtcInvalidMonitorLogger", "com.bytedance.android.xr.monitor.XrtcInvalidMonitorLogger", "sendSecurityMonitorEvent", "(Ljava/lang/String;Lcom/bytedance/android/xr/group/room/XrRoomInfo;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(String tag, String msg, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            XrRtcLogger.LIZ.LJFF(tag, msg, null);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag", tag);
        eventMapBuilderNewBuilder.appendParam("msg", msg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_xrtc_invalid_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.monitor.XrtcInvalidMonitorLogger", "com.bytedance.android.xr.monitor.XrtcInvalidMonitorLogger", "sendInvalidEvent", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
