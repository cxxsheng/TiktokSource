package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MiC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580010MiC extends AbstractC559790Lqg {
    public static final C580010MiC LIZIZ = new C580010MiC();

    @Override // X.AbstractC559790Lqg
    public final boolean LJ(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof IMUser) {
            if (!new C0MIE().LIZ(item)) {
                return false;
            }
            return true;
        }
        if (item instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) item;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
            if ((conversationLJII != null && C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII)) || !iMConversation.isGroupStatusValid()) {
                return false;
            }
            if (C1709030uSw.LIZIZ(iMConversation.getConversationId())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Share panel RecentConversationFilter3 ");
                sb.append(iMConversation.getConversationId());
                IMLog.i(StringBuilderCache.release(sb));
                return false;
            }
            return true;
        }
        return true;
    }
}
