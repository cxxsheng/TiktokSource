package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705100uMb extends C577040MdP<FormatPersonalCardContent> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final int LJIIIIZZ() {
        return 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1705100uMb(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C1705110uMc(injectionAware, this);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 160) {
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(eachMsg.getConversationId());
        BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, FormatPersonalCardContent.class, false);
        if (baseContent == null || baseContent.getType() != 16001 || !ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            return false;
        }
        return true;
    }
}
