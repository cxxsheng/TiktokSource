package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendStateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.storyvideo.StoryVideoContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.MessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.MessageTipsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.MessageTipsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.SharedAlbumLabelCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.SharedAlbumLabelCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.SharedAlbumLabelState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoShootCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoShootCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoShootState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoWaitDuetCellUi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoWaitDuetLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoWaitDuetState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.changevideo.storychangevideo.StoryVideoReadSendStatusCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.changevideo.storychangevideo.StoryVideoReadSendStatusCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0MZ0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZ0 extends CellInteract {
    public static final /* synthetic */ KProperty<Object>[] Q;

    /* renamed from: O, reason: collision with root package name */
    public final ReadOnlyProperty f1796O;
    public final C1704980uMP<C0MXR<? extends BaseContent>> P;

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
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MZ1
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                MessageTipsCellLogic messageTipsCellLogic = new MessageTipsCellLogic(this.LIZJ.P);
                messageTipsCellLogic.setClass(MessageTipsState.class, MessageTipsCellUI.class);
                ((ArrayList) this.LIZ).add(messageTipsCellLogic);
                StoryVideoCoverCellLogic storyVideoCoverCellLogic = new StoryVideoCoverCellLogic(this.LIZJ.P);
                storyVideoCoverCellLogic.setClass(StoryVideoCoverState.class, StoryVideoCoverCellUI.class);
                ((ArrayList) this.LIZ).add(storyVideoCoverCellLogic);
                SharedAlbumLabelCellLogic sharedAlbumLabelCellLogic = new SharedAlbumLabelCellLogic(this.LIZJ.P);
                sharedAlbumLabelCellLogic.setClass(SharedAlbumLabelState.class, SharedAlbumLabelCellUI.class);
                ((ArrayList) this.LIZ).add(sharedAlbumLabelCellLogic);
                StoryVideoShootCellLogic storyVideoShootCellLogic = new StoryVideoShootCellLogic(this.LIZJ.P);
                storyVideoShootCellLogic.setClass(StoryVideoShootState.class, StoryVideoShootCellUI.class);
                ((ArrayList) this.LIZ).add(storyVideoShootCellLogic);
                StoryVideoWaitDuetLogic storyVideoWaitDuetLogic = new StoryVideoWaitDuetLogic(this.LIZJ.P);
                storyVideoWaitDuetLogic.setClass(StoryVideoWaitDuetState.class, StoryVideoWaitDuetCellUi.class);
                ((ArrayList) this.LIZ).add(storyVideoWaitDuetLogic);
                BackReplyCellLogic backReplyCellLogic = new BackReplyCellLogic(this.LIZJ.P);
                backReplyCellLogic.setClass(BackReplyState.class, BackReplyCellUI.class);
                ((ArrayList) this.LIZ).add(backReplyCellLogic);
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
                if (!C581030Mjq.LIZ(this.LIZJ.P.LIZIZ.LIZ)) {
                    StoryVideoReadSendStatusCellLogic storyVideoReadSendStatusCellLogic = new StoryVideoReadSendStatusCellLogic(this.LIZJ.P);
                    storyVideoReadSendStatusCellLogic.setClass(SendState.class, StoryVideoReadSendStatusCellUI.class);
                    ((ArrayList) this.LIZ).add(storyVideoReadSendStatusCellLogic);
                    ((ArrayList) this.LIZIZ).add(SendStateCellLogic.class);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uO5
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<StoryVideoContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<StoryVideoContainerUI>() { // from class: X.0uO6
                };
                abstractC1710600uVT.LIZ(StoryVideoContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0MZ0.class, "absSingleServiceCombineLogic", "getAbsSingleServiceCombineLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/AbsSingleServiceCombineLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        Q = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        if (super.LJJIIJ() && !C1729600v07.LJJIIZI(LJJIL(), LJJIJL())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MZ0(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1796O = this.a.LJI(this, AbsSingleServiceCombineLogic.class, null);
        this.P = new C1704980uMP<>(injectionAware, data, this);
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
        return new C575070MaE(baseContent, z, this, contextLJIILLIIL, zLJJJJJL) { // from class: X.0MYz
            public final /* synthetic */ boolean LJIIJ;
            public final /* synthetic */ C0MZ0 LJIIJJI;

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
            public final boolean LJIIL() {
                if (this.LJIIJ && this.LJIIIZ.getMsgStatus() != 3) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                if (!this.LJIIJ) {
                    return false;
                }
                C0MZ0 c0mz0 = this.LJIIJJI;
                AbsSingleServiceCombineLogic absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) c0mz0.f1796O.getValue(c0mz0, C0MZ0.Q[0]);
                if (absSingleServiceCombineLogic == null || !Intrinsics.areEqual(absSingleServiceCombineLogic.shouldMenuShowReport(this.LIZ, this.LIZLLL), Boolean.TRUE)) {
                    return false;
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
