package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.subscribe.SubscribeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.subscribe.SubscribeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.subscribe.SubscribeState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MTX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MTX extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTW> f1745O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJIJIIJI() {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTW> LJIJ() {
        return this.f1745O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MTY
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                SubscribeCellLogic subscribeCellLogic = new SubscribeCellLogic(this.LIZJ.f1745O);
                subscribeCellLogic.setClass(SubscribeState.class, SubscribeCellUI.class);
                ((ArrayList) this.LIZ).add(subscribeCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MTX(InjectionAware injectionAware, C0MTW data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1745O = new C1704980uMP<>(injectionAware, data, this);
    }
}
