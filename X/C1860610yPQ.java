package X;

import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMBizAccountOtherFilterLight;
import com.ss.android.ugc.aweme.im.abtest.ImChatTabGreetPriorityExp;
import com.ss.android.ugc.aweme.im.abtest.ImGroupOnlineGreetExp;
import com.ss.android.ugc.aweme.im.abtest.ImSessionGreetConfigSettings;
import com.ss.android.ugc.aweme.im.abtest.MessageCellInteractionTrack;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMRelationFilterLight;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0yPQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860610yPQ {
    public static final C1860610yPQ LIZ = new C1860610yPQ();
    public static final long LIZIZ = (((C960110az0) ImSessionGreetConfigSettings.LIZIZ.getValue()).LIZ() * 60) * 1000;
    public static final Map<String, Boolean> LIZJ = new ConcurrentHashMap();
    public static final Map<String, Pair<Boolean, Long>> LIZLLL = new ConcurrentHashMap();
    public static final C1860910yPu LJ;

    static {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1860910yPu c1860910yPu = C1861010yQ4.LIZ;
        C1860910yPu c1860910yPu2 = (C1860910yPu) settingsManager.getValueSafely("im_online_say_hello_ui_jump_settings", C1860910yPu.class, c1860910yPu);
        if (c1860910yPu2 != null) {
            c1860910yPu = c1860910yPu2;
        }
        LJ = c1860910yPu;
    }

    @JvmStatic
    public static final String LIZJ() {
        if (ImChatTabGreetPriorityExp.LIZIZ()) {
            EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = LightInteractionService.LIZIZ.LJIIIIZZ("online_hello", null);
            if (entryLightInteractionConfLJIIIIZZ == null) {
                return null;
            }
            return entryLightInteractionConfLJIIIIZZ.getName();
        }
        if (MessageCellInteractionTrack.LIZ()) {
            EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ2 = LightInteractionService.LIZIZ.LJIIIIZZ("im_recommend_chat", null);
            if (entryLightInteractionConfLJIIIIZZ2 == null) {
                return null;
            }
            return entryLightInteractionConfLJIIIIZZ2.getName();
        }
        return C817760Vvn.LJFF(R.string.__res_0x7f1145cf);
    }

    @JvmStatic
    public static final boolean LJ(String str) {
        Boolean bool;
        if (str == null || (bool = (Boolean) ((ConcurrentHashMap) LIZJ).get(str)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static void LIZIZ(IMSessionInteract sessionInteract) {
        boolean z;
        Intrinsics.checkNotNullParameter(sessionInteract, "sessionInteract");
        FastMediaState.Type typeLIZ = null;
        if (sessionInteract instanceof SingleSessionInteract) {
            FastMediaState fastMediaStateLJII = sessionInteract.LJIIJ().LJII();
            if (fastMediaStateLJII != null) {
                typeLIZ = fastMediaStateLJII.LIZ();
            }
            Random.Default r4 = Random.Default;
            C1860910yPu c1860910yPu = LJ;
            long jNextLong = r4.nextLong(c1860910yPu.LIZIZ(), c1860910yPu.LIZ());
            if (typeLIZ == FastMediaState.Type.OnlineSayHelloLight) {
                z = true;
            } else {
                z = false;
            }
            String conversationId = sessionInteract.LJIJI().getConversationId();
            ((ConcurrentHashMap) LIZLLL).put(conversationId, new Pair(Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis() + jNextLong)));
        }
    }

    public static void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        if (LJ(str)) {
            ((ConcurrentHashMap) LIZJ).put(str, Boolean.FALSE);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1754050vdYLJ.getClass();
            if (!TextUtils.isEmpty(str)) {
                Keva keva = c1754050vdYLJ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_online_say_hello_light_exit_time");
                sb.append(str);
                keva.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleExit: ");
            sb2.append(str);
            IMLog.i(StringBuilderCache.release(sb2));
        } else {
            IMLog.i("not show");
        }
        ((ConcurrentHashMap) LIZLLL).remove(str);
    }

    public static boolean LJFF(IMSessionInteract sessionInteract) {
        SingleSessionInteract singleSessionInteract;
        Intrinsics.checkNotNullParameter(sessionInteract, "sessionInteract");
        FastMediaState.Type typeLIZ = null;
        if (sessionInteract instanceof SingleSessionInteract) {
            singleSessionInteract = (SingleSessionInteract) sessionInteract;
        } else {
            singleSessionInteract = null;
        }
        if (singleSessionInteract == null) {
            return false;
        }
        FastMediaState.Type typeLJIILIIL = singleSessionInteract.LJIJJ().LJIILIIL();
        FastMediaState fastMediaStateLJII = singleSessionInteract.LJIIJ().LJII();
        if (fastMediaStateLJII != null) {
            typeLIZ = fastMediaStateLJII.LIZ();
        }
        FastMediaState.Type type = FastMediaState.Type.OnlineSayHelloLight;
        if (typeLJIILIIL != type && typeLIZ == type) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exit, id: ");
            sb.append(singleSessionInteract.a);
            sb.append(' ');
            sb.append(typeLJIILIIL);
            sb.append(' ');
            sb.append(typeLIZ);
            IMLog.i(StringBuilderCache.release(sb));
        } else if (typeLJIILIIL != type || typeLIZ == type) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Conversation conversation, EntryLightInteractionConf entryLightInteractionConf, String str, SessionListUserActiveViewModel sessionListUserActiveViewModel) {
        Integer activeCount;
        int iIntValue;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if ((C331301Ae.LIZ & 2) != 0) {
            return false;
        }
        String conversationId = conversation.getConversationId();
        if (conversationId == null) {
            LIZLLL(conversationId);
            IMLog.i("no cid");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid ");
        sb.append(conversationId);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (entryLightInteractionConf != null && str != null) {
            if (conversation.getUnreadCount() > 0) {
                LIZLLL(conversationId);
                IMLog.i("has unread");
                return false;
            }
            Message lastMessage = conversation.getLastMessage();
            if (lastMessage != null && System.currentTimeMillis() - C1750780vYH.LIZ(lastMessage) < ((C960110az0) ImSessionGreetConfigSettings.LIZIZ.getValue()).LIZIZ() * 60 * 1000) {
                LIZLLL(conversationId);
                IMLog.i("lastMessage in 30 minute");
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - C1754050vdY.LJ().LJJIJLIJ(conversationId);
            long j = LIZIZ;
            if (jCurrentTimeMillis <= j) {
                LIZLLL(conversationId);
                IMLog.i("in interval");
                return false;
            }
            if (!ImChatTabGreetPriorityExp.LIZJ()) {
                Set<Long> set = C1860620yPR.LIZ;
                if (System.currentTimeMillis() - C1860620yPR.LIZ(conversationId, FastMediaState.Type.OnlineSayHelloLight) <= j) {
                    LIZLLL(conversationId);
                    IMLog.i("in light show interval");
                    return false;
                }
            }
            Pair pair = (Pair) ((ConcurrentHashMap) LIZLLL).get(conversationId);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (pair != null && jCurrentTimeMillis2 < ((Number) pair.getSecond()).longValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("使用缓存结果: cid=");
                sb2.append(conversationId);
                sb2.append(", result=");
                sb2.append(((Boolean) pair.getFirst()).booleanValue());
                IMLog.LIZ(StringBuilderCache.release(sb2));
                return ((Boolean) pair.getFirst()).booleanValue();
            }
            if (conversation.isGroupChat() && (ImChatTabGreetPriorityExp.LIZ() & 8) == 8) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SESSION_PULL, conversation.getConversationId());
                if (groupActiveInfoLJIIIZ != null && groupActiveInfoLJIIIZ.getOnline()) {
                    Integer activeCount2 = groupActiveInfoLJIIIZ.getActiveCount();
                    if (activeCount2 != null) {
                        iIntValue = activeCount2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (iIntValue >= ((Number) ImGroupOnlineGreetExp.LIZ.getValue()).intValue()) {
                        ABIMBizAccountOtherFilterLight aBIMBizAccountOtherFilterLight = ABIMBizAccountOtherFilterLight.LIZ;
                        if (ABIMBizAccountOtherFilterLight.LIZIZ(conversation)) {
                            IMLog.i("filter");
                            return false;
                        }
                    }
                }
                LIZLLL(conversationId);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("groupActiveInfo = null or !online, ");
                if (groupActiveInfoLJIIIZ != null) {
                    activeCount = groupActiveInfoLJIIIZ.getActiveCount();
                } else {
                    activeCount = null;
                }
                sb3.append(activeCount);
                sb3.append(" < ");
                sb3.append(((Number) ImGroupOnlineGreetExp.LIZ.getValue()).intValue());
                IMLog.i(StringBuilderCache.release(sb3));
                return false;
            }
            if (sessionListUserActiveViewModel == null) {
                LIZLLL(conversationId);
                IMLog.i("userActiveWM = null");
                return false;
            }
            String conversationId2 = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            Long lCl1 = sessionListUserActiveViewModel.cl1(ConversationExtKt.LJJ(conversation), conversationId2);
            if (lCl1 == null) {
                lCl1 = 0L;
            }
            boolean zBooleanValue = UserActiveStatusManager.LJJIFFI(lCl1.longValue()).getFirst().booleanValue();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("single_online: ");
            sb4.append(lCl1);
            sb4.append(", ");
            sb4.append(zBooleanValue);
            IMLog.i(StringBuilderCache.release(sb4));
            if (!zBooleanValue) {
                IMLog.i(BuiltinFetcher.BUILTIN_DIR);
                LIZLLL(conversationId);
                return false;
            }
            ABIMBizAccountOtherFilterLight aBIMBizAccountOtherFilterLight2 = ABIMBizAccountOtherFilterLight.LIZ;
            if (ABIMBizAccountOtherFilterLight.LIZIZ(conversation) || ABIMRelationFilterLight.LIZIZ(ConversationExtKt.LJIL(conversation), ConversationExtKt.LJIJ(conversation))) {
                IMLog.i("filter");
                return false;
            }
            ((ConcurrentHashMap) LIZJ).put(conversationId, Boolean.TRUE);
            return true;
        }
        LIZLLL(conversationId);
        IMLog.i("confName or url is null");
        return false;
    }
}
