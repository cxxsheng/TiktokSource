package X;

import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.MessageNotFloatAndNotHintExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0yTU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863130yTU {
    public static volatile C1863130yTU LIZ;

    public static C1863130yTU LIZLLL() {
        if (LIZ == null) {
            synchronized (C1863130yTU.class) {
                if (LIZ == null) {
                    LIZ = new C1863130yTU();
                }
            }
        }
        return LIZ;
    }

    public static long LIZJ(Conversation conversation) {
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String conversationId = conversation.getConversationId();
        int i = C226400nL.LIZ;
        c20433414qfLIZ.getClass();
        List listLJLIL = C20433614qh.LJ().LJLIL(i, conversationId);
        if (listLJLIL != null && !listLJLIL.isEmpty()) {
            Message messageLIZIZ = LIZIZ(listLJLIL);
            if (messageLIZIZ == null) {
                if (conversation.getLastMessage() != null && conversation.isLastHintMessageUpdated() && conversation.getLastHintMessage() != null) {
                    return conversation.getLastMessage().getCreatedAt();
                }
                return -1L;
            }
            return messageLIZIZ.getCreatedAt();
        }
        return -1L;
    }

    public static long LIZ(Conversation conversation) {
        boolean z = true;
        if (conversation != null && conversation.getLastMessage() != null) {
            Message lastMessage = conversation.getLastMessage();
            long createdAt = lastMessage.getCreatedAt();
            if (MessageExtKt.LJII(lastMessage)) {
                createdAt = LIZJ(conversation);
            } else if (lastMessage.getMsgType() == 81) {
                createdAt = conversation.getSortOrder();
            } else if (lastMessage.getMsgType() == 9996 || lastMessage.getMsgType() == 1010 || ((lastMessage.getMsgType() == 9984 && C1754270vdu.LIZIZ().LJLIL(lastMessage, true).getType() == 998401) || !C1866740yZJ.LIZJ.filter(lastMessage))) {
                createdAt = LIZJ(conversation);
            }
            if (conversation.getOrderTimestamp() <= 0 || conversation.getOrderTimestamp() < createdAt) {
                conversation.setOrderTimestamp(createdAt);
                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversation.getConversationId());
                conversationModelImplLIZ.LJIJJ().M1(createdAt, conversationModelImplLIZ.LIZIZ);
            }
            return createdAt;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversation is null ? ");
        if (conversation != null) {
            z = false;
        }
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        return 0L;
    }

    public static Message LIZIZ(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Message message = (Message) it.next();
                if (message != null) {
                    ArrayList arrayList = new ArrayList();
                    Lazy lazy = MessageNotFloatAndNotHintExperiment.LJ;
                    if (!((ArrayList) lazy.getValue()).isEmpty()) {
                        arrayList.addAll((ArrayList) lazy.getValue());
                    } else {
                        arrayList.add(1);
                        arrayList.add(1001);
                        arrayList.add(110);
                        arrayList.add(103);
                        arrayList.add(9996);
                    }
                    if (arrayList.contains(Integer.valueOf(message.getMsgType()))) {
                        if (C1866740yZJ.LIZJ.filter(message)) {
                            return message;
                        }
                    } else {
                        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
                        if (baseContentLJLIL != null) {
                            int type = baseContentLJLIL.getType();
                            if (message.getMsgType() != 9996 && message.getMsgType() != 1010 && type != 998401 && !MessageExtKt.LJII(message)) {
                                return message;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }
}
