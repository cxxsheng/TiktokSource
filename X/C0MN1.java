package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilationsimple.ShareCompilationSimpleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilationsimple.ShareCompilationSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilationsimple.ShareCompilationSimpleState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MN1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MN1 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MN0> f1717O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MN0> LJIJ() {
        return this.f1717O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MN2
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareCompilationSimpleCellLogic shareCompilationSimpleCellLogic = new ShareCompilationSimpleCellLogic(this.LIZJ.f1717O);
                shareCompilationSimpleCellLogic.setClass(ShareCompilationSimpleState.class, ShareCompilationSimpleCellUI.class);
                ((ArrayList) this.LIZ).add(shareCompilationSimpleCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MN1(InjectionAware injectionAware, C0MN0 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1717O = new C1704980uMP<>(injectionAware, data, this);
    }
}
