package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerLabelCardCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerLabelCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerLabelCardState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Md7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576860Md7 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C576850Md6> f1806O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C576850Md6> LJIJ() {
        return this.f1806O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0Md8
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                StrangerLabelCardCellLogic strangerLabelCardCellLogic = new StrangerLabelCardCellLogic(this.LIZJ.f1806O);
                strangerLabelCardCellLogic.setClass(StrangerLabelCardState.class, StrangerLabelCardCellUI.class);
                ((ArrayList) this.LIZ).add(strangerLabelCardCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C576860Md7(InjectionAware injectionAware, C576850Md6 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1806O = new C1704980uMP<>(injectionAware, data, this);
    }
}
