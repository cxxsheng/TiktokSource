package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.TopMessageModel;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562270Lug {
    public static final ConcurrentHashMap<String, Set<Message>> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(Message message) {
        String conversationId;
        Conversation conversationLJII;
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 103 || Intrinsics.areEqual(message.getLocalExt().get("mob_im_official_message_showed"), ProfileManager.VERSION) || (conversationLJII = C1723450uqC.LIZ().LJII((conversationId = message.getConversationId()))) == null) {
            return;
        }
        if (C20456814uR.LIZIZ(message) && !Intrinsics.areEqual(ConversationExtKt.LJJIJIIJIL(conversationLJII), "14")) {
            return;
        }
        if (!C20456814uR.LIZIZ(message) && !C20456814uR.LIZJ(message)) {
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(message.getSender());
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "mobOfficialMessageShow";
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
        if (iMUserLJIILJJIL == null) {
            return;
        }
        List<Long> roleIds = iMUserLJIILJJIL.getRoleIds();
        int i = 1;
        if (roleIds != null && roleIds.contains(6L)) {
            if (C20456814uR.LIZIZ(message) && conversationLJII.getTopMessageModels() == null) {
                try {
                    ConcurrentHashMap<String, Set<Message>> concurrentHashMap = LIZ;
                    if (concurrentHashMap.get(conversationId) == null) {
                        concurrentHashMap.put(conversationId, new LinkedHashSet());
                    }
                    Set<Message> set = concurrentHashMap.get(conversationId);
                    if (set != null) {
                        set.add(message);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.mes46", "moff2mes", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            if (C20456814uR.LIZIZ(message)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJIJJLI(message.getMsgId(), "message_id");
            c1849320y7D.LJIL(message.getMsgType(), PushMessageHelper.MESSAGE_TYPE);
            c1849320y7D.LJIL(C1731290v2q.LIZJ(message), "awe_type");
            c1849320y7D.LJIJJLI(message.getSender(), "from_uid");
            c1849320y7D.LJJIFFI("current_uid", C0FQE.LIZ());
            c1849320y7D.LJIJJLI(message.getCreatedAt(), "create_time");
            c1849320y7D.LJIL(message.isBeenBatchMentioned() ? 1 : 0, "at_all");
            List<TopMessageModel> topMessageModels = conversationLJII.getTopMessageModels();
            if (topMessageModels != null) {
                Iterator<T> it = topMessageModels.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((TopMessageModel) next).getTopMessageId() == message.getMsgId()) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                i = 0;
            } else {
                i = 0;
            }
            c1849320y7D.LJIL(i, "stick_top");
            c1849320y7D.LJIL(message.isRecalled() ? 1 : 0, "is_recalled");
            C1866710yZG.LJFF("im_official_message_show", c1849320y7D.builder());
            message.addLocalExt("mob_im_official_message_showed", ProfileManager.VERSION);
            UpdateMessageParam.LJIIIIZZ.getClass();
            CommonExtKt.LJJLIIIJ(message, UpdateMessageParam.LJIIJJI);
        }
    }
}
