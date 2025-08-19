package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleDressUpExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.ContentDressBubbleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressUpState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.InsideCellDressBubbleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.voice.VoiceContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceToTextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceToTextCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceToTextState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceUnreadCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceUnreadCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceUnreadCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573950MWg extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1782O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1782O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MWi
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                VoiceAndTextContentCellLogic voiceAndTextContentCellLogic = new VoiceAndTextContentCellLogic(this.LIZJ.f1782O);
                voiceAndTextContentCellLogic.setClass(VoiceAndTextState.class, VoiceAndTextContentCellUI.class);
                ((ArrayList) this.LIZ).add(voiceAndTextContentCellLogic);
                BgContentCellLogic bgContentCellLogic = new BgContentCellLogic(this.LIZJ.f1782O);
                bgContentCellLogic.setClass(BGCellState.class, BgContentCellUI.class);
                ((ArrayList) this.LIZ).add(bgContentCellLogic);
                VoiceUnreadCellLogic voiceUnreadCellLogic = new VoiceUnreadCellLogic(this.LIZJ.f1782O);
                voiceUnreadCellLogic.setClass(VoiceUnreadCellState.class, VoiceUnreadCellUI.class);
                ((ArrayList) this.LIZ).add(voiceUnreadCellLogic);
                C581270MkE c581270MkEStyleConfigOverlay = this.LIZJ.styleConfigOverlay();
                if (c581270MkEStyleConfigOverlay == null || c581270MkEStyleConfigOverlay.LIZLLL == null) {
                    VoiceToTextCellLogic voiceToTextCellLogic = new VoiceToTextCellLogic(this.LIZJ.f1782O);
                    voiceToTextCellLogic.setClass(VoiceToTextState.class, VoiceToTextCellUI.class);
                    ((ArrayList) this.LIZ).add(voiceToTextCellLogic);
                }
                if (IMMsgBubbleDressUpExp.LIZ()) {
                    InsideCellDressBubbleCellLogic insideCellDressBubbleCellLogic = new InsideCellDressBubbleCellLogic(this.LIZJ.f1782O);
                    insideCellDressBubbleCellLogic.setClass(DressUpState.class, ContentDressBubbleCellUI.class);
                    ((ArrayList) this.LIZ).add(insideCellDressBubbleCellLogic);
                }
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uO7
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<VoiceContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<VoiceContainerUI>() { // from class: X.0uO8
                };
                abstractC1710600uVT.LIZ(VoiceContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return !C539450Kyy.LIZJ(LJJIL());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJLI() {
        SessionInfo sessionInfo = this.x;
        if (!(sessionInfo instanceof GroupSessionInfo)) {
            return false;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (!GroupConfigsManager.LJJLIIIJJI((GroupSessionInfo) sessionInfo) || !CommonExtKt.LJIILL(LJJIL())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(message, baseContent, contextLJIILLIIL) { // from class: X.0Mb5
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                VoiceAndTextContentCellLogic voiceAndTextContentCellLogic = (VoiceAndTextContentCellLogic) this.LJIJI(VoiceAndTextContentCellLogic.class);
                if (voiceAndTextContentCellLogic != null) {
                    voiceAndTextContentCellLogic.clickVoiceToText("long_press");
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler
            public final void LJIJJLI(Message toDeleteMessage) {
                Intrinsics.checkNotNullParameter(toDeleteMessage, "toDeleteMessage");
                super.LJIJJLI(toDeleteMessage);
                C1746440vRH.LJ().LIZJ(toDeleteMessage, "GeneralNewVoiceViewHolder.provideHandler");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                Intrinsics.checkNotNullParameter(v, "v");
                String strLIZJ = C1746570vRU.LIZJ(this.LJJIL());
                if (IMExtensionsKt.isNonNullOrEmpty(strLIZJ)) {
                    Intrinsics.checkNotNull(strLIZJ);
                    C205157159k.LIZ(strLIZJ);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                Intrinsics.checkNotNullParameter(v, "v");
                IMMsgTextViewKt.LIZ(this.LIZ, C1746570vRU.LIZJ(this.LJJIL()), "bpea-im_voice_message_long_click_copy");
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573950MWg(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1782O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(message, baseContent, contextLJIILLIIL, zLJJJJJL) { // from class: X.0MWh
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJJLI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJJ() {
                VoiceAndTextContentCellLogic voiceAndTextContentCellLogic = (VoiceAndTextContentCellLogic) this.LJIJI(VoiceAndTextContentCellLogic.class);
                if (voiceAndTextContentCellLogic == null || !voiceAndTextContentCellLogic.getVoiceTextIsVisible()) {
                    return false;
                }
                return true;
            }
        };
    }
}
