package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentCellHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571710MNq extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1722O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1722O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MNp
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                CommentPageContentCell commentPageContentCell = new CommentPageContentCell(this.LIZJ.f1722O);
                commentPageContentCell.setClass(CommentPageContentState.class, CommentPageContentCellHolder.class);
                ((ArrayList) this.LIZ).add(commentPageContentCell);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uOB
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                C1706090uOC c1706090uOC = new C1706090uOC();
                c1706090uOC.LIZ(ContentAndSireContainerUI.class);
                ((ArrayList) this.LIZ).add(c1706090uOC);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return !C539450Kyy.LIZJ(LJJIL());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(message, baseContent, contextLJIILLIIL) { // from class: X.0MNo
            public final /* synthetic */ BaseContent LJIIIZ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJFF(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                super.LJFF(v);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                super.LJIIJ(v);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                CommentPageReplyContent commentPageReplyContent;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context = this.LIZ;
                BaseContent baseContent2 = this.LJIIIZ;
                String commentText = null;
                if ((baseContent2 instanceof CommentPageReplyContent) && (commentPageReplyContent = (CommentPageReplyContent) baseContent2) != null) {
                    commentText = commentPageReplyContent.getCommentText(true);
                }
                IMMsgTextViewKt.LIZ(context, commentText, "bpea-im_comment_share_message_long_click_copy");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                CommentPageReplyContent commentPageReplyContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ;
                String commentText = null;
                if ((baseContent2 instanceof CommentPageReplyContent) && (commentPageReplyContent = (CommentPageReplyContent) baseContent2) != null) {
                    commentText = commentPageReplyContent.getCommentText(true);
                }
                if (IMExtensionsKt.isNonNullOrEmpty(commentText)) {
                    Intrinsics.checkNotNull(commentText);
                    C205157159k.LIZ(commentText);
                }
            }

            {
                this.LJIIIZ = baseContent;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571710MNq(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1722O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MNr
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return C0MNZ.LIZ(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return C0MNZ.LIZ(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return C0MNZ.LIZ(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (super.LJFF() && C0MNZ.LIZ(this.LIZIZ)) {
                    return true;
                }
                return false;
            }
        };
    }
}
