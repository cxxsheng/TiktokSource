package Y;

import X.AbstractC1754990vf4;
import X.C1716060ueH;
import X.C1835810xlQ;
import X.C576640Mcl;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AObjectS126S0000000_34 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public AObjectS126S0000000_34(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS126S0000000_34 aObjectS126S0000000_34, Object obj) {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code:");
            sb.append(c1835810xlQ.LIZ);
            sb.append(", msg: ");
            sb.append(c1835810xlQ.LIZJ);
            IMLog.e("IMService#startChat(4)", StringBuilderCache.release(sb));
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS126S0000000_34 aObjectS126S0000000_34, Object obj) {
        boolean z;
        Conversation conversation = (Conversation) obj;
        if (conversation != null && conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT && conversation.getLastMessage() != null && conversation.getLastMessage().getMsgType() != 15 && AbstractC1754990vf4.LIZLLL(conversation.getConversationId()) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$0(AObjectS126S0000000_34 aObjectS126S0000000_34, Object obj) {
        BaseContent baseContentLIZ;
        BaseContent baseContentLIZ2;
        C1716060ueH event = (C1716060ueH) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        List<Message> list = event.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Message message = (Message) obj2;
            Object contentObj = message.getContentObj();
            if (!(contentObj instanceof BaseContent) || (baseContentLIZ2 = (BaseContent) contentObj) == null) {
                baseContentLIZ2 = C576640Mcl.LIZ(message);
            }
            if (baseContentLIZ2.getType() != 100141 && baseContentLIZ2.getType() != 100142 && baseContentLIZ2.getType() != 100147) {
                arrayList.add(obj2);
            }
        }
        List<Message> list2 = event.LIZJ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list2) {
            Message message2 = (Message) obj3;
            Object contentObj2 = message2.getContentObj();
            if (!(contentObj2 instanceof BaseContent) || (baseContentLIZ = (BaseContent) contentObj2) == null) {
                baseContentLIZ = C576640Mcl.LIZ(message2);
            }
            if (baseContentLIZ.getType() != 100141 && baseContentLIZ.getType() != 100142 && baseContentLIZ.getType() != 100147) {
                arrayList2.add(obj3);
            }
        }
        return new C1716060ueH(arrayList, event.LIZIZ, arrayList2);
    }
}
