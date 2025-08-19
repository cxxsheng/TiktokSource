package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterchatfromvideocommentlink.EnterChatFromVideoCommentLinkCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterchatfromvideocommentlink.EnterChatFromVideoCommentLinkCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterchatfromvideocommentlink.EnterChatFromVideoCommentLinkState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704210uLA extends C1704080uKx {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1704220uLB> f3678O;

    @Override // X.C1704080uKx, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJIJIIJI() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1704220uLB> LJIJ() {
        return this.f3678O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uL9
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EnterChatFromVideoCommentLinkCellLogic enterChatFromVideoCommentLinkCellLogic = new EnterChatFromVideoCommentLinkCellLogic(this.LIZJ.f3678O);
                enterChatFromVideoCommentLinkCellLogic.setClass(EnterChatFromVideoCommentLinkState.class, EnterChatFromVideoCommentLinkCellUI.class);
                ((ArrayList) this.LIZ).add(enterChatFromVideoCommentLinkCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704210uLA(InjectionAware injectionAware, C1704220uLB data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3678O = new C1704980uMP<>(injectionAware, data, this);
    }
}
