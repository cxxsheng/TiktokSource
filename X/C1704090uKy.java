package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseconnection.EnterpriseConnectionCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseconnection.EnterpriseConnectionCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseconnection.EnterpriseConnectionState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704090uKy extends C1704080uKx {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1704040uKt> f3676O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1704040uKt> LJIJ() {
        return this.f3676O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0uKz
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EnterpriseConnectionCellLogic enterpriseConnectionCellLogic = new EnterpriseConnectionCellLogic(this.LIZJ.f3676O);
                enterpriseConnectionCellLogic.setClass(EnterpriseConnectionState.class, EnterpriseConnectionCellUI.class);
                ((ArrayList) this.LIZ).add(enterpriseConnectionCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704090uKy(InjectionAware injectionAware, C1704040uKt data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3676O = new C1704980uMP<>(injectionAware, data, this);
    }
}
