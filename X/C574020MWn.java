package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.gif.GifContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.AudioEmojiCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.AudioEmojiCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.AudioEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.EmojiReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.EmojiReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.EmojiReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.LottieAnimCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.LottieAnimCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.LottieAnimState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.PkState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.XEmojiGuideCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.XEmojiGuideCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.XEmojiGuideState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect.CollectCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect.CollectCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect.CollectState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.GeneralReplyEmojiCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.GeneralReplyEmojiCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.GeneralReplyEmojiState;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent;
import com.ss.android.ugc.aweme.im.service.sub.emoji.IXEmojiBiz$LongClickOption;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C574020MWn extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1783O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1783O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uN4
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                C581500Mkb c581500Mkb;
                GifCellLogic gifCellLogic = new GifCellLogic(this.LIZJ.f1783O);
                gifCellLogic.setClass(GifState.class, GifCellUI.class);
                ((ArrayList) this.LIZ).add(gifCellLogic);
                LottieAnimCellLogic lottieAnimCellLogic = new LottieAnimCellLogic(this.LIZJ.f1783O);
                lottieAnimCellLogic.setClass(LottieAnimState.class, LottieAnimCellUI.class);
                ((ArrayList) this.LIZ).add(lottieAnimCellLogic);
                XEmojiGuideCellLogic xEmojiGuideCellLogic = new XEmojiGuideCellLogic(this.LIZJ.f1783O);
                xEmojiGuideCellLogic.setClass(XEmojiGuideState.class, XEmojiGuideCellUI.class);
                ((ArrayList) this.LIZ).add(xEmojiGuideCellLogic);
                C581270MkE c581270MkEStyleConfigOverlay = this.LIZJ.styleConfigOverlay();
                if (c581270MkEStyleConfigOverlay != null) {
                    c581500Mkb = c581270MkEStyleConfigOverlay.LIZLLL;
                } else {
                    c581500Mkb = null;
                }
                if (c581500Mkb == null) {
                    if (!ABIMDisableActionExp.LIZ() || !ImBanInfoManager.LIZIZ()) {
                        PkCellLogic pkCellLogic = new PkCellLogic(this.LIZJ.f1783O);
                        pkCellLogic.setClass(PkState.class, PkCellUI.class);
                        ((ArrayList) this.LIZ).add(pkCellLogic);
                    }
                    if (c581500Mkb == null) {
                        EmojiReplyCellLogic emojiReplyCellLogic = new EmojiReplyCellLogic(this.LIZJ.f1783O);
                        emojiReplyCellLogic.setClass(EmojiReplyState.class, EmojiReplyCellUI.class);
                        ((ArrayList) this.LIZ).add(emojiReplyCellLogic);
                        if (c581500Mkb == null) {
                            AudioEmojiCellLogic audioEmojiCellLogic = new AudioEmojiCellLogic(this.LIZJ.f1783O);
                            audioEmojiCellLogic.setClass(AudioEmojiState.class, AudioEmojiCellUI.class);
                            ((ArrayList) this.LIZ).add(audioEmojiCellLogic);
                        }
                    }
                }
                CollectCellLogic collectCellLogic = new CollectCellLogic(this.LIZJ.f1783O);
                collectCellLogic.setClass(CollectState.class, CollectCellUI.class);
                ((ArrayList) this.LIZ).add(collectCellLogic);
                if (C1705320uMx.LIZIZ) {
                    GeneralReplyEmojiCellLogic generalReplyEmojiCellLogic = new GeneralReplyEmojiCellLogic(this.LIZJ.f1783O);
                    generalReplyEmojiCellLogic.setClass(GeneralReplyEmojiState.class, GeneralReplyEmojiCellUI.class);
                    ((ArrayList) this.LIZ).add(generalReplyEmojiCellLogic);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uNt
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<GifContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<GifContainerUI>() { // from class: X.0uNu
                };
                abstractC1710600uVT.LIZ(GifContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574020MWn(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1783O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0v2V
            public final /* synthetic */ Message LJIIIZ;
            public final /* synthetic */ BaseContent LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJI() {
                return C1731120v2Z.LIZ(this.LJIIIZ, this.LJIIJ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                if (C1729600v07.LJJI(this.LJIIIZ) && !this.LJIIIZ.isSuccessOrNormal()) {
                    return false;
                }
                return super.LIZIZ();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZJ() {
                BaseContent baseContent2 = this.LJIIJ;
                if ((baseContent2 instanceof EmojiContent) && baseContent2.getType() == 508 && ((EmojiContent) this.LJIIJ).getPackageId() > 0) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIIIZZ() {
                if (C1729600v07.LJJI(this.LJIIIZ) && !this.LJIIIZ.isSuccessOrNormal()) {
                    return false;
                }
                return super.LJIIIIZZ();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (C1729600v07.LJJI(this.LJIIIZ)) {
                    return this.LJIIIZ.isSuccessOrNormal();
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                BaseContent baseContent2;
                BaseContent baseContent3;
                if ((this.LJIIIZ.getMsgType() != 5 || (baseContent3 = this.LJIIJ) == null || baseContent3.getType() != 504) && (this.LJIIIZ.getMsgType() != 5 || !CommonExtKt.LJJIIJZLJL(this.LIZIZ))) {
                    if (this.LIZIZ.getMsgType() == 51) {
                        BaseContent baseContent4 = this.LJIIJ;
                        if ((baseContent4 instanceof StickerEmojiContent) && baseContent4.getType() == 5101) {
                            Lazy lazy = XEmojiBiz.LIZ;
                            return XEmojiBiz.LIZIZ(IXEmojiBiz$LongClickOption.FORWAD);
                        }
                    }
                    if (C1729600v07.LJJI(this.LJIIIZ)) {
                        return this.LJIIIZ.isSuccessOrNormal();
                    }
                    if (this.LJIIIZ.getMsgType() != 5 || (baseContent2 = this.LJIIJ) == null || baseContent2.getType() != 515) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJI() {
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null && baseContent2.getType() == 501) {
                    return true;
                }
                BaseContent baseContent3 = this.LJIIJ;
                if (baseContent3 != null && baseContent3.getType() == 508) {
                    return true;
                }
                BaseContent baseContent4 = this.LJIIJ;
                if (baseContent4 != null && baseContent4.getType() == 516) {
                    return true;
                }
                BaseContent baseContent5 = this.LJIIJ;
                if (baseContent5 != null && baseContent5.getType() == 510) {
                    return true;
                }
                if (C1709040uSx.LJIILL(this.LJIIIZ)) {
                    BaseContent baseContent6 = this.LJIIJ;
                    if (baseContent6 != null && baseContent6.getType() == 517) {
                        return true;
                    }
                    BaseContent baseContent7 = this.LJIIJ;
                    if (baseContent7 != null && baseContent7.getType() == 520) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            {
                this.LJIIIZ = message;
                this.LJIIJ = baseContent;
            }
        };
    }
}
