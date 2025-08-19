package X;

import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellUIV2;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellV2Logic;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardStateV2;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalContainerUI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705110uMc extends AbstractC570800MKd {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1705100uMb> f3686O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final Integer LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1705100uMb> LJIJ() {
        return this.f3686O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0uMd
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FormatPersonalCardCellV2Logic formatPersonalCardCellV2Logic = new FormatPersonalCardCellV2Logic(this.LIZJ.f3686O);
                formatPersonalCardCellV2Logic.setClass(FormatPersonalCardStateV2.class, FormatPersonalCardCellUIV2.class);
                ((ArrayList) this.LIZ).add(formatPersonalCardCellV2Logic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new AbstractC1705730uNc() { // from class: X.0uNh
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                C1705810uNk c1705810uNk = new C1705810uNk();
                c1705810uNk.LIZ(FormatPersonalContainerUI.class);
                ((ArrayList) this.LIZ).add(c1705810uNk);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1705110uMc(InjectionAware injectionAware, C1705100uMb data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3686O = new C1704980uMP<>(injectionAware, data, this);
    }
}
