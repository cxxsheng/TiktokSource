package X;

import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellLogic;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellUI;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardState;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalContainerUI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705080uMZ extends AbstractC570800MKd {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1705070uMY> f3685O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final Integer LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1705070uMY> LJIJ() {
        return this.f3685O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0uMa
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FormatPersonalCardCellLogic formatPersonalCardCellLogic = new FormatPersonalCardCellLogic(this.LIZJ.f3685O);
                formatPersonalCardCellLogic.setClass(FormatPersonalCardState.class, FormatPersonalCardCellUI.class);
                ((ArrayList) this.LIZ).add(formatPersonalCardCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new AbstractC1705730uNc() { // from class: X.0uNg
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                C1705810uNk c1705810uNk = new C1705810uNk();
                c1705810uNk.LIZ(FormatPersonalContainerUI.class);
                ((ArrayList) this.LIZ).add(c1705810uNk);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1705080uMZ(InjectionAware injectionAware, C1705070uMY data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3685O = new C1704980uMP<>(injectionAware, data, this);
    }
}
