package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseproductlist.EnterpriseProductListCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseproductlist.EnterpriseProductListCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseproductlist.EnterpriseProductListState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704240uLD extends C1704080uKx {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1704260uLF> f3679O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1704260uLF> LJIJ() {
        return this.f3679O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uLC
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EnterpriseProductListCellLogic enterpriseProductListCellLogic = new EnterpriseProductListCellLogic(this.LIZJ.f3679O);
                enterpriseProductListCellLogic.setClass(EnterpriseProductListState.class, EnterpriseProductListCellUI.class);
                ((ArrayList) this.LIZ).add(enterpriseProductListCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704240uLD(InjectionAware injectionAware, C1704260uLF data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3679O = new C1704980uMP<>(injectionAware, data, this);
    }
}
