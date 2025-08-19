package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711950uXe {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(String str) {
        if (str != null && str.length() != 0 && !Intrinsics.areEqual("null", str)) {
            return str;
        }
        return "";
    }

    public static HashMap LIZIZ(String str, HashMap map) {
        String strLJJLIIIJLLLLLLLZ;
        String strLJJJI;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            IMLog.i("IMGroupEventUtils", O.C("conversation is null, conversationId = ", str));
            return new HashMap();
        }
        if (!conversationLJII.isThreadChat()) {
            return new HashMap();
        }
        if (map == null) {
            map = new HashMap();
        }
        try {
            map.put("client_thread_id", conversationLJII.getConversationId());
            if (!conversationLJII.isTemp()) {
                map.put("server_thread_id", String.valueOf(conversationLJII.getConversationShortId()));
            }
            map.put("parent_conversation_id", String.valueOf(conversationLJII.getRootConversationShortId()));
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(conversationLJII.getRootConversationShortId()));
            if (conversationLJI != null && (strLJJJI = ConversationExtKt.LJJJI(conversationLJI)) != null) {
                map.put("group_category", strLJJJI);
            }
            if (conversationLJI != null) {
                map.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJI));
            }
            if (conversationLJI != null && (strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJI)) != null) {
                map.put("group_create_type_new", strLJJLIIIJLLLLLLLZ);
                return map;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.mon.gr.img7", "buthcomp", "java/lang/Exception", ProfileManager.VERSION);
        }
        return map;
    }

    public static HashMap LIZ(String str, HashMap map) {
        int size;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversation is null, conversationId = ");
            sb.append(str);
            IMLog.i("IMGroupEventUtils", StringBuilderCache.release(sb));
            return new HashMap();
        }
        if (!conversationLJII.isGroupChat()) {
            return new HashMap();
        }
        if (map == null) {
            map = new HashMap();
        }
        try {
            int conversationType = conversationLJII.getConversationType();
            String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversationLJII);
            String str2 = "0";
            if (TextUtils.isEmpty(strLJJIJIIJIL)) {
                strLJJIJIIJIL = "0";
            }
            String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
            String strLJJJLL = ConversationExtKt.LJJJLL(conversationLJII);
            String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
            int memberCount = conversationLJII.getMemberCount();
            String strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJII);
            List<Message> unreadSelfMentionedMessages = conversationLJII.getUnreadSelfMentionedMessages();
            if (unreadSelfMentionedMessages != null) {
                size = unreadSelfMentionedMessages.size();
            } else {
                size = 0;
            }
            int iLJJJJIZL = ConversationExtKt.LJJJJIZL(conversationLJII);
            boolean z = true;
            if (!conversationLJII.isDissolved()) {
                z = false;
            }
            if (z && C1838840xqJ.LIZIZ.LIZJ().LJ(conversationLJII)) {
                str2 = ProfileManager.VERSION;
            }
            map.put("group_create_type", LIZJ(strLJJIJIIJIL));
            map.put("conversation_type", LIZJ(String.valueOf(conversationType)));
            map.put("group_create_source", LIZJ(strLJJJLL));
            if (IMExtensionsKt.isNonNullOrEmpty(strLJJLIIIJLLLLLLLZ)) {
                Intrinsics.checkNotNull(strLJJLIIIJLLLLLLLZ);
                map.put("group_create_type_new", strLJJLIIIJLLLLLLLZ);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(strLJJJI)) {
                Intrinsics.checkNotNull(strLJJJI);
                map.put("group_category", strLJJJI);
            }
            map.put("is_disband_group", LIZJ(str2));
            map.put("member_count", LIZJ(String.valueOf(memberCount)));
            map.put("owner_id", LIZJ(strLJJJJZ));
            map.put("group_unread_count", LIZJ(String.valueOf(conversationLJII.getUnreadCount())));
            map.put("group_biz_unread_count", LIZJ(String.valueOf(conversationLJII.getBizUnreadCount())));
            map.put("group_unread_mention_self_count", String.valueOf(size));
            map.put("group_member_limit", String.valueOf(iLJJJJIZL));
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.mon.gr.img7", "bugrcomp", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return map;
        }
    }
}
