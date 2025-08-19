package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharewebfromthird.ShareWebFromThirdCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharewebfromthird.ShareWebFromThirdCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharewebfromthird.ShareWebFromThirdState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MND, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MND extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MNC> f1718O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MNC> LJIJ() {
        return this.f1718O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MNB
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareWebFromThirdCellLogic shareWebFromThirdCellLogic = new ShareWebFromThirdCellLogic(this.LIZJ.f1718O);
                shareWebFromThirdCellLogic.setClass(ShareWebFromThirdState.class, ShareWebFromThirdCellUI.class);
                ((ArrayList) this.LIZ).add(shareWebFromThirdCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MND(InjectionAware injectionAware, C0MNC data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1718O = new C1704980uMP<>(injectionAware, data, this);
    }
}
