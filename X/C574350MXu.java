package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharestickersimple.ShareStickerSimpleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharestickersimple.ShareStickerSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharestickersimple.ShareStickerSimpleState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574350MXu extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C574340MXt> f1791O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C574340MXt> LJIJ() {
        return this.f1791O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MXv
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareStickerSimpleCellLogic shareStickerSimpleCellLogic = new ShareStickerSimpleCellLogic(this.LIZJ.f1791O);
                shareStickerSimpleCellLogic.setClass(ShareStickerSimpleState.class, ShareStickerSimpleCellUI.class);
                ((ArrayList) this.LIZ).add(shareStickerSimpleCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574350MXu(InjectionAware injectionAware, C574340MXt data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1791O = new C1704980uMP<>(injectionAware, data, this);
    }
}
