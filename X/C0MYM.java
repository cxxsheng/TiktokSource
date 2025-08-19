package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.refstyle.MediaRefStyleContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.CommentContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.CommentContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.CommentContentState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.MediaRefCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.MediaRefCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.MediaRefState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MYM extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1793O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1793O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MYL
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                MediaRefCellLogic mediaRefCellLogic = new MediaRefCellLogic(this.LIZJ.f1793O);
                mediaRefCellLogic.setClass(MediaRefState.class, MediaRefCellUI.class);
                ((ArrayList) this.LIZ).add(mediaRefCellLogic);
                CommentContentCellLogic commentContentCellLogic = new CommentContentCellLogic(this.LIZJ.f1793O);
                commentContentCellLogic.setClass(CommentContentState.class, CommentContentCellUI.class);
                ((ArrayList) this.LIZ).add(commentContentCellLogic);
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uNz
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<MediaRefStyleContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<MediaRefStyleContainerUI>() { // from class: X.0uO0
                };
                abstractC1710600uVT.LIZ(MediaRefStyleContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return !C539450Kyy.LIZJ(LJJIL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MYM(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1793O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MYP
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }
        };
    }
}
