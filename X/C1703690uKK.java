package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardsend.FlamePetSynopsisCardSendCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardsend.FlamePetSynopsisCardSendCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardsend.FlamePetSynopsisCardSendState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703690uKK extends C1703620uKD {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1703850uKa> f3672O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1703850uKa> LJIJ() {
        return this.f3672O;
    }

    @Override // X.C1703620uKD, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uKL
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FlamePetSynopsisCardSendCellLogic flamePetSynopsisCardSendCellLogic = new FlamePetSynopsisCardSendCellLogic(this.LIZJ.f3672O);
                flamePetSynopsisCardSendCellLogic.setClass(FlamePetSynopsisCardSendState.class, FlamePetSynopsisCardSendCellUI.class);
                ((ArrayList) this.LIZ).add(flamePetSynopsisCardSendCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703690uKK(InjectionAware injectionAware, C1703850uKa data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3672O = new C1704980uMP<>(injectionAware, data, this);
    }
}
