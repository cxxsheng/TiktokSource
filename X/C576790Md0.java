package X;

import Y.ACallableS25S0110000_13;
import Y.ACallableS400S0100000_13;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Md0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576790Md0 {
    public static final WeakHashMap<Context, Map<String, Set<String>>> LIZ = new WeakHashMap<>();
    public static final WeakHashMap<Context, Map<String, Set<String>>> LIZIZ = new WeakHashMap<>();

    public static String LJ(IMUser iMUser) {
        List<Long> roleIds;
        if (iMUser != null && (roleIds = iMUser.getRoleIds()) != null && !roleIds.isEmpty()) {
            return roleIds.toString();
        }
        return "";
    }

    public static Map LIZJ(Message message) {
        if (message == null || !C1729600v07.LJJIJIIJIL(message)) {
            return null;
        }
        Pair[] pairArr = new Pair[2];
        String str = ProfileManager.VERSION;
        pairArr[0] = TuplesKt.to("is_risk_message", ProfileManager.VERSION);
        if (!C577270Mdm.LJ(message)) {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("is_fold", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static IMUser LIZLLL(Message message) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(message.getSender());
        c0ff8.LIZ.LIZIZ = message.getSecSender();
        c0ff8.LIZ.LJ = "IMPunishFoldMob";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        return IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
    }

    public static Map LJFF(Message message) {
        TextContent textContent;
        List<String> listLJIIIIZZ;
        if (message == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object contentObj = message.getContentObj();
        if ((contentObj instanceof TextContent) && (textContent = (TextContent) contentObj) != null && (listLJIIIIZZ = C20848916bU.LJIIIIZZ(textContent.getText())) != null && (!listLJIIIIZZ.isEmpty())) {
            linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, "link");
            linkedHashMap.put("link_msg_type", listLJIIIIZZ.toString());
        }
        if (C1729600v07.LJJIJIIJIL(message)) {
            String str = ProfileManager.VERSION;
            linkedHashMap.put("is_risk_message", ProfileManager.VERSION);
            if (!C577270Mdm.LJ(message)) {
                str = "0";
            }
            linkedHashMap.put("is_fold", str);
        }
        LJIIIIZZ(message, linkedHashMap);
        return linkedHashMap;
    }

    public static void LJI(Message message, String position) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(position, "position");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, C1736770vBg.LJI(message, C576640Mcl.LIZ(message)));
        String strLJIIL = C1729600v07.LJIIL(message);
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        pairArr[1] = TuplesKt.to("message_risk_type", strLJIIL);
        pairArr[2] = TuplesKt.to("position", position);
        C1866710yZG.LJFF("risk_message_pop_click", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public static void LJII(Message message, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        String conversationId = message.getConversationId();
        String uuid = message.getUuid();
        WeakHashMap<Context, Map<String, Set<String>>> weakHashMap = LIZIZ;
        Intrinsics.checkNotNull(conversationId);
        Intrinsics.checkNotNull(uuid);
        if (C576310McE.LIZIZ(weakHashMap, context, conversationId, uuid)) {
            return;
        }
        C576310McE.LIZ(weakHashMap, context, conversationId, uuid);
        ImTask.callInBackground("IMPunishFoldMob_mobRiskMessageWarningShow", new ACallableS400S0100000_13(message, 5));
    }

    public static void LJIIJ(Context context, final RefMsgHint refMsgHint) {
        Message currentMsg;
        Intrinsics.checkNotNullParameter(context, "context");
        if (refMsgHint == null || (currentMsg = refMsgHint.getCurrentMsg()) == null || !C576650Mcm.LIZ(refMsgHint)) {
            return;
        }
        C1745320vPT.LIZ().LJFF(refMsgHint.getRefMsgId(), C1723450uqC.LIZ().LJII(currentMsg.getConversationId()), new IRequestListener<Message>() { // from class: X.0Mcz
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RefMsg Detail Error ");
                sb.append(iMError);
                IMLog.e("IMPunishFoldMob", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message) {
                Message message2 = message;
                if (message2 != null) {
                    ImTask.callInBackground("IMPunishFoldMob_tryMobRiskRefMessageClick", new ACallableS25S0110000_13(message2, C577270Mdm.LJFF(refMsgHint), 2));
                }
            }
        });
    }

    public static void LJIIIZ(Message message, Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryMobPunishFoldMsgClick, message:");
        sb.append(message.getMsgId());
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (!C1729600v07.LJJIJIIJIL(message)) {
            return;
        }
        if (C577270Mdm.LJ(message) && (message.getMsgType() != 7 || C577270Mdm.LIZ(message, context))) {
            z = true;
        } else {
            z = false;
        }
        ImTask.callInBackground("IMPunishFoldMob_tryMobPunishFoldMsgClick", new ACallableS25S0110000_13(message, z, 0));
    }

    public static void LJIIIIZZ(Message message, Map params) {
        StreakState streakStateLJ;
        String conversationId;
        String conversationId2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1709040uSx.LJIILL(message) || C1709040uSx.LJIIIZ(message)) {
            if (message == null || (conversationId = message.getConversationId()) == null || !C1755000vf5.LIZIZ(conversationId) || (conversationId2 = message.getConversationId()) == null || (streakStateLJ = C20553215Nv.LIZIZ.LJIILIIL().LJ(conversationId2)) == null) {
                streakStateLJ = StreakState.LIGHT_DOWN;
            }
            params.put("streak_status", String.valueOf(C1750640vY3.LIZJ(streakStateLJ)));
            params.put("params_for_special", "hamlet");
            if (C1709040uSx.LJIILL(message)) {
                params.put("is_ai_pet_msg", ProfileManager.VERSION);
            } else {
                params.put("is_ai_pet_msg", "0");
            }
            if (message != null) {
                String string = Long.valueOf(message.getConversationShortId()).toString();
                if (string != null) {
                    params.put("conversation_short_id", string);
                }
                String string2 = Long.valueOf(message.getMsgId()).toString();
                if (string2 != null) {
                    params.put("message_id", string2);
                }
            }
        }
    }

    public static void LIZ(Message message, BaseContent baseContent, boolean z) {
        String str;
        String str2;
        String strLJI = C1736770vBg.LJI(message, baseContent);
        List<String> listLJIIIIZZ = null;
        if ((baseContent instanceof TextContent) && baseContent != null) {
            listLJIIIIZZ = C20848916bU.LJIIIIZZ(((TextContent) baseContent).getText());
        }
        if (listLJIIIIZZ != null && (!listLJIIIIZZ.isEmpty()) && Intrinsics.areEqual(strLJI, "text")) {
            strLJI = "link";
        }
        IMUser iMUserLIZLLL = LIZLLL(message);
        Pair[] pairArr = new Pair[6];
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        pairArr[0] = TuplesKt.to("chat_type", str);
        pairArr[1] = TuplesKt.to("from_user_id", String.valueOf(message.getSender()));
        pairArr[2] = TuplesKt.to("from_user_type", LJ(iMUserLIZLLL));
        pairArr[3] = TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, strLJI);
        String strLJIIL = C1729600v07.LJIIL(message);
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        pairArr[4] = TuplesKt.to("message_risk_type", strLJIIL);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[5] = TuplesKt.to("fold_status", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (listLJIIIIZZ != null && (!listLJIIIIZZ.isEmpty())) {
            mapMutableMapOf.put("link_msg_type", listLJIIIIZZ.toString());
        }
        C1866710yZG.LJFF("risk_message_show", mapMutableMapOf);
    }

    public static void LIZIZ(Message message, BaseContent baseContent, boolean z) {
        String str;
        String str2;
        String strLJI = C1736770vBg.LJI(message, baseContent);
        List<String> listLJIIIIZZ = null;
        if ((baseContent instanceof TextContent) && baseContent != null) {
            listLJIIIIZZ = C20848916bU.LJIIIIZZ(((TextContent) baseContent).getText());
        }
        if (listLJIIIIZZ != null && (!listLJIIIIZZ.isEmpty()) && Intrinsics.areEqual(strLJI, "text")) {
            strLJI = "link";
        }
        IMUser iMUserLIZLLL = LIZLLL(message);
        Pair[] pairArr = new Pair[6];
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        pairArr[0] = TuplesKt.to("chat_type", str);
        pairArr[1] = TuplesKt.to("from_user_id", String.valueOf(message.getSender()));
        pairArr[2] = TuplesKt.to("from_user_type", LJ(iMUserLIZLLL));
        pairArr[3] = TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, strLJI);
        String strLJIIL = C1729600v07.LJIIL(message);
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        pairArr[4] = TuplesKt.to("message_risk_type", strLJIIL);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[5] = TuplesKt.to("fold_status", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (listLJIIIIZZ != null && (!listLJIIIIZZ.isEmpty())) {
            mapMutableMapOf.put("link_msg_type", listLJIIIIZZ.toString());
        }
        C1866710yZG.LJFF("risk_message_click", mapMutableMapOf);
    }
}
