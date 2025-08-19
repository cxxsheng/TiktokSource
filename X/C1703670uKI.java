package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardargee.FlamePetSynopsisCardArgeeCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardargee.FlamePetSynopsisCardArgeeCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardargee.FlamePetSynopsisCardArgeeState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703670uKI extends C1703620uKD {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1703840uKZ> f3671O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1703840uKZ> LJIJ() {
        return this.f3671O;
    }

    @Override // X.C1703620uKD, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uKJ
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FlamePetSynopsisCardArgeeCellLogic flamePetSynopsisCardArgeeCellLogic = new FlamePetSynopsisCardArgeeCellLogic(this.LIZJ.f3671O);
                flamePetSynopsisCardArgeeCellLogic.setClass(FlamePetSynopsisCardArgeeState.class, FlamePetSynopsisCardArgeeCellUI.class);
                ((ArrayList) this.LIZ).add(flamePetSynopsisCardArgeeCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703670uKI(InjectionAware injectionAware, C1703840uKZ data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3671O = new C1704980uMP<>(injectionAware, data, this);
    }
}
