package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sayhello.SayHelloCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sayhello.SayHelloCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sayhello.SayHelloState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MP2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MP2 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1729O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1729O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MP1
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                SayHelloCellLogic sayHelloCellLogic = new SayHelloCellLogic(this.LIZJ.f1729O);
                sayHelloCellLogic.setClass(SayHelloState.class, SayHelloCellUI.class);
                ((ArrayList) this.LIZ).add(sayHelloCellLogic);
                TimeCellLogic timeCellLogic = new TimeCellLogic(this.LIZJ.f1729O);
                timeCellLogic.setClass(TimeState.class, TimeCellUI.class);
                ((ArrayList) this.LIZ).add(timeCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MP2(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1729O = new C1704980uMP<>(injectionAware, data, this);
    }
}
