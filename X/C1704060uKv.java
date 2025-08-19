package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecard.EnterpriseCardCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecard.EnterpriseCardCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecard.EnterpriseCardState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704060uKv extends C1704080uKx {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1704050uKu> f3675O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1704050uKu> LJIJ() {
        return this.f3675O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uKw
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EnterpriseCardCellLogic enterpriseCardCellLogic = new EnterpriseCardCellLogic(this.LIZJ.f3675O);
                enterpriseCardCellLogic.setClass(EnterpriseCardState.class, EnterpriseCardCellUI.class);
                ((ArrayList) this.LIZ).add(enterpriseCardCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704060uKv(InjectionAware injectionAware, C1704050uKu data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3675O = new C1704980uMP<>(injectionAware, data, this);
    }
}
