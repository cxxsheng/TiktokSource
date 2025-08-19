package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisephoneverification.EnterprisePhoneVerificationCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisephoneverification.EnterprisePhoneVerificationCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisephoneverification.EnterprisePhoneVerificationState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704560uLj extends C1704480uLb {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1704690uLw> f3684O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1704690uLw> LJIJ() {
        return this.f3684O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uLi
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EnterprisePhoneVerificationCellLogic enterprisePhoneVerificationCellLogic = new EnterprisePhoneVerificationCellLogic(this.LIZJ.f3684O);
                enterprisePhoneVerificationCellLogic.setClass(EnterprisePhoneVerificationState.class, EnterprisePhoneVerificationCellUI.class);
                ((ArrayList) this.LIZ).add(enterprisePhoneVerificationCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704560uLj(InjectionAware injectionAware, C1704690uLw data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3684O = new C1704980uMP<>(injectionAware, data, this);
    }
}
