package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.outshare.OutShareContentViewContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare.BackFlowState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare.OutShareBackFlowCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare.OutShareBackFlowCellUI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MX9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MX9 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MT5> f1785O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MT5> LJIJ() {
        return this.f1785O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MXA
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                OutShareBackFlowCellLogic outShareBackFlowCellLogic = new OutShareBackFlowCellLogic(this.LIZJ.f1785O);
                outShareBackFlowCellLogic.setClass(BackFlowState.class, OutShareBackFlowCellUI.class);
                ((ArrayList) this.LIZ).add(outShareBackFlowCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new AbstractC1705730uNc() { // from class: X.0uO3
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<OutShareContentViewContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<OutShareContentViewContainerUI>() { // from class: X.0uO4
                };
                abstractC1710600uVT.LIZ(OutShareContentViewContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MX9(InjectionAware injectionAware, C0MT5 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1785O = new C1704980uMP<>(injectionAware, data, this);
    }
}
