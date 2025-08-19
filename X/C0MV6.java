package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitext.AITextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitext.AITextCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MV6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MV6 extends C573750MVm {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MV6(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C573750MVm, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100019)) {
            return new C0MW4(injectionAware, this) { // from class: X.0MVs
                @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final boolean LJJIJ() {
                    return false;
                }

                @Override // X.C0MW4
                public final AbstractC1705740uNd LJJLIIIJ() {
                    return new AbstractC1705740uNd() { // from class: X.0MVt
                        @Override // X.AbstractC1705740uNd
                        public final void LIZ() {
                            AITextCellLogic aITextCellLogic = new AITextCellLogic(this.LIZJ.f1777O);
                            aITextCellLogic.setClass(TextOnlyState.class, AITextCellUI.class);
                            ((ArrayList) this.LIZ).add(aITextCellLogic);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(injectionAware, this);
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    Intrinsics.checkNotNullParameter(this, "data");
                }

                @Override // X.C0MW4, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    final Context contextLJIILLIIL = LJIILLIIL();
                    final boolean zLJJJJJL = LJJJJJL();
                    return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MVu
                        public final boolean LJIIIZ;

                        @Override // X.C575070MaE, X.InterfaceC1709500uTh
                        public final boolean LIZ() {
                            return false;
                        }

                        @Override // X.C575070MaE, X.InterfaceC1709500uTh
                        public final boolean LJIIL() {
                            return this.LJIIIZ;
                        }

                        @Override // X.C575070MaE, X.InterfaceC1709500uTh
                        public final boolean LJIILIIL() {
                            return this.LJIIIZ;
                        }

                        {
                            TextContent textContent;
                            if (baseContent instanceof TextContent) {
                                textContent = (TextContent) baseContent;
                            } else {
                                textContent = null;
                            }
                            boolean z = true;
                            if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                                z = false;
                            }
                            this.LJIIIZ = z;
                        }
                    };
                }
            };
        }
        return LJFF(injectionAware);
    }

    @Override // X.C573750MVm, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Map<String, String> ext;
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(eachMsg.getConversationId());
        String str = C1717240ugB.LIZ;
        if (ConversationExtKt.LLJJIJIL(C1723450uqC.LIZ().LJII(eachMsg.getConversationId())) && eachMsg.getMsgType() == 7 && (ext = eachMsg.getExt()) != null && ext.get("a:is_from_robot") != null && (baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, TextContent.class, true)) != null && baseContent.getType() == 712 && ConversationExtKt.LLJJIJIL(conversationLJII)) {
            return true;
        }
        return false;
    }
}
