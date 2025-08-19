package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.vslive.VsLiveCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.vslive.VsLiveCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.vslive.VsLiveState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MY1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MY1 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MY0> f1792O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MY0> LJIJ() {
        return this.f1792O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MY2
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                VsLiveCellLogic vsLiveCellLogic = new VsLiveCellLogic(this.LIZJ.f1792O);
                vsLiveCellLogic.setClass(VsLiveState.class, VsLiveCellUI.class);
                ((ArrayList) this.LIZ).add(vsLiveCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MY1(InjectionAware injectionAware, C0MY0 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1792O = new C1704980uMP<>(injectionAware, data, this);
    }
}
