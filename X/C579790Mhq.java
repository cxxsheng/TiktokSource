package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.DspMusicContainerUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicCoverCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicCoverCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicCoverCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicDetailInfoCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicDetailInfoCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicDetailInfoCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicInvaildCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicInvaildCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicInvaildCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicPlayStatusCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicPlayStatusCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicPlayStatusState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579790Mhq extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1812O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1812O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0Mhr
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                MusicInvaildCellLogic musicInvaildCellLogic = new MusicInvaildCellLogic(this.LIZJ.f1812O);
                musicInvaildCellLogic.setClass(MusicInvaildCellState.class, MusicInvaildCellUI.class);
                ((ArrayList) this.LIZ).add(musicInvaildCellLogic);
                MusicCoverCellLogic musicCoverCellLogic = new MusicCoverCellLogic(this.LIZJ.f1812O);
                musicCoverCellLogic.setClass(MusicCoverCellState.class, MusicCoverCellUI.class);
                ((ArrayList) this.LIZ).add(musicCoverCellLogic);
                MusicDetailInfoCellLogic musicDetailInfoCellLogic = new MusicDetailInfoCellLogic(this.LIZJ.f1812O);
                musicDetailInfoCellLogic.setClass(MusicDetailInfoCellState.class, MusicDetailInfoCellUI.class);
                ((ArrayList) this.LIZ).add(musicDetailInfoCellLogic);
                MusicPlayStatusCellLogic musicPlayStatusCellLogic = new MusicPlayStatusCellLogic(this.LIZJ.f1812O);
                musicPlayStatusCellLogic.setClass(MusicPlayStatusState.class, MusicPlayStatusCellUI.class);
                ((ArrayList) this.LIZ).add(musicPlayStatusCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uO9
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<DspMusicContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<DspMusicContainerUI>() { // from class: X.0uOA
                };
                abstractC1710600uVT.LIZ(DspMusicContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C579790Mhq(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1812O = new C1704980uMP<>(injectionAware, data, this);
    }

    public static boolean LJJLIIIJ(Message message, BaseContent baseContent) {
        DspMusicContent dspMusicContent;
        if ((baseContent instanceof DspMusicContent) && (dspMusicContent = (DspMusicContent) baseContent) != null) {
            Lazy<Boolean> lazy = DspMusicStateManager.LJ;
            return !C579910Mi2.LJ(message, dspMusicContent);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(baseContent, this, contextLJIILLIIL, zLJJJJJL) { // from class: X.0Mhp
            public final /* synthetic */ BaseContent LJIIJ;
            public final /* synthetic */ C579790Mhq LJIIJJI;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (ImRefMsgUIOptExp.LIZ()) {
                    return true;
                }
                return this instanceof C0MFT;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                C579790Mhq c579790Mhq = this.LJIIJJI;
                BaseContent baseContent2 = this.LJIIJ;
                Message message2 = this.LJIIIZ;
                c579790Mhq.getClass();
                if (!C579790Mhq.LJJLIIIJ(message2, baseContent2) && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                C579790Mhq c579790Mhq = this.LJIIJJI;
                BaseContent baseContent2 = this.LJIIJ;
                Message message2 = this.LJIIIZ;
                c579790Mhq.getClass();
                if (!C579790Mhq.LJJLIIIJ(message2, baseContent2) && (!(this instanceof C570260MIb))) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                C579790Mhq c579790Mhq = this.LJIIJJI;
                BaseContent baseContent2 = this.LJIIJ;
                Message message2 = this.LJIIIZ;
                c579790Mhq.getClass();
                if (!C579790Mhq.LJJLIIIJ(message2, baseContent2) && super.LJIL()) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent, zLJJJJJL);
                this.LJIIJ = baseContent;
                this.LJIIJJI = this;
            }
        };
    }
}
