package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.AIRobotReplyScene;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706630uP4 {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static boolean LIZIZ(Message message) {
        AIRobotReplyScene aIRobotReplySceneLIZIZ;
        if (message != null) {
            aIRobotReplySceneLIZIZ = C1709040uSx.LIZIZ(message);
        } else {
            aIRobotReplySceneLIZIZ = null;
        }
        if (aIRobotReplySceneLIZIZ == AIRobotReplyScene.AI_ROLE_XIAOHE) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Context context, String cid) {
        ListLogicApi listLogicApi;
        IMUser iMUserLJIJJ;
        List<Message> adapterList;
        Message message;
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (context != null) {
            listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, RipsScene.ChatRoom);
        } else {
            listLogicApi = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        if (conversationLJII != null && (iMUserLJIJJ = ConversationExtKt.LJIJJ(conversationLJII, "XHDoctorAIChatHelper_isInXHAIDoctorChat")) != null && IMUserExtKt.LJII(iMUserLJIJJ)) {
            List<String> list = StreamRepository.LIZLLL;
            Object obj = ((LinkedHashMap) StreamRepository.LJFF).get(cid);
            if ((obj != null && ((LinkedHashMap) StreamRepository.LJ).get(obj) != null) || (listLogicApi != null && (adapterList = listLogicApi.getAdapterList()) != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) adapterList)) != null && C1709040uSx.LIZJ(message))) {
                if (context == null) {
                    context = C1740710vI2.LIZJ();
                }
                C1745020vOz.LIZIZ(context, R.string.__res_0x7f114d43, 0, 12);
                return true;
            }
        }
        return false;
    }

    public static void LIZ(String cid, Map mobParams, boolean z, String str, IMUser iMUser) {
        String enterFromForMob;
        Conversation conversationLJII;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if ((iMUser != null || ((conversationLJII = C1723450uqC.LIZ().LJII(cid)) != null && (iMUser = ConversationExtKt.LJIJJ(conversationLJII, "fillXHDoctorCommonParams")) != null)) && IMUserExtKt.LJII(iMUser)) {
            String str2 = "";
            if (z) {
                String uid = iMUser.getUid();
                if (uid == null) {
                    uid = "";
                }
                mobParams.put("to_user_id", uid);
                mobParams.put("from_user_id", C0FQE.LIZ());
            } else {
                mobParams.put("to_user_id", C0FQE.LIZ());
                String uid2 = iMUser.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                mobParams.put("from_user_id", uid2);
            }
            mobParams.put("_param_for_special", "micro_app");
            mobParams.put("conversation_id", cid);
            mobParams.put("chat_type", "private");
            if (str == null) {
                str = "";
            }
            mobParams.put("message_id", str);
            mobParams.put("roleid", "43");
            SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(cid);
            if (sessionInfoLJJIJ != null && (enterFromForMob = sessionInfoLJJIJ.getEnterFromForMob()) != null) {
                str2 = enterFromForMob;
            }
            mobParams.put("source_from", str2);
        }
    }
}
