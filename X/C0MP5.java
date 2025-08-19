package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.greetmessage.GreetMessageCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.greetmessage.GreetMessageCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.greetmessage.GreetMessageCellUI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MP5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MP5 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MP4> f1730O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MP4> LJIJ() {
        return this.f1730O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MP6
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GreetMessageCellLogic greetMessageCellLogic = new GreetMessageCellLogic(this.LIZJ.f1730O);
                greetMessageCellLogic.setClass(GreetMessageCellState.class, GreetMessageCellUI.class);
                ((ArrayList) this.LIZ).add(greetMessageCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MP5(InjectionAware injectionAware, C0MP4 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1730O = new C1704980uMP<>(injectionAware, data, this);
    }
}
