package X;

import android.view.View;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.PlogMsgCodeSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.format.viewholder.FormatPlogCellLogic;
import com.ss.android.ugc.aweme.im.format.viewholder.FormatPlogCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575180MaP extends C575170MaO {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C575180MaP(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C575170MaO, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C575100MaH(injectionAware, this) { // from class: X.0MaK
            @Override // X.C575100MaH
            public final AbstractC1705740uNd LJJLIIIJ() {
                return new AbstractC1705740uNd() { // from class: X.0MaL
                    @Override // X.AbstractC1705740uNd
                    public final void LIZ() {
                        FormatPlogCellLogic formatPlogCellLogic = new FormatPlogCellLogic(this.LIZJ.f1797O);
                        formatPlogCellLogic.setClass(AIPlogState.class, FormatPlogCellUI.class);
                        ((ArrayList) this.LIZ).add(formatPlogCellLogic);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(injectionAware, this);
                Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                Intrinsics.checkNotNullParameter(this, "data");
            }

            @Override // X.C575100MaH, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
            public final InterfaceC1709710uU2 provideHandler(Message message, BaseContent baseContent) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new DefaultLongClickHandler(baseContent, this, LJIILLIIL()) { // from class: X.0MaJ
                    public final /* synthetic */ C575130MaK LJIIJ;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
                    public final void LJIILIIL(View v, C0MZQ c0mzq) {
                        AbsCellLogic absCellLogic;
                        String strCatchAllText;
                        C581680Mkt stateReference;
                        AIPlogState aIPlogState;
                        AIPlogMsgContent content;
                        Intrinsics.checkNotNullParameter(v, "v");
                        if ((c0mzq == null || (strCatchAllText = c0mzq.LIZ) == null || !IMExtensionsKt.isNonNullOrEmpty(strCatchAllText)) && ((absCellLogic = (AbsCellLogic) LJIJI(FormatPlogCellLogic.class)) == null || (stateReference = absCellLogic.getStateReference()) == null || (aIPlogState = (AIPlogState) stateReference.LIZ) == null || (content = aIPlogState.getContent()) == null || (strCatchAllText = content.catchAllText()) == null)) {
                            strCatchAllText = "";
                        }
                        if (IMExtensionsKt.isNonNullOrEmpty(strCatchAllText)) {
                            C205157159k.LIZ(strCatchAllText);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
                    public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                        String str;
                        String strCatchAllText;
                        C581680Mkt stateReference;
                        AIPlogState aIPlogState;
                        AIPlogMsgContent content;
                        Intrinsics.checkNotNullParameter(v, "v");
                        if (c0mzq != null) {
                            str = c0mzq.LIZ;
                        } else {
                            str = null;
                        }
                        if (str != null && IMExtensionsKt.isNonNullOrEmpty(str)) {
                            IMMsgTextViewKt.LIZ(this.LIZ, str, "bpea-im_text_message_long_click_copy");
                        } else {
                            AbsCellLogic absCellLogic = (AbsCellLogic) LJIJI(FormatPlogCellLogic.class);
                            if (absCellLogic == null || (stateReference = absCellLogic.getStateReference()) == null || (aIPlogState = (AIPlogState) stateReference.LIZ) == null || (content = aIPlogState.getContent()) == null || (strCatchAllText = content.catchAllText()) == null) {
                                strCatchAllText = "";
                            }
                            IMMsgTextViewKt.LIZ(this.LIZ, strCatchAllText, "bpea-im_text_message_long_click_copy");
                        }
                        EventBusWrapper.post(new C0MW9(this.LJIIIZ, this.LIZLLL));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, this.LJIIIZ, baseContent);
                        this.LJIIJ = this;
                    }
                };
            }
        };
    }

    @Override // X.C575170MaO, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(eachMsg.getConversationId());
        if (eachMsg.getMsgType() == 155 && ((C575190MaQ) PlogMsgCodeSettings.LIZIZ.getValue()).LIZJ() && ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            return true;
        }
        return false;
    }
}
