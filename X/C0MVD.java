package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodswindow.ShareGoodsWindowCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodswindow.ShareGoodsWindowCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodswindow.ShareGoodsWindowState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVD, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MVD extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MVC> f1768O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MVC> LJIJ() {
        return this.f1768O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MVE
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareGoodsWindowCellLogic shareGoodsWindowCellLogic = new ShareGoodsWindowCellLogic(this.LIZJ.f1768O);
                shareGoodsWindowCellLogic.setClass(ShareGoodsWindowState.class, ShareGoodsWindowCellUI.class);
                ((ArrayList) this.LIZ).add(shareGoodsWindowCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MVD(InjectionAware injectionAware, C0MVC data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1768O = new C1704980uMP<>(injectionAware, data, this);
    }
}
