package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecontentevaluation.EnterpriseContentEvaluationCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecontentevaluation.EnterpriseContentEvaluationCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecontentevaluation.EnterpriseContentEvaluationState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704520uLf extends C1704480uLb {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1704670uLu> f3682O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1704670uLu> LJIJ() {
        return this.f3682O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uLe
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EnterpriseContentEvaluationCellLogic enterpriseContentEvaluationCellLogic = new EnterpriseContentEvaluationCellLogic(this.LIZJ.f3682O);
                enterpriseContentEvaluationCellLogic.setClass(EnterpriseContentEvaluationState.class, EnterpriseContentEvaluationCellUI.class);
                ((ArrayList) this.LIZ).add(enterpriseContentEvaluationCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704520uLf(InjectionAware injectionAware, C1704670uLu data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3682O = new C1704980uMP<>(injectionAware, data, this);
    }
}
