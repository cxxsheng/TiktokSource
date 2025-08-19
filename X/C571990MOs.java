package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare.ChapterShareState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571990MOs extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1728O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1728O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MOt
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ChapterShareCellLogic chapterShareCellLogic = new ChapterShareCellLogic(this.LIZJ.f1728O);
                chapterShareCellLogic.setClass(ChapterShareState.class, ChapterShareCellUI.class);
                ((ArrayList) this.LIZ).add(chapterShareCellLogic);
                ((ArrayList) this.LIZIZ).add(WallpaperMaskCellLogic.class);
                BgContentCellLogic bgContentCellLogic = new BgContentCellLogic(this.LIZJ.f1728O);
                bgContentCellLogic.setClass(BGCellState.class, BgContentCellUI.class);
                ((ArrayList) this.LIZ).add(bgContentCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return C0MNZ.LIZ(LJJIL());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(contextLJIILLIIL, message, baseContent) { // from class: X.0MOy
            public final /* synthetic */ BaseContent LJIIIZ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                ChapterShareContent chapterShareContent;
                ChapterInfo chapterInfo;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ;
                String desc = null;
                if ((baseContent2 instanceof ChapterShareContent) && (chapterShareContent = (ChapterShareContent) baseContent2) != null && (chapterInfo = chapterShareContent.getChapterInfo()) != null) {
                    desc = chapterInfo.getDesc();
                }
                if (IMExtensionsKt.isNonNullOrEmpty(desc)) {
                    Intrinsics.checkNotNull(desc);
                    C205157159k.LIZ(desc);
                }
            }

            {
                this.LJIIIZ = baseContent;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571990MOs(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1728O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MOu
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return C0MNZ.LIZ(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return C0MNZ.LIZ(this.LIZIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (super.LJFF() && C0MNZ.LIZ(this.LIZIZ)) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean x0() {
                if (CommonExtKt.LJIJJLI(this.LIZIZ) && C0MNZ.LIZ(this.LIZIZ)) {
                    return true;
                }
                return false;
            }
        };
    }
}
