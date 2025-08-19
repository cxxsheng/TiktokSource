package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleAddExposure;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleDressUpExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.CardContentTopHintCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.CardContentTopHintCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.CardContentTopHintState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ItemCoverState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressBubbleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressUpCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressUpState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.SelfDressBubbleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.SelfDressUpCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.SelfDressUpState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AbsTextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AdvTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AdvTipsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AdvTipsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AiMsgReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AiMsgReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AiMsgReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.B2CQuickReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.B2CQuickReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.B2cQuickReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.EditBackgroundCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.EditBackgroundCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.FormatMsgSourceCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.FormatMsgSourceCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.FormatMsgSourceState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.SmartAssistantCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.SmartAssistantCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.SmartAssistantState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextBottomMoreCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextBottomMoreCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextBottomMoreState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupEnableAssistantMsgCard;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MW4, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MW4 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1777O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1777O;
    }

    public AbstractC1705740uNd LJJLIIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MW8
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                TextCellLogic textCellLogic = new TextCellLogic(this.LIZJ.f1777O);
                textCellLogic.setClass(TextOnlyState.class, TextOnlyCellUI.class);
                ((ArrayList) this.LIZ).add(textCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(LJJLIIIJ()).LIZJ(new AbstractC1705740uNd() { // from class: X.0MXV
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                AdvTipsCellLogic advTipsCellLogic = new AdvTipsCellLogic(this.LIZJ.f1777O);
                advTipsCellLogic.setClass(AdvTipsState.class, AdvTipsCellUI.class);
                ((ArrayList) this.LIZ).add(advTipsCellLogic);
                SmartAssistantCellLogic smartAssistantCellLogic = new SmartAssistantCellLogic(this.LIZJ.f1777O);
                smartAssistantCellLogic.setClass(SmartAssistantState.class, SmartAssistantCellUI.class);
                ((ArrayList) this.LIZ).add(smartAssistantCellLogic);
                AiMsgReplyCellLogic aiMsgReplyCellLogic = new AiMsgReplyCellLogic(this.LIZJ.f1777O);
                aiMsgReplyCellLogic.setClass(AiMsgReplyState.class, AiMsgReplyCellUI.class);
                ((ArrayList) this.LIZ).add(aiMsgReplyCellLogic);
                EditBackgroundCellLogic editBackgroundCellLogic = new EditBackgroundCellLogic(this.LIZJ.f1777O);
                editBackgroundCellLogic.setClass(ItemCoverState.class, EditBackgroundCellUI.class);
                ((ArrayList) this.LIZ).add(editBackgroundCellLogic);
                B2CQuickReplyCellLogic b2CQuickReplyCellLogic = new B2CQuickReplyCellLogic(this.LIZJ.f1777O);
                b2CQuickReplyCellLogic.setClass(B2cQuickReplyState.class, B2CQuickReplyCellUI.class);
                ((ArrayList) this.LIZ).add(b2CQuickReplyCellLogic);
                FormatMsgSourceCellLogic formatMsgSourceCellLogic = new FormatMsgSourceCellLogic(this.LIZJ.f1777O);
                formatMsgSourceCellLogic.setClass(FormatMsgSourceState.class, FormatMsgSourceCellUI.class);
                ((ArrayList) this.LIZ).add(formatMsgSourceCellLogic);
                if (((Number) IMGroupEnableAssistantMsgCard.LIZ.getValue()).intValue() == 1) {
                    CardContentTopHintCellLogic cardContentTopHintCellLogic = new CardContentTopHintCellLogic(this.LIZJ.f1777O);
                    cardContentTopHintCellLogic.setClass(CardContentTopHintState.class, CardContentTopHintCellUI.class);
                    ((ArrayList) this.LIZ).add(cardContentTopHintCellLogic);
                    TextBottomMoreCellLogic textBottomMoreCellLogic = new TextBottomMoreCellLogic(this.LIZJ.f1777O);
                    textBottomMoreCellLogic.setClass(TextBottomMoreState.class, TextBottomMoreCellUI.class);
                    ((ArrayList) this.LIZ).add(textBottomMoreCellLogic);
                }
                if (IMMsgBubbleDressUpExp.LIZ()) {
                    DressBubbleCellLogic dressBubbleCellLogic = new DressBubbleCellLogic(this.LIZJ.f1777O);
                    dressBubbleCellLogic.setClass(DressUpState.class, DressUpCellUI.class);
                    ((ArrayList) this.LIZ).add(dressBubbleCellLogic);
                    if (IMMsgBubbleAddExposure.LIZ()) {
                        SelfDressBubbleCellLogic selfDressBubbleCellLogic = new SelfDressBubbleCellLogic(this.LIZJ.f1777O);
                        selfDressBubbleCellLogic.setClass(SelfDressUpState.class, SelfDressUpCellUI.class);
                        ((ArrayList) this.LIZ).add(selfDressBubbleCellLogic);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public void LJJJLIIL() {
        this.K = C0MW7.LIZ(LJJIL(), LJJJJJL(), this.x);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJLI() {
        BaseContent baseContentLJJIJL;
        BaseContent baseContentLJJIJL2;
        SessionInfo sessionInfo = this.x;
        if (!(sessionInfo instanceof GroupSessionInfo)) {
            return false;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJJLIIIJJI((GroupSessionInfo) sessionInfo) && CommonExtKt.LJIILL(LJJIL())) {
            Message msg = LJJIL();
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (LJJIJL() == null || (((baseContentLJJIJL = LJJIJL()) != null && baseContentLJJIJL.getType() == 706) || ((baseContentLJJIJL2 = LJJIJL()) != null && baseContentLJJIJL2.getType() == 708))) {
                return false;
            }
            BaseContent baseContentLJJIJL3 = LJJIJL();
            if ((baseContentLJJIJL3 == null || baseContentLJJIJL3.getType() != 707) && !C1729600v07.LJJJJI(msg)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public boolean LJJJJJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View.OnLongClickListener onLongClickListener = this.E;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(v);
        }
        IMModuleTag iMModuleTag = IMModuleTag.CELL_LONG_CLICK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextCellInteract handleContentLongClick invoked, mLongClickListener=");
        sb.append(this.E);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return true;
    }

    public String LJJLIIIJILLIZJL(C0MZQ c0mzq) {
        C581680Mkt stateReference;
        TextOnlyState textOnlyState;
        CharSequence text;
        AbsCellLogic absCellLogic = (AbsCellLogic) LJIJJ(AbsTextCellLogic.class);
        if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (textOnlyState = (TextOnlyState) stateReference.LIZ) != null && (text = textOnlyState.getText()) != null) {
            return text.toString();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(baseContent, this, contextLJIILLIIL) { // from class: X.0MW5
            public final /* synthetic */ C0MW4 LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJJI(View v) {
                C0MLN c0mln;
                Intrinsics.checkNotNullParameter(v, "v");
                if (IMExtensionsKt.isNonNullOrEmpty(this.LJIIJ.LJJLIIIJILLIZJL(null)) && (c0mln = this.LJ) != null) {
                    c0mln.LIZIZ(this.LJIIIZ);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                Intrinsics.checkNotNullParameter(v, "v");
                String strLJJLIIIJILLIZJL = this.LJIIJ.LJJLIIIJILLIZJL(c0mzq);
                if (IMExtensionsKt.isNonNullOrEmpty(strLJJLIIIJILLIZJL)) {
                    Intrinsics.checkNotNull(strLJJLIIIJILLIZJL);
                    C205157159k.LIZ(strLJJLIIIJILLIZJL);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                Intrinsics.checkNotNullParameter(v, "v");
                IMMsgTextViewKt.LIZ(this.LIZ, this.LJIIJ.LJJLIIIJILLIZJL(c0mzq), "bpea-im_text_message_long_click_copy");
                EventBusWrapper.post(new C0MW9(this.LJIIIZ, this.LIZLLL));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent);
                this.LJIIJ = this;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MW4(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1777O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zIsSelf = message.isSelf();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zIsSelf) { // from class: X.0MW3
            public final boolean LJIIIZ;
            public final /* synthetic */ Message LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return C1710350uV4.LIZLLL(this.LJIIJ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                if (super.LIZIZ() && this.LJIIJ.getMsgId() != 0) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (super.LJFF() && this.LJIIJ.getMsgId() != 0) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJ() {
                if (super.LJIIJ() && this.LJIIJ.getMsgId() != 0) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (this.LJIIIZ && this.LJIIJ.getMsgId() != 0) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (super.LJIL() && this.LJIIJ.getMsgId() != 0) {
                    return true;
                }
                return false;
            }

            {
                TextContent textContent;
                this.LJIIJ = message;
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
}
