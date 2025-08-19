package X;

import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824500xTB {
    public static void LIZ(String event, XrRoomInfo xrRoomInfo, XrRoomInfo xrRoomInfo2, Pair... extra) {
        String strLIZ;
        String strLIZIZ;
        String strLIZLLL;
        String strLJIIZILJ;
        String strLJFF;
        String strLIZ2;
        String strLIZIZ2;
        String strLIZLLL2;
        String strLJIIZILJ2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C1836210xm4.LIZ());
        String strLJFF2 = null;
        if (xrRoomInfo2 != null) {
            strLIZ = C1816950xH0.LIZ(xrRoomInfo2);
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", strLIZ);
        if (xrRoomInfo2 != null) {
            strLIZIZ = C1816950xH0.LIZIZ(xrRoomInfo2);
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("conversation_id", strLIZIZ);
        if (xrRoomInfo2 != null) {
            strLIZLLL = C1816950xH0.LIZLLL(xrRoomInfo2);
        } else {
            strLIZLLL = null;
        }
        eventMapBuilderNewBuilder.appendParam("media_type", strLIZLLL);
        if (xrRoomInfo2 != null) {
            strLJIIZILJ = xrRoomInfo2.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", strLJIIZILJ);
        if (xrRoomInfo2 != null) {
            strLJFF = C1816950xH0.LJFF(xrRoomInfo2);
        } else {
            strLJFF = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", strLJFF);
        if (xrRoomInfo != null) {
            strLIZ2 = C1816950xH0.LIZ(xrRoomInfo);
        } else {
            strLIZ2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("before_chat_type", strLIZ2);
        if (xrRoomInfo != null) {
            strLIZIZ2 = C1816950xH0.LIZIZ(xrRoomInfo);
        } else {
            strLIZIZ2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("before_conversation_id", strLIZIZ2);
        if (xrRoomInfo != null) {
            strLIZLLL2 = C1816950xH0.LIZLLL(xrRoomInfo);
        } else {
            strLIZLLL2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("before_media_type", strLIZLLL2);
        if (xrRoomInfo != null) {
            strLJIIZILJ2 = xrRoomInfo.LJIIZILJ();
        } else {
            strLJIIZILJ2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("before_room_id", strLJIIZILJ2);
        if (xrRoomInfo != null) {
            strLJFF2 = C1816950xH0.LJFF(xrRoomInfo);
        }
        eventMapBuilderNewBuilder.appendParam("before_to_user_id", strLJFF2);
        for (Pair pair : extra) {
            eventMapBuilderNewBuilder.appendParam((String) pair.getFirst(), (String) pair.getSecond());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.utils.ICalleeBusyChecker", "com.bytedance.android.xr.utils.ICalleeBusyChecker$DefaultImpls", "logBusy", "(Lcom/bytedance/android/xr/utils/ICalleeBusyChecker;Ljava/lang/String;Lcom/bytedance/android/xr/group/room/XrRoomInfo;Lcom/bytedance/android/xr/group/room/XrRoomInfo;[Lkotlin/Pair;)V", ProfileManager.VERSION);
    }
}
