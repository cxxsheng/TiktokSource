package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUT extends C573750MVm {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUT(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C573750MVm, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100018)) {
            return new C0MWV(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C573750MVm, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(eachMsg.getConversationId());
        if (C1705330uMy.LIZLLL(eachMsg) && !ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            return true;
        }
        return false;
    }
}
