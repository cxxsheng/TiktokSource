package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendStateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPicReadSendStatusCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPicReadSendStatusCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AdvTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AdvTipsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AdvTipsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKR, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MKR extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1691O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1691O;
    }

    public AbstractC1705740uNd LJJLIIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MKQ
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                StoryPictureCellLogic storyPictureCellLogic = new StoryPictureCellLogic(this.LIZJ.f1691O);
                storyPictureCellLogic.setClass(StoryPictureState.class, StoryPictureCellUI.class);
                ((ArrayList) this.LIZ).add(storyPictureCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(LJJLIIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MSl
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                AdvTipsCellLogic advTipsCellLogic = new AdvTipsCellLogic(this.LIZJ.f1691O);
                advTipsCellLogic.setClass(AdvTipsState.class, AdvTipsCellUI.class);
                ((ArrayList) this.LIZ).add(advTipsCellLogic);
                BackReplyCellLogic backReplyCellLogic = new BackReplyCellLogic(this.LIZJ.f1691O);
                backReplyCellLogic.setClass(BackReplyState.class, BackReplyCellUI.class);
                ((ArrayList) this.LIZ).add(backReplyCellLogic);
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
                if (!C581030Mjq.LIZ(this.LIZJ.f1691O.LIZIZ.LIZ)) {
                    StoryPicReadSendStatusCellLogic storyPicReadSendStatusCellLogic = new StoryPicReadSendStatusCellLogic(this.LIZJ.f1691O);
                    storyPicReadSendStatusCellLogic.setClass(SendState.class, StoryPicReadSendStatusCellUI.class);
                    ((ArrayList) this.LIZ).add(storyPicReadSendStatusCellLogic);
                    ((ArrayList) this.LIZIZ).add(SendStateCellLogic.class);
                }
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(baseContent, this, contextLJIILLIIL) { // from class: X.0MKT
            public final /* synthetic */ BaseContent LJIIJ;
            public final /* synthetic */ C0MKR LJIIJJI;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIIIZZ(View v) {
                StoryPictureContent storyPictureContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIJ;
                if ((baseContent2 instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent2) != null) {
                    storyPictureContent.getPicturePath(this.LJIIIZ);
                }
                Activity activityLJIJI = IMExtKt.LJIJI(this.LIZ);
                if (activityLJIJI != null) {
                    PlatformAbility.LIZIZ.getAvTools().LJIJJ(activityLJIJI, this.LJIIJJI.LJJIL(), this.LJIIJ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent);
                this.LJIIJ = baseContent;
                this.LJIIJJI = this;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKR(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1691O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean z = true;
        if (!C574620MYv.LIZJ(message, true) || CommonExtKt.LJJJLL(message) || !C580980Mjl.LIZ(LJJIL(), baseContent)) {
            z = false;
        }
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(baseContent, z, this, contextLJIILLIIL, zLJJJJJL) { // from class: X.0MSv
            public final /* synthetic */ boolean LJIIJ;
            public final /* synthetic */ C0MKR LJIIJJI;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIJ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJ() {
                if (this.LJIIJ) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (this.LJIIJ && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (this.LJIIJ && super.LJIL()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJIFFI() {
                if (this.LJIIJ && MessageExtKt.LJIIJ(this.LJIIIZ)) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (this.LJIIJ && this.LJIIIZ.getMsgStatus() != 3) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
                if (!this.LJIIJ || (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(this.LIZ, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) == null || !Intrinsics.areEqual(absSingleServiceCombineLogic.shouldMenuShowReport(this.LIZ, this.LJIIJJI.LIZIZ()), Boolean.TRUE)) {
                    return false;
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJI() {
                if (!this.LJIIJ) {
                    return false;
                }
                C0MKR c0mkr = this.LJIIJJI;
                Message message2 = this.LJIIIZ;
                c0mkr.getClass();
                if (message2.getMsgType() != 27) {
                    return false;
                }
                if (message2.getConversationType() == IMEnum.ConversationType.GROUP_CHAT || message2.getConversationType() == IMEnum.ConversationType.THREAD_CHAT) {
                    EmojiServiceProxy.get().LJIILLIIL();
                    if (C1741480vJH.LIZ.LJIILL()) {
                        return false;
                    }
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent, zLJJJJJL);
                this.LJIIJ = z;
                this.LJIIJJI = this;
            }
        };
    }
}
