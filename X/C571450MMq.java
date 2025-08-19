package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplaylet.SharePlayletCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplaylet.SharePlayletCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplaylet.SharePlayletState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571450MMq extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571480MMt> f1715O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571480MMt> LJIJ() {
        return this.f1715O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MMp
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                SharePlayletCellLogic sharePlayletCellLogic = new SharePlayletCellLogic(this.LIZJ.f1715O);
                sharePlayletCellLogic.setClass(SharePlayletState.class, SharePlayletCellUI.class);
                ((ArrayList) this.LIZ).add(sharePlayletCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571450MMq(InjectionAware injectionAware, C571480MMt data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1715O = new C1704980uMP<>(injectionAware, data, this);
    }
}
