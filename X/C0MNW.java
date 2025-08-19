package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleMobTrack;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare.CommentShareCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare.CommentShareCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare.CommentShareState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MNW extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1720O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1720O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MNV
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                CommentShareCellLogic commentShareCellLogic = new CommentShareCellLogic(this.LIZJ.f1720O);
                commentShareCellLogic.setClass(CommentShareState.class, CommentShareCellUI.class);
                ((ArrayList) this.LIZ).add(commentShareCellLogic);
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
                BgContentCellLogic bgContentCellLogic = new BgContentCellLogic(this.LIZJ.f1720O);
                bgContentCellLogic.setClass(BGCellState.class, BgContentCellUI.class);
                ((ArrayList) this.LIZ).add(bgContentCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return C0MNZ.LIZ(LJJIL());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        if (IMMsgBubbleMobTrack.LIZ()) {
            return true;
        }
        return this instanceof C570540MJd;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(contextLJIILLIIL, message, baseContent) { // from class: X.0MNX
            public final /* synthetic */ BaseContent LJIIIZ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                CommentShareContent commentShareContent;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context = this.LIZ;
                BaseContent baseContent2 = this.LJIIIZ;
                String commentText = null;
                if ((baseContent2 instanceof CommentShareContent) && (commentShareContent = (CommentShareContent) baseContent2) != null) {
                    commentText = commentShareContent.getCommentText(true);
                }
                IMMsgTextViewKt.LIZ(context, commentText, "bpea-im_comment_share_message_long_click_copy");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                CommentShareContent commentShareContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ;
                String commentText = null;
                if ((baseContent2 instanceof CommentShareContent) && (commentShareContent = (CommentShareContent) baseContent2) != null) {
                    commentText = commentShareContent.getCommentText(true);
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
    public C0MNW(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1720O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MNY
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
