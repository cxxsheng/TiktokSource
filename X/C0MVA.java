package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodsshop.ShareGoodsShopCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodsshop.ShareGoodsShopCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodsshop.ShareGoodsShopState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MVA extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MV9> f1767O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MV9> LJIJ() {
        return this.f1767O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MVB
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareGoodsShopCellLogic shareGoodsShopCellLogic = new ShareGoodsShopCellLogic(this.LIZJ.f1767O);
                shareGoodsShopCellLogic.setClass(ShareGoodsShopState.class, ShareGoodsShopCellUI.class);
                ((ArrayList) this.LIZ).add(shareGoodsShopCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MVA(InjectionAware injectionAware, C0MV9 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1767O = new C1704980uMP<>(injectionAware, data, this);
    }
}
