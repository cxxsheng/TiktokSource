package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841960xvL {
    public static final Conversation LIZ(IMContact iMContact) {
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        return C1723450uqC.LIZ().LJII(LIZIZ(iMContact));
    }

    public static final boolean LIZJ(IMContact iMContact) {
        IMContact.UserSource userSource;
        if (iMContact != null) {
            userSource = iMContact.getUserSource();
        } else {
            userSource = null;
        }
        if (userSource != IMContact.UserSource.Flow && !(iMContact instanceof IMShareFlowContact)) {
            return false;
        }
        return true;
    }

    public static final IMContact LIZLLL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        if (conversation.isSingleChat()) {
            return ConversationExtKt.LJIILIIL(conversation, "RecentDataSource");
        }
        C1839710xri.LIZ.getClass();
        return C1839710xri.LIZIZ(conversation, true, false);
    }

    public static final String LIZIZ(IMContact iMContact) {
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        if (iMContact instanceof IMUser) {
            return C1754620veT.LIZJ(iMContact.getUidS());
        }
        if (iMContact instanceof IMConversation) {
            String conversationId = ((IMConversation) iMContact).getConversationId();
            Intrinsics.checkNotNull(conversationId);
            return conversationId;
        }
        return "";
    }

    public static final IMContact LJ(C1842020xvR c1842020xvR, String str) {
        Intrinsics.checkNotNullParameter(c1842020xvR, "<this>");
        if (C1748690vUu.LIZ(c1842020xvR.LIZIZ())) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = c1842020xvR.LIZIZ();
            if (str == null) {
                str = "RecommendDataSource";
            }
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = str;
            return IMUserRepository.LJIILJJIL(userRequestParam, null);
        }
        return C1839710xri.LIZ.LIZ(c1842020xvR.LIZ(), C710302jC.LIZIZ());
    }
}
