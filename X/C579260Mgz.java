package X;

import android.content.Context;
import android.view.View;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.bullet.BulletContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BlockStatusCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BlockStatusCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BlockStatusState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.InvalidCoverCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.InvalidCoverCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.InvalidCoverState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GetShopGuideInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenu;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579260Mgz extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1810O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1810O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0v0C
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                BulletCardCellLogic bulletCardCellLogic = new BulletCardCellLogic(this.LIZJ.f1810O);
                bulletCardCellLogic.setClass(BulletCardState.class, BulletCardCellUI.class);
                ((ArrayList) this.LIZ).add(bulletCardCellLogic);
                BlockStatusCellLogic blockStatusCellLogic = new BlockStatusCellLogic(this.LIZJ.f1810O);
                blockStatusCellLogic.setClass(BlockStatusState.class, BlockStatusCellUI.class);
                ((ArrayList) this.LIZ).add(blockStatusCellLogic);
                C581270MkE c581270MkEStyleConfigOverlay = this.LIZJ.r.styleConfigOverlay();
                if (c581270MkEStyleConfigOverlay == null || c581270MkEStyleConfigOverlay.LJ == null) {
                    ReplyEmojiCellLogic replyEmojiCellLogic = new ReplyEmojiCellLogic(this.LIZJ.f1810O);
                    replyEmojiCellLogic.setClass(ReplyEmojiState.class, ReplyEmojiCellUI.class);
                    ((ArrayList) this.LIZ).add(replyEmojiCellLogic);
                }
                InvalidCoverCellLogic invalidCoverCellLogic = new InvalidCoverCellLogic(this.LIZJ.f1810O);
                invalidCoverCellLogic.setClass(InvalidCoverState.class, InvalidCoverCellUI.class);
                ((ArrayList) this.LIZ).add(invalidCoverCellLogic);
                BackReplyCellLogic backReplyCellLogic = new BackReplyCellLogic(this.LIZJ.f1810O);
                backReplyCellLogic.setClass(BackReplyState.class, BackReplyCellUI.class);
                ((ArrayList) this.LIZ).add(backReplyCellLogic);
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uNr
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<BulletContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<BulletContainerUI>() { // from class: X.0uNs
                };
                abstractC1710600uVT.LIZ(BulletContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        Integer numValueOf;
        BaseContent baseContentLJJIJL = LJJIJL();
        if (baseContentLJJIJL != null) {
            numValueOf = Integer.valueOf(baseContentLJJIJL.getType());
        } else {
            numValueOf = null;
        }
        return MessageConfManager.LJIIJJI(110, numValueOf, MessageMenu.Like);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        ImBulletViewContent imBulletViewContent;
        BaseContent baseContentLJJIJL = LJJIJL();
        if (((baseContentLJJIJL instanceof ImBulletViewContent) && (imBulletViewContent = (ImBulletViewContent) baseContentLJJIJL) != null && Intrinsics.areEqual(imBulletViewContent.isSystemType(), Boolean.TRUE)) || C579270Mh0.LIZ()) {
            return false;
        }
        return z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C579260Mgz(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1810O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Boolean boolDisableReply = message.disableReply();
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(baseContent, this, boolDisableReply, contextLJIILLIIL, zLJJJJJL) { // from class: X.0Mh8
            public final /* synthetic */ BaseContent LJIIJ;
            public final /* synthetic */ C579260Mgz LJIIJJI;
            public final /* synthetic */ Boolean LJIIL;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                Integer numValueOf;
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Delete);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJ() {
                Integer numValueOf;
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.MultiChoose);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                Integer numValueOf;
                if (!this.LJIIJJI.LJJLIIIJ(this.LJIIIZ, this.LJIIJ) || !super.LIZIZ()) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                if (!MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Top)) {
                    return false;
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                Integer numValueOf;
                if (!this.LJIIJJI.LJJLIIIJ(this.LJIIIZ, this.LJIIJ) || !super.LJFF()) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                if (!MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Like)) {
                    return false;
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIIIZZ() {
                Integer numValueOf;
                if (!this.LJIIJJI.LJJLIIIJ(this.LJIIIZ, this.LJIIJ) || !super.LJIIIIZZ()) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                if (!MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Top)) {
                    return false;
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                Integer numValueOf;
                if (!this.LJIIJJI.LJJLIIIJ(this.LJIIIZ, this.LJIIJ)) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                return MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Share);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                Integer numValueOf;
                if (!this.LJIIIZ.isSelf()) {
                    int msgType = this.LJIIIZ.getMsgType();
                    BaseContent baseContent2 = this.LJIIJ;
                    if (baseContent2 != null) {
                        numValueOf = Integer.valueOf(baseContent2.getType());
                    } else {
                        numValueOf = null;
                    }
                    if (MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Report)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                Integer numValueOf;
                if (!this.LJIIJJI.LJJLIIIJ(this.LJIIIZ, this.LJIIJ) || !super.LJIL()) {
                    return false;
                }
                int msgType = this.LJIIIZ.getMsgType();
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                if (!MessageConfManager.LJIIJJI(msgType, numValueOf, MessageMenu.Recall)) {
                    return false;
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                Integer numValueOf;
                if (this.LJIIL.booleanValue() || !this.LJIIJJI.LJJLIIIJ(this.LJIIIZ, this.LJIIJ)) {
                    return false;
                }
                Integer numValueOf2 = null;
                if (ImRefMsgUIOptExp.LIZ()) {
                    for (MessageMenu messageMenu : CollectionsKt__CollectionsKt.listOf((Object[]) new MessageMenu[]{MessageMenu.Delete, MessageMenu.Like, MessageMenu.Recall, MessageMenu.Report, MessageMenu.Share, MessageMenu.MultiChoose})) {
                        int msgType = this.LJIIIZ.getMsgType();
                        BaseContent baseContent2 = this.LJIIJ;
                        if (baseContent2 != null) {
                            numValueOf = Integer.valueOf(baseContent2.getType());
                        } else {
                            numValueOf = null;
                        }
                        if (MessageConfManager.LJIIJJI(msgType, numValueOf, messageMenu)) {
                            return true;
                        }
                    }
                    return false;
                }
                int msgType2 = this.LJIIIZ.getMsgType();
                BaseContent baseContent3 = this.LJIIJ;
                if (baseContent3 != null) {
                    numValueOf2 = Integer.valueOf(baseContent3.getType());
                }
                return MessageConfManager.LJIIJJI(msgType2, numValueOf2, MessageMenu.Reply);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent, zLJJJJJL);
                this.LJIIJ = baseContent;
                this.LJIIJJI = this;
                this.LJIIL = boolDisableReply;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final ImBulletViewContent imBulletViewContent = (ImBulletViewContent) GsonUtil.LJII(ImBulletViewContent.class, message.getContent());
        return new DefaultLongClickHandler(message, contextLJIILLIIL, imBulletViewContent) { // from class: X.0MX4
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(View v) {
                ImBulletViewContent imBulletViewContent2;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContentLJJIJL = this.LJJIJL();
                if ((baseContentLJJIJL instanceof ImBulletViewContent) && (imBulletViewContent2 = (ImBulletViewContent) baseContentLJJIJL) != null) {
                    imBulletViewContent2.requestShopGuideId(new InterfaceC1745800vQF() { // from class: X.0MX0
                        @Override // X.InterfaceC1745800vQF
                        public final void LIZ(GetShopGuideInfoResponse getShopGuideInfoResponse, Integer num, Throwable th) {
                            String message2;
                            if (getShopGuideInfoResponse == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("shopGuideInfoResponse is null!statusCode:");
                                sb.append(num);
                                sb.append(", throwable: ");
                                if (th != null) {
                                    message2 = th.getMessage();
                                } else {
                                    message2 = null;
                                }
                                sb.append(message2);
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                return;
                            }
                            if (!Intrinsics.areEqual(getShopGuideInfoResponse.isShopGuide(), Boolean.TRUE)) {
                                return;
                            }
                            C1745020vOz.LJIIIIZZ(ApplicationUtil.INSTANCE.getApplication(), "你是导购员，分享将被记录", 0, 12);
                        }
                    });
                }
                super.LJIIJ(v);
            }
        };
    }

    public final boolean LJJLIIIJ(Message message, BaseContent baseContent) {
        ImBulletViewContent imBulletViewContent;
        String itemId;
        if (baseContent instanceof ImBulletViewContent) {
            imBulletViewContent = (ImBulletViewContent) baseContent;
        } else {
            imBulletViewContent = null;
        }
        if (imBulletViewContent == null || (itemId = imBulletViewContent.getItemId()) == null || itemId.length() == 0 || !ArraysKt___ArraysKt.contains(C010T.LIZ(), imBulletViewContent.getType()) || C1732790v5G.LJIIIIZZ(message)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJJI(Message message, boolean z) {
        int iIntValue;
        int iLJJIZ;
        int iLJJLIIIIJ;
        Integer num;
        if (message != null) {
            if (LJJJJLL(message, z)) {
                return LJJIZ(1);
            }
            if (message.getContentObj() != null && (message.getContentObj() instanceof OfficialIdentityInfoContent)) {
                iLJJIZ = LJJIZ(3);
            } else {
                iLJJIZ = LJJIZ(7);
            }
            iLJJLIIIIJ = LJJLIIIIJ();
        } else {
            int iLJJIZ2 = LJJIZ(8);
            ChatListStillServiceLogic chatListStillServiceLogicLJJIJIIJIL = LJJIJIIJIL();
            if (chatListStillServiceLogicLJJIJIIJIL != null && (num = chatListStillServiceLogicLJJIJIIJIL.d) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            iLJJIZ = iLJJIZ2 + iIntValue;
            iLJJLIIIIJ = LJJLIIIIJ();
        }
        return iLJJIZ - iLJJLIIIIJ;
    }
}
