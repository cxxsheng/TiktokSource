package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.hotspotcommentshare.HotspotCommentShareCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.hotspotcommentshare.HotspotCommentShareCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.hotspotcommentshare.HotspotCommentShareState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571640MNj extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571650MNk> f1721O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571650MNk> LJIJ() {
        return this.f1721O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MNi
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                HotspotCommentShareCellLogic hotspotCommentShareCellLogic = new HotspotCommentShareCellLogic(this.LIZJ.f1721O);
                hotspotCommentShareCellLogic.setClass(HotspotCommentShareState.class, HotspotCommentShareCellUI.class);
                ((ArrayList) this.LIZ).add(hotspotCommentShareCellLogic);
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        String conversationId;
        if (!z) {
            SessionInfo sessionInfoLJJJJIZL = LJJJJIZL(HotspotCommentShareCellLogic.class);
            if (sessionInfoLJJJJIZL != null) {
                conversationId = sessionInfoLJJJJIZL.getConversationId();
            } else {
                conversationId = null;
            }
            if (!C558280LoF.LJFF(conversationId)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(contextLJIILLIIL, message, baseContent) { // from class: X.0MNg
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
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                HotspotCommentShareContent hotspotCommentShareContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ;
                String commentText = null;
                if ((baseContent2 instanceof HotspotCommentShareContent) && (hotspotCommentShareContent = (HotspotCommentShareContent) baseContent2) != null) {
                    commentText = hotspotCommentShareContent.getCommentText();
                }
                if (IMExtensionsKt.isNonNullOrEmpty(commentText)) {
                    Intrinsics.checkNotNull(commentText);
                    C205157159k.LIZ(commentText);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                HotspotCommentShareContent hotspotCommentShareContent;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context = v.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                BaseContent baseContent2 = this.LJIIIZ;
                String commentText = null;
                if ((baseContent2 instanceof HotspotCommentShareContent) && (hotspotCommentShareContent = (HotspotCommentShareContent) baseContent2) != null) {
                    commentText = hotspotCommentShareContent.getCommentText();
                }
                IMMsgTextViewKt.LIZ(context, commentText, "bpea-im_comment_share_message_long_click_copy");
            }

            {
                this.LJIIIZ = baseContent;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571640MNj(InjectionAware injectionAware, C571650MNk data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1721O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MNl
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return CommonExtKt.LJIL(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return CommonExtKt.LJIL(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return CommonExtKt.LJIL(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (super.LJFF() && CommonExtKt.LJIL(this.LIZIZ)) {
                    return true;
                }
                return false;
            }
        };
    }
}
