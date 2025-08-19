package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecustominformationinput.EnterpriseCustomInformationInputCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecustominformationinput.EnterpriseCustomInformationInputCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecustominformationinput.EnterpriseCustomInformationInputState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704540uLh extends C1704480uLb {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1704680uLv> f3683O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1704680uLv> LJIJ() {
        return this.f3683O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uLg
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EnterpriseCustomInformationInputCellLogic enterpriseCustomInformationInputCellLogic = new EnterpriseCustomInformationInputCellLogic(this.LIZJ.f3683O);
                enterpriseCustomInformationInputCellLogic.setClass(EnterpriseCustomInformationInputState.class, EnterpriseCustomInformationInputCellUI.class);
                ((ArrayList) this.LIZ).add(enterpriseCustomInformationInputCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704540uLh(InjectionAware injectionAware, C1704680uLv data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3683O = new C1704980uMP<>(injectionAware, data, this);
    }
}
