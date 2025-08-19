package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.1Coj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245981Coj {
    public static Map<String, Map<String, String>> LIZ(C2245991Cok c2245991Cok, boolean z) {
        boolean z2;
        BaseContent baseContent;
        boolean z3;
        int type;
        String shoutImPushType;
        Object obj;
        Object obj2;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map2.put("chat_type", c2245991Cok.LIZ);
        map2.put("push_type", c2245991Cok.LJIIIZ);
        map2.put("action_type", c2245991Cok.LIZIZ);
        map2.put("pitaya_trace_id", c2245991Cok.LJIILJJIL);
        map2.put("enter_from", c2245991Cok.LIZJ);
        map2.put("conversation_id", c2245991Cok.LJIILL);
        if (!c2245991Cok.LJIILLIIL.isEmpty()) {
            map2.put("group_type", c2245991Cok.LJIILLIIL);
        }
        Map<String, String> map5 = c2245991Cok.LJIIZILJ;
        if (map5 != null) {
            map2.putAll(map5);
        }
        String str = c2245991Cok.LJIIJ;
        if (str != null) {
            map2.put("user_type", str);
        }
        String str2 = c2245991Cok.LJ;
        if (str2 != null) {
            map2.put("group_id", str2);
        }
        C2246011Com c2246011Com = c2245991Cok.LJIJ;
        if (c2246011Com != null && c2246011Com.LIZ == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            map3.put("show_duration", String.valueOf(SystemClock.elapsedRealtime() - c2246011Com.LIZIZ));
            map3.put("msg_source", String.valueOf(c2246011Com.LIZ));
        }
        if (!TextUtils.isEmpty(c2245991Cok.LIZLLL)) {
            map2.put("enter_method", c2245991Cok.LIZLLL);
        }
        String str3 = "0";
        if (z) {
            if (c2245991Cok.LJII) {
                map2.put("is_emoji", ProfileManager.VERSION);
                map2.put("emoji_id", c2245991Cok.LJIIIIZZ);
            } else {
                map2.put("is_emoji", "0");
            }
        }
        if (c2245991Cok.LJIJI != null) {
            map2.put("friend_type", "close_friends");
        }
        Integer num = c2245991Cok.LJFF;
        if ((num != null && (num.intValue() == 111 || num.intValue() == 116 || num.intValue() == 108)) || ((baseContent = c2245991Cok.LJIIJJI) != null && baseContent.getType() == 8301)) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c2245991Cok.LJIILL);
            if (conversationLJII != null) {
                map2.put("to_user_id", ConversationExtKt.LJIL(conversationLJII));
            }
        }
        String strLIZ = "";
        if (!TextUtils.isEmpty(c2245991Cok.LJI)) {
            map2.put("im_push_type", c2245991Cok.LJI);
            String str4 = c2245991Cok.LJI;
            if (str4 != null && str4.equals("lite_interaction")) {
                Map<String, String> map6 = c2245991Cok.LJIIL;
                String str5 = c2245991Cok.LJIJJLI;
                LightInteractionService.LIZIZ.getClass();
                C1734980v8n c1734980v8nLJIILIIL = LightInteractionService.LJIILIIL(str5, map6);
                if (c1734980v8nLJIILIIL != null && c1734980v8nLJIILIIL.LIZ() != null) {
                    strLIZ = c1734980v8nLJIILIIL.LIZ();
                }
                map2.put("lite_interaction_name", strLIZ);
            }
        } else {
            Integer num2 = c2245991Cok.LJFF;
            if (num2 != null && num2.intValue() > 0 && c2245991Cok.LJIIJJI != null) {
                String strLJIILLIIL = C1754270vdu.LIZIZ().LJIILLIIL(c2245991Cok.LJFF.intValue(), c2245991Cok.LJIIJJI, c2245991Cok.LJIIL);
                BaseContent baseContent2 = c2245991Cok.LJIIJJI;
                if (baseContent2 != null && ((type = baseContent2.getType()) == 11408 || type == 11407)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    strLJIILLIIL = "moment_like";
                }
                String str6 = c2245991Cok.LJJ;
                if (str6 != null) {
                    map2.put("im_push_type", str6);
                    map2.put("emoji_replied_message_type", strLJIILLIIL);
                } else {
                    map2.put("im_push_type", strLJIILLIIL);
                }
                if (strLJIILLIIL != null && strLJIILLIIL.equals("lite_interaction")) {
                    Map<String, String> map7 = c2245991Cok.LJIIL;
                    String str7 = c2245991Cok.LJIJJLI;
                    LightInteractionService.LIZIZ.getClass();
                    C1734980v8n c1734980v8nLJIILIIL2 = LightInteractionService.LJIILIIL(str7, map7);
                    if (c1734980v8nLJIILIIL2 != null && c1734980v8nLJIILIIL2.LIZ() != null) {
                        strLIZ = c1734980v8nLJIILIIL2.LIZ();
                    }
                    map2.put("lite_interaction_name", strLIZ);
                }
            }
        }
        BaseContent baseContent3 = c2245991Cok.LJIIJJI;
        if (baseContent3 instanceof ImBulletViewContent) {
            ImBulletViewContent imBulletViewContent = (ImBulletViewContent) baseContent3;
            if (imBulletViewContent.getBulletLogParams() != null) {
                map3.putAll(imBulletViewContent.getBulletLogParams());
                map4.putAll(imBulletViewContent.getBulletLogParams());
            }
        } else if (baseContent3 instanceof ShareLiveContent) {
            if (baseContent3.getType() == 2105) {
                map3.put("ec_message", "live_beign_notice");
                map4.put("ec_message", "live_beign_notice");
                ShareLiveContent shareLiveContent = (ShareLiveContent) c2245991Cok.LJIIJJI;
                if (!TextUtils.isEmpty(shareLiveContent.getEcomShareTrackParams())) {
                    try {
                        JSONObject jSONObject = new JSONObject(shareLiveContent.getEcomShareTrackParams());
                        map3.put("ec_message_id", jSONObject.optString("ec_message_id"));
                        map4.put("ec_message_id", jSONObject.optString("ec_message_id"));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn25", "ass2innpusp", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the in LIVE_E_COMMERCE  exception is  ");
                        sb.append(e.toString());
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                    }
                }
            }
        } else if (baseContent3 != null && (baseContent3 instanceof ShareCloseFriendContent) && ((ShareCloseFriendContent) baseContent3).isMomentShout() && (shoutImPushType = ((ShareCloseFriendContent) c2245991Cok.LJIIJJI).getShoutImPushType()) != null) {
            map2.put("im_push_type", shoutImPushType);
        }
        Map<String, String> map8 = c2245991Cok.LJIIL;
        String str8 = c2245991Cok.LJI;
        if (map8 == null || map8.get("a:is_from_robot") == null || map8.get("a:aidouble_uid") == null || "aggregation".equals(str8)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map2.put("is_from_ai_avatar", obj);
        Map<String, String> map9 = c2245991Cok.LJIIL;
        String str9 = c2245991Cok.LJI;
        if (map9 == null || !ProfileManager.VERSION.equals(map9.get("a:ai_double_creator_auto_msg")) || "aggregation".equals(str9)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map2.put("is_ai_avatar_push", obj2);
        String str10 = c2245991Cok.LJIILL;
        if (ConversationExtKt.LLJILJIL(C1723450uqC.LIZ().LJII(str10), true)) {
            map2.put("is_format", ProfileManager.VERSION);
            map2.put("format_digital_human_id", String.valueOf(C1754620veT.LJ(str10)));
        }
        map2.put("message_fetch_type", c2245991Cok.LJIILIIL);
        map2.put("push_msg_type", c2245991Cok.LJJI);
        if (c2245991Cok.LJJIFFI) {
            str3 = ProfileManager.VERSION;
        }
        map2.put("receive_important_msg_only", str3);
        map2.put("group_create_type", c2245991Cok.LJJII);
        map2.put("group_type_new", c2245991Cok.LJJIII);
        map.put("log_general_extra", map2);
        if (!map3.isEmpty()) {
            map.put("log_show_extra", map3);
        }
        if (!map4.isEmpty()) {
            map.put("log_click_extra", map4);
        }
        return map;
    }

    public static void LIZIZ(String str, C2245991Cok c2245991Cok, boolean z) {
        String str2 = c2245991Cok.LIZIZ;
        Map<String, Map<String, String>> mapLIZ = LIZ(c2245991Cok, z);
        HashMap map = new HashMap();
        HashMap map2 = (HashMap) mapLIZ;
        map.putAll((Map) map2.get("log_general_extra"));
        if (str2 != null) {
            if (!str2.equals("show")) {
                if (str2.equals("click") && map2.get("log_click_extra") != null) {
                    map.putAll((Map) map2.get("log_click_extra"));
                }
            } else if (map2.get("log_show_extra") != null) {
                map.putAll((Map) map2.get("log_show_extra"));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.im.InnerPushLogger", "com.ss.android.ugc.aweme.im.InnerPushLogger", "logInnerPush", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/sdk/notification/legacy/InnerPushMobParams;Z)V", ProfileManager.VERSION);
    }
}
