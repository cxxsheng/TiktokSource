package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.PlogMsgCodeSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C575170MaO extends C577040MdP<AIPlogMsgContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C575170MaO(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C575100MaH(injectionAware, this);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(eachMsg.getConversationId());
        if (eachMsg.getMsgType() == 155 && ((C575190MaQ) PlogMsgCodeSettings.LIZIZ.getValue()).LIZJ() && !ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            return true;
        }
        return false;
    }
}
