package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendStateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo.StoryGroupPFPVideoCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo.StoryGroupPFPVideoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo.StoryGroupPFPVideoMessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo.StoryGroupPFPVideoState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPicReadSendStatusCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPicReadSendStatusCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyState;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMExcMediaShareExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572950MSk extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573000MSp> f1738O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573000MSp> LJIJ() {
        return this.f1738O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MSj
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                StoryGroupPFPVideoCellLogic storyGroupPFPVideoCellLogic = new StoryGroupPFPVideoCellLogic(this.LIZJ.f1738O);
                storyGroupPFPVideoCellLogic.setClass(StoryGroupPFPVideoState.class, StoryGroupPFPVideoCellUI.class);
                ((ArrayList) this.LIZ).add(storyGroupPFPVideoCellLogic);
                BackReplyCellLogic backReplyCellLogic = new BackReplyCellLogic(this.LIZJ.f1738O);
                backReplyCellLogic.setClass(BackReplyState.class, BackReplyCellUI.class);
                ((ArrayList) this.LIZ).add(backReplyCellLogic);
                StoryGroupPFPVideoMessageTipsCellLogic storyGroupPFPVideoMessageTipsCellLogic = new StoryGroupPFPVideoMessageTipsCellLogic(this.LIZJ.f1738O);
                storyGroupPFPVideoMessageTipsCellLogic.setClass(PFPMessageTipsState.class, PFPMessageTipsCellUI.class);
                ((ArrayList) this.LIZ).add(storyGroupPFPVideoMessageTipsCellLogic);
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
                if (!C581030Mjq.LIZ(this.LIZJ.f1738O.LIZIZ.LIZ)) {
                    StoryPicReadSendStatusCellLogic storyPicReadSendStatusCellLogic = new StoryPicReadSendStatusCellLogic(this.LIZJ.f1738O);
                    storyPicReadSendStatusCellLogic.setClass(SendState.class, StoryPicReadSendStatusCellUI.class);
                    ((ArrayList) this.LIZ).add(storyPicReadSendStatusCellLogic);
                    ((ArrayList) this.LIZIZ).add(SendStateCellLogic.class);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return !C539450Kyy.LIZJ(LJJIL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C572950MSk(InjectionAware injectionAware, C573000MSp data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1738O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean z = !CommonExtKt.LJJJLL(message);
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(baseContent, z, contextLJIILLIIL, zLJJJJJL) { // from class: X.0MSu
            public final /* synthetic */ boolean LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return this.LJIIJ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIJ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (this.LJIIIZ.isSelf() && this.LJIIJ) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJI() {
                if (CommonExtKt.LJIILIIL(this.LJIIIZ) && this.LJIIJ) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (IMExcMediaShareExp.LIZ() && this.LJIIIZ.isSelf()) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent, zLJJJJJL);
                this.LJIIJ = z;
            }
        };
    }
}
