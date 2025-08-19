package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aisayhelloloading.AISayHelloLoadingCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aisayhelloloading.AISayHelloLoadingCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aisayhelloloading.AISayHelloLoadingState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570660MJp extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MT6> f1687O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MT6> LJIJ() {
        return this.f1687O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MJ5
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                AISayHelloLoadingCellLogic aISayHelloLoadingCellLogic = new AISayHelloLoadingCellLogic(this.LIZJ.f1687O);
                aISayHelloLoadingCellLogic.setClass(AISayHelloLoadingState.class, AISayHelloLoadingCellUI.class);
                ((ArrayList) this.LIZ).add(aISayHelloLoadingCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570660MJp(InjectionAware injectionAware, C0MT6 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1687O = new C1704980uMP<>(injectionAware, data, this);
    }
}
