package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseservicerating.EnterpriseServiceRatingCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseservicerating.EnterpriseServiceRatingCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseservicerating.EnterpriseServiceRatingState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704470uLa extends C1704480uLb {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1704700uLx> f3681O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1704700uLx> LJIJ() {
        return this.f3681O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uLc
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                EnterpriseServiceRatingCellLogic enterpriseServiceRatingCellLogic = new EnterpriseServiceRatingCellLogic(this.LIZJ.f3681O);
                enterpriseServiceRatingCellLogic.setClass(EnterpriseServiceRatingState.class, EnterpriseServiceRatingCellUI.class);
                ((ArrayList) this.LIZ).add(enterpriseServiceRatingCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704470uLa(InjectionAware injectionAware, C1704700uLx data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3681O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0uJB
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }
        };
    }
}
