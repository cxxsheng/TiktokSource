package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249361CuB {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJ(HashMap map, ShareLiveContent shareLiveContent) {
        String string;
        String roomOwnerId = null;
        if (map != null) {
            if (shareLiveContent != null) {
                roomOwnerId = shareLiveContent.getRoomOwnerId();
            }
            Room room = (Room) map.get(roomOwnerId);
            if (room != null) {
                Long lValueOf = Long.valueOf(room.getId());
                if (lValueOf.longValue() > 0 && (string = lValueOf.toString()) != null) {
                    return string;
                }
            }
        }
        return "";
    }

    public static String LIZIZ(HashMap map, HashMap map2, ShareLiveContent shareLiveContent) {
        C2249371CuC c2249371CuC;
        C0AZ4 c0az4LIZ;
        Integer numLIZ;
        String roomOwnerId = null;
        if (shareLiveContent != null) {
            roomOwnerId = shareLiveContent.getRoomOwnerId();
        }
        if (map != null && map.containsKey(roomOwnerId) && map2 != null && map2.containsKey(roomOwnerId) && (c2249371CuC = (C2249371CuC) map2.get(roomOwnerId)) != null && (c0az4LIZ = c2249371CuC.LIZ()) != null && (numLIZ = c0az4LIZ.LIZ()) != null) {
            return String.valueOf(numLIZ.intValue());
        }
        return "";
    }

    public static String LIZJ(String str, HashMap map, HashMap map2) {
        C2249371CuC c2249371CuC;
        if (map != null && map.containsKey(str) && map2 != null && map2.containsKey(str) && (c2249371CuC = (C2249371CuC) map2.get(str)) != null) {
            String strLIZLLL = c2249371CuC.LIZLLL();
            if (!TextUtils.isEmpty(strLIZLLL)) {
                return strLIZLLL;
            }
            return "other";
        }
        return "other";
    }

    public static String LIZLLL(HashMap map, HashMap map2, ShareLiveContent shareLiveContent) {
        C2249371CuC c2249371CuC;
        String roomOwnerId = null;
        if (shareLiveContent != null) {
            roomOwnerId = shareLiveContent.getRoomOwnerId();
        }
        if (map != null && map.containsKey(roomOwnerId) && map2 != null && map2.containsKey(roomOwnerId) && (c2249371CuC = (C2249371CuC) map2.get(roomOwnerId)) != null) {
            String strLJ = c2249371CuC.LJ();
            if (!TextUtils.isEmpty(strLJ)) {
                return strLJ;
            }
            return "introduce_info";
        }
        return "introduce_info";
    }

    public static void LJII(String eventName, SessionInfo sessionInfo, ShareLiveContent shareLiveContent, Message message, boolean z) {
        String singleChatFromUserId;
        String str;
        Long lValueOf;
        Long lValueOf2;
        String str2;
        String roomOwnerId;
        String str3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String roomId = null;
        if (sessionInfo != null) {
            singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
            if (singleChatFromUserId == null) {
                singleChatFromUserId = sessionInfo.getConversationId();
            }
        } else {
            singleChatFromUserId = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", singleChatFromUserId);
        if (sessionInfo != null && sessionInfo.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str);
        if (message != null) {
            lValueOf = Long.valueOf(message.getConversationShortId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("conversation_id", lValueOf);
        if (message != null) {
            lValueOf2 = Long.valueOf(message.getMsgId());
        } else {
            lValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("message_id", lValueOf2);
        eventMapBuilderNewBuilder.appendParam("scene_type", "live");
        eventMapBuilderNewBuilder.appendParam("card_key", "share_live");
        if (shareLiveContent != null && shareLiveContent.getType() == 2104) {
            str2 = "share_live_with_chat";
        } else {
            str2 = "share_live_normal";
        }
        eventMapBuilderNewBuilder.appendParam("card_type", str2);
        if (shareLiveContent != null) {
            roomOwnerId = shareLiveContent.getRoomOwnerId();
        } else {
            roomOwnerId = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", roomOwnerId);
        if (shareLiveContent != null) {
            roomId = shareLiveContent.getRoomId();
        }
        eventMapBuilderNewBuilder.appendParam("room_id", roomId);
        if (z) {
            str3 = "off";
        } else {
            str3 = "on";
        }
        eventMapBuilderNewBuilder.appendParam("live_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveCardLogger", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveCardLogger", "reportShareCard", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/sdk/chat/SessionInfo;Lcom/ss/android/ugc/aweme/im/sdk/chat/model/ShareLiveContent;Lcom/bytedance/im/core/model/Message;Z)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.util.HashMap r9, java.util.HashMap r10, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent r11, com.bytedance.im.core.model.Message r12, boolean r13, boolean r14) {
        /*
            java.lang.String r5 = "1"
            r6 = 0
            if (r11 != 0) goto L6
            return r6
        L6:
            r4 = 0
            java.lang.String r1 = r11.getEcomShareTrackParams()     // Catch: java.lang.Exception -> Lca
            if (r1 == 0) goto L1f
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> Lca
            if (r0 == 0) goto L19
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lca
            r2.<init>()     // Catch: java.lang.Exception -> Lca
            goto L24
        L19:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lca
            r2.<init>(r1)     // Catch: java.lang.Exception -> Lca
            goto L24
        L1f:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lca
            r2.<init>()     // Catch: java.lang.Exception -> Lca
        L24:
            if (r9 == 0) goto L27
            goto L29
        L27:
            r0 = r6
            goto L33
        L29:
            java.lang.String r0 = r11.getRoomOwnerId()     // Catch: java.lang.Exception -> Lca
            java.lang.Object r0 = r9.get(r0)     // Catch: java.lang.Exception -> Lca
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0     // Catch: java.lang.Exception -> Lca
        L33:
            java.lang.String r8 = "is_video_end"
            r7 = 1
            r3 = 2
            if (r0 == 0) goto L41
            int r0 = r0.getStatus()     // Catch: java.lang.Exception -> Lca
            if (r0 != r3) goto L41
            r0 = 1
            goto L42
        L41:
            r0 = 0
        L42:
            java.lang.String r1 = "0"
            if (r0 == 0) goto L48
            r0 = r5
            goto L49
        L48:
            r0 = r1
        L49:
            r2.put(r8, r0)     // Catch: java.lang.Exception -> Lca
            java.lang.String r0 = "with_like_effect"
            r2.put(r0, r1)     // Catch: java.lang.Exception -> Lca
            java.lang.String r1 = r11.getRoomOwnerId()     // Catch: java.lang.Exception -> Lca
            if (r9 == 0) goto L5f
            boolean r0 = r9.containsKey(r1)     // Catch: java.lang.Exception -> Lca
            if (r0 != r7) goto L5f
            r0 = 1
            goto L60
        L5f:
            r0 = 0
        L60:
            if (r0 == 0) goto L7b
            if (r10 == 0) goto L6b
            boolean r0 = r10.containsKey(r1)     // Catch: java.lang.Exception -> Lca
            if (r0 != r7) goto L6b
            goto L6c
        L6b:
            r7 = 0
        L6c:
            if (r7 == 0) goto L7b
            if (r10 == 0) goto L77
            java.lang.Object r1 = r10.get(r1)     // Catch: java.lang.Exception -> Lca
            X.1CuC r1 = (X.C2249371CuC) r1     // Catch: java.lang.Exception -> Lca
            goto L78
        L77:
            r1 = r6
        L78:
            if (r1 == 0) goto L7b
            goto L7d
        L7b:
            r1 = r6
            goto L8d
        L7d:
            int r0 = r1.LIZJ()     // Catch: java.lang.Exception -> Lca
            if (r0 != r3) goto L7b
            X.08mv r0 = r1.LJFF()     // Catch: java.lang.Exception -> Lca
            if (r0 == 0) goto L7b
            java.lang.String r1 = r0.LIZ()     // Catch: java.lang.Exception -> Lca
        L8d:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> Lca
            if (r0 != 0) goto L98
            java.lang.String r0 = "product_id"
            r2.put(r0, r1)     // Catch: java.lang.Exception -> Lca
        L98:
            java.lang.String r3 = "from_user_id"
            if (r12 == 0) goto La4
            long r0 = r12.getSender()     // Catch: java.lang.Exception -> Lca
            java.lang.Long r6 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> Lca
        La4:
            r2.put(r3, r6)     // Catch: java.lang.Exception -> Lca
            if (r14 == 0) goto Lc5
            java.lang.String r1 = "ecom_chat_live_show_area"
            java.lang.String r0 = r11.getRoomOwnerId()     // Catch: java.lang.Exception -> Lca
            java.lang.String r0 = LIZJ(r0, r9, r10)     // Catch: java.lang.Exception -> Lca
            r2.put(r1, r0)     // Catch: java.lang.Exception -> Lca
            if (r13 == 0) goto Lc5
            java.lang.String r1 = "ecom_chat_live_click_area"
            java.lang.String r0 = r11.getRoomOwnerId()     // Catch: java.lang.Exception -> Lca
            java.lang.String r0 = LIZJ(r0, r9, r10)     // Catch: java.lang.Exception -> Lca
            r2.put(r1, r0)     // Catch: java.lang.Exception -> Lca
        Lc5:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Exception -> Lca
            return r0
        Lca:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.cha.ce.con4.sha20.liv159"
            java.lang.String r0 = "gecshtrap"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            r0 = 12
            X.C559630LqQ.LJI(r3, r4, r4, r0)
            java.lang.String r0 = r11.getEcomShareTrackParams()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249361CuB.LIZ(java.util.HashMap, java.util.HashMap, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent, com.bytedance.im.core.model.Message, boolean, boolean):java.lang.String");
    }

    public static void LJFF(String logText, HashMap map, HashMap map2, ShareLiveContent shareLiveContent, Message message, SessionInfo sessionInfo, String enterMethod, long j, String clickArea) {
        String str;
        String shopGuideId;
        String conversationId;
        String roomId;
        String roomOwnerId;
        String str2;
        HashMap<? extends String, ? extends String> map3;
        String conversationId2;
        Long lValueOf;
        String ecomShareTrackParams;
        Boolean boolValueOf;
        String roomOwnerId2;
        Room room;
        Object obj;
        char c;
        String str3;
        String subscribeRoomWatchStatus;
        PaidLiveData paidLiveData;
        PaidLiveData paidLiveData2;
        PaidLiveData paidLiveData3;
        String roomOwnerId3;
        String str4;
        String conversationId3;
        String shopGuideId2;
        Intrinsics.checkNotNullParameter(logText, "logText");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty(LJ(map, shareLiveContent))) {
            str = "live";
        } else {
            str = "end";
        }
        if (shareLiveContent != null) {
            shopGuideId = shareLiveContent.getShopGuideId();
        } else {
            shopGuideId = null;
        }
        String str5 = "0";
        if (C1748690vUu.LIZ(shopGuideId)) {
            eventMapBuilderNewBuilder.appendParam("is_from_shopping_guide", ProfileManager.VERSION);
            if (shareLiveContent == null || (shopGuideId2 = shareLiveContent.getShopGuideId()) == null) {
                shopGuideId2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("shopping_guide_id", shopGuideId2);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_from_shopping_guide", "0");
        }
        eventMapBuilderNewBuilder.appendParam("sharecard_status", str);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null) {
            if (ConversationExtKt.LLD(conversationLJII)) {
                conversationId3 = conversationLJII.getConversationId();
                str4 = "fansgroup";
            } else {
                str4 = "other";
                conversationId3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("event_page", str4);
            if (conversationId3 != null) {
                eventMapBuilderNewBuilder.appendParam("group_id", conversationId3);
            }
        }
        if (shareLiveContent == null || (roomId = shareLiveContent.getRoomId()) == null) {
            roomId = "";
        }
        eventMapBuilderNewBuilder.appendParam("room_id", roomId);
        if (shareLiveContent == null || (roomOwnerId = shareLiveContent.getRoomOwnerId()) == null) {
            roomOwnerId = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", roomOwnerId);
        if (message != null && message.isSelf()) {
            str2 = "sender";
        } else {
            str2 = "receiver";
        }
        eventMapBuilderNewBuilder.appendParam("user_role", str2);
        if (shareLiveContent != null && shareLiveContent.getRoomOwnerId() != null) {
            if (map != null) {
                if (shareLiveContent != null) {
                    roomOwnerId3 = shareLiveContent.getRoomOwnerId();
                } else {
                    roomOwnerId3 = null;
                }
                room = (Room) map.get(roomOwnerId3);
            } else {
                room = null;
            }
            Pair[] pairArr = new Pair[4];
            if (room == null || (paidLiveData3 = room.paidLiveData) == null || paidLiveData3.paidType != 1) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[0] = TuplesKt.to("is_paidlive", obj);
            if (room != null) {
                c = 1;
                if (room.isPaidSubscribeRoom()) {
                    str5 = ProfileManager.VERSION;
                }
            } else {
                c = 1;
            }
            pairArr[c] = TuplesKt.to("is_member_live", str5);
            if (room != null && (paidLiveData2 = room.paidLiveData) != null && paidLiveData2.viewRight == 0) {
                str3 = "try";
            } else {
                str3 = "regular";
            }
            pairArr[2] = TuplesKt.to("watch_paidlive_status", str3);
            if (room == null || (paidLiveData = room.paidLiveData) == null || (subscribeRoomWatchStatus = paidLiveData.getSubscribeRoomWatchStatus()) == null) {
                subscribeRoomWatchStatus = "";
            }
            pairArr[3] = TuplesKt.to("watch_member_live_status", subscribeRoomWatchStatus);
            map3 = MapsKt__MapsKt.hashMapOf(pairArr);
        } else {
            map3 = new HashMap<>();
        }
        eventMapBuilderNewBuilder.appendParam(map3);
        if (message != null) {
            conversationId2 = message.getConversationId();
        } else {
            conversationId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("conversation_id", conversationId2);
        if (message != null) {
            lValueOf = Long.valueOf(message.getSender());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_user_id", String.valueOf(lValueOf));
        eventMapBuilderNewBuilder.appendParam("chat_type", C1854550yFe.LJJ(sessionInfo));
        eventMapBuilderNewBuilder.appendParam("group_type", C1854550yFe.LJJIII(sessionInfo));
        eventMapBuilderNewBuilder.appendParam("private_type", C1854550yFe.LJJIIJZLJL(sessionInfo));
        eventMapBuilderNewBuilder.appendParam("group_owner_type", C1854550yFe.LJJII(sessionInfo));
        if (conversationLJII != null) {
            eventMapBuilderNewBuilder.appendParam("owner_id", ConversationExtKt.LJJJJZ(conversationLJII));
        }
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        if (map != null) {
            if (shareLiveContent != null) {
                roomOwnerId2 = shareLiveContent.getRoomOwnerId();
            } else {
                roomOwnerId2 = null;
            }
            Room room2 = (Room) map.get(roomOwnerId2);
            if (room2 != null && room2.isMergeVSRoom()) {
                HashMap<? extends String, ? extends String> map4 = new HashMap<>();
                LiveVSLog.p.getClass();
                map4.putAll(C930870aDq.LIZIZ(room2).LIZ());
                eventMapBuilderNewBuilder.appendParam(map4);
            }
        }
        if (TextUtils.equals(logText, "livesdk_live_sharecard_click")) {
            eventMapBuilderNewBuilder.appendParam("ecom_info", LIZLLL(map, map2, shareLiveContent));
            eventMapBuilderNewBuilder.appendParam("coupon_type", LIZIZ(map, map2, shareLiveContent));
            eventMapBuilderNewBuilder.appendParam("click_area", clickArea);
            eventMapBuilderNewBuilder.appendParam("live_banner_type", "");
        }
        if (TextUtils.equals(logText, "livesdk_live_sharecard_show")) {
            eventMapBuilderNewBuilder.appendParam("is_co_play", 0);
        }
        if (TextUtils.equals(logText, "livesdk_live_sharecard_show") || TextUtils.equals(logText, "livesdk_live_sharecard_click")) {
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", "chat");
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
            eventMapBuilderNewBuilder.appendParam("group_category", ConversationExtKt.LJJJI(conversationLJII));
            eventMapBuilderNewBuilder.appendParam("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            eventMapBuilderNewBuilder.appendParam("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
        }
        if (TextUtils.equals(logText, "livesdk_live_window_duration")) {
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", "chat");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
            if (conversationLJII != null) {
                boolValueOf = Boolean.valueOf(conversationLJII.isSingleChat());
            } else {
                boolValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("chat_type", (String) new C409430Fuk(boolValueOf, "private").LIZ("group"));
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
        }
        if (shareLiveContent != null && shareLiveContent.getType() == 2105) {
            eventMapBuilderNewBuilder.appendParam("ec_message", "live_beign_notice");
            if (shareLiveContent != null && (ecomShareTrackParams = shareLiveContent.getEcomShareTrackParams()) != null) {
                try {
                    if (!TextUtils.isEmpty(ecomShareTrackParams)) {
                        JSONObject jSONObject = new JSONObject(ecomShareTrackParams);
                        if (!TextUtils.isEmpty(jSONObject.optString("ec_message_id"))) {
                            eventMapBuilderNewBuilder.appendParam("ec_message_id", jSONObject.optString("ec_message_id"));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.sha20.liv159", "lshcar", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJFF("the in LIVE_E_COMMERCE  exception is  " + e, false, false, false, 12);
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(logText, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveCardLogger", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveCardLogger", "logShareCard", "(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;Lcom/ss/android/ugc/aweme/im/sdk/chat/model/ShareLiveContent;Lcom/bytedance/im/core/model/Message;Lcom/ss/android/ugc/aweme/im/sdk/chat/SessionInfo;Ljava/lang/String;JLjava/lang/String;)V", "0");
    }
}
