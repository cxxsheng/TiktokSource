package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559880Lqp extends AbstractC559790Lqg {
    public static final C559880Lqp LIZIZ = new C559880Lqp();

    @Override // X.AbstractC559790Lqg
    public final boolean LJ(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) item;
            if (iMConversation.isGroupChat()) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                if (ConversationExtKt.LLILZ(conversationLJII) || C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII) || conversationLJII == null || conversationLJII.getMemberCount() < 3) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
