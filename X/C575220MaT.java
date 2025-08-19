package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card.FormatVoiceChatContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575220MaT extends C577040MdP<FormatVoiceChatContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C575220MaT(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C575210MaS(injectionAware, this);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 800) {
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(eachMsg.getConversationId());
        BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, FormatVoiceChatContent.class, false);
        if (baseContent == null || baseContent.getType() != 80001 || !ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            return false;
        }
        return true;
    }
}
