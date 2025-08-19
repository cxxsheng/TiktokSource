package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.groupchains.GroupChainsContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupBGCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsBgContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsBgContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsJoinReceiverCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsJoinReceiverUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsJoinSenderCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsJoinSenderUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsJoinState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571850MOe extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571860MOf> f1726O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571860MOf> LJIJ() {
        return this.f1726O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MOd
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GroupChainsTextCellLogic groupChainsTextCellLogic = new GroupChainsTextCellLogic(this.LIZJ.f1726O);
                groupChainsTextCellLogic.setClass(GroupChainsTextState.class, GroupChainsTextCellUI.class);
                ((ArrayList) this.LIZ).add(groupChainsTextCellLogic);
                GroupChainsBgContentCellLogic groupChainsBgContentCellLogic = new GroupChainsBgContentCellLogic(this.LIZJ.f1726O);
                groupChainsBgContentCellLogic.setClass(GroupBGCellState.class, GroupChainsBgContentCellUI.class);
                ((ArrayList) this.LIZ).add(groupChainsBgContentCellLogic);
                C581270MkE c581270MkEStyleConfigOverlay = this.LIZJ.styleConfigOverlay();
                if (c581270MkEStyleConfigOverlay != null && c581270MkEStyleConfigOverlay.LIZLLL != null) {
                    return;
                }
                GroupChainsJoinSenderCellLogic groupChainsJoinSenderCellLogic = new GroupChainsJoinSenderCellLogic(this.LIZJ.f1726O);
                groupChainsJoinSenderCellLogic.setClass(GroupChainsJoinState.class, GroupChainsJoinSenderUI.class);
                ((ArrayList) this.LIZ).add(groupChainsJoinSenderCellLogic);
                GroupChainsJoinReceiverCellLogic groupChainsJoinReceiverCellLogic = new GroupChainsJoinReceiverCellLogic(this.LIZJ.f1726O);
                groupChainsJoinReceiverCellLogic.setClass(GroupChainsJoinState.class, GroupChainsJoinReceiverUI.class);
                ((ArrayList) this.LIZ).add(groupChainsJoinReceiverCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uNv
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<GroupChainsContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<GroupChainsContainerUI>() { // from class: X.0uNw
                };
                abstractC1710600uVT.LIZ(GroupChainsContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View.OnLongClickListener onLongClickListener = this.E;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(v);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(message, baseContent, contextLJIILLIIL) { // from class: X.0MOc
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                String strLJFF;
                C581680Mkt stateReference;
                GroupChainsTextState groupChainsTextState;
                GroupChainsContent content;
                Intrinsics.checkNotNullParameter(v, "v");
                AbsCellLogic absCellLogic = (AbsCellLogic) this.LJIJI(GroupChainsTextCellLogic.class);
                if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (groupChainsTextState = (GroupChainsTextState) stateReference.LIZ) != null && (content = groupChainsTextState.getContent()) != null) {
                    strLJFF = C581720Mkx.LJFF(content);
                } else {
                    strLJFF = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(strLJFF)) {
                    Intrinsics.checkNotNull(strLJFF);
                    C205157159k.LIZ(strLJFF);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                String strLJ;
                C581680Mkt stateReference;
                GroupChainsTextState groupChainsTextState;
                GroupChainsContent content;
                Intrinsics.checkNotNullParameter(v, "v");
                AbsCellLogic absCellLogic = (AbsCellLogic) this.LJIJI(GroupChainsTextCellLogic.class);
                if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (groupChainsTextState = (GroupChainsTextState) stateReference.LIZ) != null && (content = groupChainsTextState.getContent()) != null) {
                    strLJ = C581720Mkx.LJ(content, -1);
                } else {
                    strLJ = null;
                }
                IMMsgTextViewKt.LIZ(this.LIZ, strLJ, "bpea-im_text_message_long_click_copy");
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571850MOe(InjectionAware injectionAware, C571860MOf data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1726O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zIsSelf = message.isSelf();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zIsSelf) { // from class: X.0MOg
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }
        };
    }
}
