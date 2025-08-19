package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formatcard.FormatCardCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formatcard.FormatCardCellUI;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWL, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MWL extends C573750MVm {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MWL(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C573750MVm, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C0MWN(injectionAware, this) { // from class: X.0MWP
                @Override // X.C0MWN, X.C0MWV, X.C0MW4
                public final AbstractC1705740uNd LJJLIIIJ() {
                    return new AbstractC1705740uNd() { // from class: X.0MWQ
                        @Override // X.AbstractC1705740uNd
                        public final void LIZ() {
                            FormatCardCellLogic formatCardCellLogic = new FormatCardCellLogic(this.LIZJ.f1777O);
                            formatCardCellLogic.setClass(TextOnlyState.class, FormatCardCellUI.class);
                            ((ArrayList) this.LIZ).add(formatCardCellLogic);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(injectionAware, this);
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    Intrinsics.checkNotNullParameter(this, "data");
                }
            };
        }
        return LJFF(injectionAware);
    }

    @Override // X.C573750MVm, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(eachMsg.getConversationId());
        if (C1705330uMy.LIZLLL(eachMsg) && ConversationExtKt.LLJILJIL(conversationLJII, true) && C573750MVm.LJIILJJIL(eachMsg)) {
            return true;
        }
        return false;
    }
}
