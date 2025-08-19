package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecardfixedheight.EnterpriseCardFixedHeightCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecardfixedheight.EnterpriseCardFixedHeightCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecardfixedheight.EnterpriseCardFixedHeightState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704300uLJ extends C1704080uKx {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1704310uLK> f3680O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1704310uLK> LJIJ() {
        return this.f3680O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uLI
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EnterpriseCardFixedHeightCellLogic enterpriseCardFixedHeightCellLogic = new EnterpriseCardFixedHeightCellLogic(this.LIZJ.f3680O);
                enterpriseCardFixedHeightCellLogic.setClass(EnterpriseCardFixedHeightState.class, EnterpriseCardFixedHeightCellUI.class);
                ((ArrayList) this.LIZ).add(enterpriseCardFixedHeightCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704300uLJ(InjectionAware injectionAware, C1704310uLK data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3680O = new C1704980uMP<>(injectionAware, data, this);
    }
}
