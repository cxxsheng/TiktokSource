package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721020umH {
    public static void LIZ(RipsChatRoomFragment ripsChatRoomFragment, SessionInfo sessionInfo) {
        String str;
        ChatRoomEnterType chatRoomEnterType;
        String str2;
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (ripsChatRoomFragment != null) {
            ripsChatRoomFragment.w(true);
        }
        String enterFromForMob = sessionInfo.getEnterFromForMob();
        String conversationId = sessionInfo.getConversationId();
        String uid = null;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            uid = fromUser.getUid();
        }
        if (uid == null) {
            uid = "";
        }
        if (sessionInfo.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        C1854550yFe.LJI(enterFromForMob, conversationId, uid, str, "click_button");
        if (sessionInfo.getScene() == 2) {
            C1752710vbO.LIZ("click_close_button", sessionInfo.getAwemeIsSingleLayout());
        }
        boolean zIsGroupChat = sessionInfo.isGroupChat();
        ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
        chatRoomEvent.LIZ = "event_closed";
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("refer", "button");
        pairArr[1] = TuplesKt.to("mode", "half");
        if (zIsGroupChat) {
            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
        } else {
            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
        }
        pairArr[2] = TuplesKt.to("type", chatRoomEnterType.getValue());
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (Intrinsics.areEqual(sessionInfo.getEnterFromForMob(), "dy_open_client") || Intrinsics.areEqual(sessionInfo.getEnterFromForMob(), "dy_open")) {
            Map<String, String> logExtras = sessionInfo.getLogExtras();
            if (logExtras == null || (str2 = logExtras.get("client_key")) == null) {
                str2 = "";
            }
            mapHashMapOf.put("client_key", str2);
        }
        chatRoomEvent.LIZIZ = mapHashMapOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(chatRoomEvent.getEvent());
        IMLog.LIZIZ("ChatRoomEvent", StringBuilderCache.release(sb));
        EventBusWrapper.post(chatRoomEvent);
    }
}
