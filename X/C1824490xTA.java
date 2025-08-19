package X;

import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824490xTA {
    public static Conversation LIZ(String str, List uids) {
        String str2;
        Intrinsics.checkNotNullParameter(uids, "uids");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            boolean z = true;
            if (uids.size() != 1) {
                z = false;
            }
            if (!z || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(uids)) == null) {
                return null;
            }
            return C1723450uqC.LIZ().LJII(C1754620veT.LIZJ(str2));
        }
        return conversationLJII;
    }

    public static void LIZIZ(String event, XrMediaType xrMediaType, String chatType, Conversation conversation, XrRoomInfo xrRoomInfo, Pair[] extra) {
        String conversationId;
        String value;
        Long lValueOf;
        String strLIZ;
        String strLIZIZ;
        String strLIZLLL;
        String strLJIIZILJ;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C1836210xm4.LIZ());
        eventMapBuilderNewBuilder.appendParam("chat_type", chatType);
        String strLJFF = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        eventMapBuilderNewBuilder.appendParam("conversation_id", conversationId);
        if (xrMediaType != null) {
            value = xrMediaType.getValue();
        } else {
            value = null;
        }
        eventMapBuilderNewBuilder.appendParam("media_type", value);
        if (conversation != null) {
            lValueOf = Long.valueOf(C02RQ.LIZIZ(conversation.getConversationId()));
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", lValueOf);
        if (xrRoomInfo != null) {
            strLIZ = C1816950xH0.LIZ(xrRoomInfo);
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("before_chat_type", strLIZ);
        if (xrRoomInfo != null) {
            strLIZIZ = C1816950xH0.LIZIZ(xrRoomInfo);
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("before_conversation_id", strLIZIZ);
        if (xrRoomInfo != null) {
            strLIZLLL = C1816950xH0.LIZLLL(xrRoomInfo);
        } else {
            strLIZLLL = null;
        }
        eventMapBuilderNewBuilder.appendParam("before_media_type", strLIZLLL);
        if (xrRoomInfo != null) {
            strLJIIZILJ = xrRoomInfo.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("before_room_id", strLJIIZILJ);
        if (xrRoomInfo != null) {
            strLJFF = C1816950xH0.LJFF(xrRoomInfo);
        }
        eventMapBuilderNewBuilder.appendParam("before_to_user_id", strLJFF);
        for (Pair pair : extra) {
            eventMapBuilderNewBuilder.appendParam((String) pair.getFirst(), (String) pair.getSecond());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.utils.ICallerBusyChecker", "com.bytedance.android.xr.utils.ICallerBusyChecker$DefaultImpls", "logBusy", "(Lcom/bytedance/android/xr/utils/ICallerBusyChecker;Ljava/lang/String;Lcom/bytedance/android/xrsdk/api/model/XrMediaType;Ljava/lang/String;Lcom/bytedance/im/core/model/Conversation;Lcom/bytedance/android/xr/group/room/XrRoomInfo;[Lkotlin/Pair;)V", ProfileManager.VERSION);
    }
}
