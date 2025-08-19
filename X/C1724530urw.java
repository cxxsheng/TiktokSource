package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FastReplyMobInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0urw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724530urw {
    public static void LIZJ(Map map, Map map2) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static void LIZ(SessionInfo sessionInfo, Map target) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        SessionInfo.convertPramsFromLogExtra$default(sessionInfo, target, new String[]{"is_message_unread", "unread_message_cnt", "enter_chat_time", "gd_label", "widget_size", "live_is_anchor", "live_profile_user_id", "live_user_id", "live_video_id", "live_room_id", "live_request_id", "live_anchor_id", "live_action_type", "live_enter_method", "live_enter_from_merge", "enter_from_search", "video_id", "has_draft", "paste_input", "input_method_use_time", "con_session_id", "conv_short_id"}, false, 4, null);
    }

    public static C1724620us5 LIZIZ(C1724620us5 c1724620us5, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (c1724620us5 == null) {
            c1724620us5 = new C1724620us5();
        }
        C1744080vNT.LJII(c1724620us5);
        Map<String, String> linkedHashMap = c1724620us5.LJJII;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        c1724620us5.LJJII = linkedHashMap;
        if (c1724620us5.LJJIFFI == null) {
            c1724620us5.LJJIFFI = new LinkedHashMap();
        }
        FastReplyMobInfo fastReplyMobInfo = sessionInfo.getFastReplyMobInfo();
        if (fastReplyMobInfo != null) {
            List<String> eventTrackSourceList = fastReplyMobInfo.getEventTrackSourceList();
            if (eventTrackSourceList != null && (!eventTrackSourceList.isEmpty())) {
                c1724620us5.LJIILJJIL = eventTrackSourceList;
            }
            Map<String, String> sendMessageMobParams = fastReplyMobInfo.getSendMessageMobParams();
            if (sendMessageMobParams != null && (!sendMessageMobParams.isEmpty())) {
                LIZJ(c1724620us5.LJJIFFI, sendMessageMobParams);
            }
            Map<String, String> sendMessageResponseMobParams = fastReplyMobInfo.getSendMessageResponseMobParams();
            if (sendMessageResponseMobParams != null && (!sendMessageResponseMobParams.isEmpty())) {
                LIZJ(c1724620us5.LJJII, sendMessageResponseMobParams);
            }
        }
        LIZ(sessionInfo, linkedHashMap);
        return c1724620us5;
    }
}
