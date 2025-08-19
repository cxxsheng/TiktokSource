package X;

import Y.ACallableS30S1200000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImGroupActivityDelaySetting;
import com.ss.android.ugc.aweme.im.abtest.ImGroupActivitySetting;
import com.ss.android.ugc.aweme.im.abtest.ImGroupActivitySwitchSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlatformPlusPanelChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0uvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726890uvk {
    public static boolean LIZIZ;
    public static long LIZJ;
    public static final C1726890uvk LIZ = new C1726890uvk();
    public static final Map<String, Boolean> LIZLLL = new LinkedHashMap();

    public static boolean LIZIZ() {
        return ((Boolean) ImGroupActivitySwitchSetting.LIZ.getValue()).booleanValue();
    }

    public static void LIZ(SessionInfo sessionInfo) {
        if (sessionInfo == null || !sessionInfo.isGroupChat()) {
            return;
        }
        C470940ISb.LIZIZ(new RunnableC1726900uvl(sessionInfo.getConversationId()));
    }

    public static void LJI(String str) {
        IMLog.i("trySendFinishNotice start");
        if (!LIZIZ()) {
            IMLog.i("!isActivityOpen");
            return;
        }
        C1726920uvn c1726920uvnLIZ = C1726940uvp.LIZ(str);
        if (c1726920uvnLIZ != null && c1726920uvnLIZ.LJI()) {
            return;
        }
        IMLog.i("trySendFinishNotice !isSendFinishActivityNotice");
        LJFF(str, ImGroupActivitySetting.LIZ().LIZLLL(), false);
    }

    @JvmStatic
    public static final void LJ(Message message) {
        if (message != null && message.isSelf() && C20456814uR.LIZIZ(message)) {
            IMLog.i("onSendMessage");
            if (!LIZIZ()) {
                IMLog.i("onSendMessage !isActivityOpen()");
                return;
            }
            String conversationId = message.getConversationId();
            if (!C1726940uvp.LIZLLL(conversationId)) {
                IMLog.i("onSendMessage !isActivityGroup");
            } else if (ImGroupActivitySetting.LIZ().LJFF(message.getMsgType())) {
                C1726940uvp.LJFF(conversationId);
                C470940ISb.LIZIZ(new RunnableC1726900uvl(conversationId));
            } else {
                IMLog.i("onSendMessage,not support msg type");
            }
        }
    }

    public static void LIZJ(String str, String str2) {
        String strLIZJ;
        String strLIZ;
        if (!LIZIZ()) {
            IMLog.i("!isActivityOpen");
        } else {
            C1726920uvn c1726920uvnLIZ = C1726940uvp.LIZ(str2);
            if (c1726920uvnLIZ == null || !c1726920uvnLIZ.LJI()) {
                return;
            }
        }
        C1726920uvn c1726920uvnLIZ2 = C1726940uvp.LIZ(str2);
        if (c1726920uvnLIZ2 != null) {
            strLIZJ = c1726920uvnLIZ2.LIZJ();
        } else {
            strLIZJ = null;
        }
        C1726920uvn c1726920uvnLIZ3 = C1726940uvp.LIZ(str2);
        if (c1726920uvnLIZ3 == null || (strLIZ = c1726920uvnLIZ3.LIZ()) == null) {
            strLIZ = "";
        }
        HashMap map = new HashMap();
        map.put("conversation_id", str2);
        map.put("params_for_activity", "ug_activity");
        map.put("activity_id", strLIZJ);
        map.put("enter_from", strLIZ);
        C1866710yZG.LJFF(str, map);
    }

    public static void LIZLLL(AbstractC1722200uoB abstractC1722200uoB, SessionInfo sessionInfo) {
        if (abstractC1722200uoB == null || sessionInfo == null) {
            return;
        }
        if (!LIZIZ()) {
            IMLog.i("onActionBarClick !isActivityOpen()");
            return;
        }
        if (!C1726940uvp.LIZLLL(sessionInfo.getConversationId())) {
            IMLog.i("onChannelClick !isActivityGroup");
            return;
        }
        if (abstractC1722200uoB instanceof PlatformPlusPanelChannel) {
            abstractC1722200uoB = ((PlatformPlusPanelChannel) abstractC1722200uoB).LIZLLL;
        }
        if (ImGroupActivitySetting.LIZ().LIZ()) {
            if ((abstractC1722200uoB instanceof ChatCallSelectBottomChannel) || (abstractC1722200uoB instanceof C1719250ujQ) || (abstractC1722200uoB instanceof C1722520uoh) || (abstractC1722200uoB instanceof C1722470uoc) || PlatformAbility.LIZIZ.getFeedLiveShare().LJIIIIZZ(abstractC1722200uoB) || (abstractC1722200uoB instanceof C1722560uol)) {
                IMLog.i("onChannelClick");
                C1726940uvp.LJFF(sessionInfo.getConversationId());
                LIZ(sessionInfo);
            }
        }
    }

    public final void onFollowEvent(SessionInfo sessionInfo, FollowStatus followStatus) {
        if (followStatus == null) {
            return;
        }
        if (!followStatus.isFollowSuccess()) {
            IMLog.i("onFollowEvent !isFollowSuccess");
        } else if (followStatus.getFollowStatus() <= 0) {
            IMLog.i("onFollowEvent FOLLOW_NO");
        } else {
            onFollowEvent(sessionInfo, followStatus.getUserId(), Integer.valueOf(followStatus.getFollowStatus()));
        }
    }

    public final void onFollowEvent(SessionInfo sessionInfo, String str, Integer num) {
        if (sessionInfo == null || str == null) {
            return;
        }
        if (!sessionInfo.isGroupChat()) {
            IMLog.i("onFollowEvent !isGroupChat()");
            return;
        }
        if (!LIZIZ()) {
            IMLog.i("onFollowEvent !isActivityOpen()");
        } else if (!C1726940uvp.LIZLLL(sessionInfo.getConversationId())) {
            IMLog.i("onFollowEvent !isActivityGroup");
        } else {
            ImTask.callInBackground("GroupActivityManager_onFollowEvent", new ACallableS30S1200000_34(sessionInfo, num, str, 11));
        }
    }

    public static void LJFF(String str, final String str2, final boolean z) {
        if (!LIZIZ()) {
            IMLog.i("!isActivityOpen");
            return;
        }
        if (!C1726940uvp.LIZLLL(str)) {
            IMLog.i("sendNoticeMessage !isActivityGroup");
            return;
        }
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            if (z) {
                C1726920uvn c1726920uvnLIZ = C1726940uvp.LIZ(str);
                if (c1726920uvnLIZ != null && !c1726920uvnLIZ.LJII()) {
                    C1726920uvn c1726920uvnLIZ2 = C1726940uvp.LIZ(str);
                    if (c1726920uvnLIZ2 != null) {
                        c1726920uvnLIZ2.LJIILIIL();
                    }
                    C1726940uvp.LJ(str);
                }
            } else {
                C1726920uvn c1726920uvnLIZ3 = C1726940uvp.LIZ(str);
                if (c1726920uvnLIZ3 != null && !c1726920uvnLIZ3.LJI()) {
                    c1726920uvnLIZ3.LJIIL();
                    C1726940uvp.LJ(str);
                }
            }
            C580930Mjg.LIZJ(new Runnable() { // from class: X.0MPv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long msgId;
                    String str3 = str2;
                    Conversation conversation = conversationLJII;
                    boolean z2 = z;
                    SystemContent systemContent = new SystemContent();
                    systemContent.setType(120);
                    systemContent.setTips(str3);
                    SystemContent.Key key = new SystemContent.Key();
                    key.setAction(14);
                    key.setName(ImGroupActivitySetting.LIZ().LIZJ());
                    String str4 = ProfileManager.VERSION;
                    key.setKey(ProfileManager.VERSION);
                    systemContent.setTemplate(new SystemContent.Key[]{key});
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (!z2) {
                        str4 = "0";
                    }
                    linkedHashMap.put("is_role_msg", str4);
                    InterfaceC557060LmH.LIZ.getClass();
                    C0MPA.LIZ();
                    Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                    builderLIZ.conversation(conversation);
                    builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                    builderLIZ.msgType(1);
                    builderLIZ.LIZ.localExt = linkedHashMap;
                    Message messageBuild = builderLIZ.build();
                    messageBuild.setMsgStatus(5);
                    messageBuild.putLocalCache(-1, Boolean.TRUE);
                    Message lastMessage = conversation.getLastMessage();
                    if (lastMessage != null) {
                        msgId = lastMessage.getMsgId();
                    } else {
                        msgId = 1001;
                    }
                    messageBuild.setMsgId(msgId + 1001);
                    C1736770vBg.LIZ(messageBuild, null, null, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendNoticeMessage ");
                    sb.append(str2);
                    sb.append(" suc");
                    IMLog.i(StringBuilderCache.release(sb));
                }
            }, ((Number) ImGroupActivityDelaySetting.LIZ.getValue()).longValue());
        }
    }
}
