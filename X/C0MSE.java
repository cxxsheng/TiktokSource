package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendStateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPMessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPicReadSendStatusCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPicReadSendStatusCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyState;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMExcMediaShareExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MSE, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MSE extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MS5> f1735O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MS5> LJIJ() {
        return this.f1735O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MSi
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                StoryGroupPFPCellLogic storyGroupPFPCellLogic = new StoryGroupPFPCellLogic(this.LIZJ.f1735O);
                storyGroupPFPCellLogic.setClass(StoryGroupPFPState.class, StoryGroupPFPCellUI.class);
                ((ArrayList) this.LIZ).add(storyGroupPFPCellLogic);
                BackReplyCellLogic backReplyCellLogic = new BackReplyCellLogic(this.LIZJ.f1735O);
                backReplyCellLogic.setClass(BackReplyState.class, BackReplyCellUI.class);
                ((ArrayList) this.LIZ).add(backReplyCellLogic);
                StoryGroupPFPMessageTipsCellLogic storyGroupPFPMessageTipsCellLogic = new StoryGroupPFPMessageTipsCellLogic(this.LIZJ.f1735O);
                storyGroupPFPMessageTipsCellLogic.setClass(PFPMessageTipsState.class, PFPMessageTipsCellUI.class);
                ((ArrayList) this.LIZ).add(storyGroupPFPMessageTipsCellLogic);
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
                if (!C581030Mjq.LIZ(this.LIZJ.f1735O.LIZIZ.LIZ)) {
                    StoryPicReadSendStatusCellLogic storyPicReadSendStatusCellLogic = new StoryPicReadSendStatusCellLogic(this.LIZJ.f1735O);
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
    public C0MSE(InjectionAware injectionAware, C0MS5 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1735O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        final boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!CommonExtKt.LJJJLL(message)) {
            Object obj = C581660Mkr.LIZ;
            z = true;
        } else {
            z = false;
        }
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(baseContent, z, this, contextLJIILLIIL, zLJJJJJL) { // from class: X.0MSV
            public final /* synthetic */ BaseContent LJIIJ;
            public final /* synthetic */ boolean LJIIJJI;
            public final /* synthetic */ C0MSE LJIIL;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return this.LJIIJJI;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIJJI;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (this.LJIIIZ.isSelf() && this.LJIIJJI) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                StoryPictureContent storyPictureContent;
                if (IMExcMediaShareExp.LIZ() && this.LJIIIZ.isSelf()) {
                    if (ABIMExchangeLocationSetting.LIZ()) {
                        C0MSE c0mse = this.LJIIL;
                        BaseContent baseContent2 = this.LJIIJ;
                        if (baseContent2 instanceof ExchangePictureContent) {
                            storyPictureContent = (StoryPictureContent) baseContent2;
                        } else {
                            storyPictureContent = null;
                        }
                        c0mse.getClass();
                        if (storyPictureContent == null || !storyPictureContent.isExchangeLocation()) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJI() {
                StoryPictureContent storyPictureContent;
                if (CommonExtKt.LJIILIIL(this.LJIIIZ) && this.LJIIJJI) {
                    if (ABIMExchangeLocationSetting.LIZ()) {
                        C0MSE c0mse = this.LJIIL;
                        BaseContent baseContent2 = this.LJIIJ;
                        if (baseContent2 instanceof ExchangePictureContent) {
                            storyPictureContent = (StoryPictureContent) baseContent2;
                        } else {
                            storyPictureContent = null;
                        }
                        c0mse.getClass();
                        if (storyPictureContent == null || !storyPictureContent.isExchangeLocation()) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent, zLJJJJJL);
                this.LJIIJ = baseContent;
                this.LJIIJJI = z;
                this.LJIIL = this;
            }
        };
    }
}
