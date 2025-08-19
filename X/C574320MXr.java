package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharesticker.ShareStickerCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharesticker.ShareStickerCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharesticker.ShareStickerState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574320MXr extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C574330MXs> f1790O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C574330MXs> LJIJ() {
        return this.f1790O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MXq
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareStickerCellLogic shareStickerCellLogic = new ShareStickerCellLogic(this.LIZJ.f1790O);
                shareStickerCellLogic.setClass(ShareStickerState.class, ShareStickerCellUI.class);
                ((ArrayList) this.LIZ).add(shareStickerCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574320MXr(InjectionAware injectionAware, C574330MXs data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1790O = new C1704980uMP<>(injectionAware, data, this);
    }
}
