package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanhand.XPlanHandCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanhand.XPlanHandCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanhand.XPlanHandState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573650MVc extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573640MVb> f1773O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573640MVb> LJIJ() {
        return this.f1773O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MVd
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                XPlanHandCellLogic xPlanHandCellLogic = new XPlanHandCellLogic(this.LIZJ.f1773O);
                xPlanHandCellLogic.setClass(XPlanHandState.class, XPlanHandCellUI.class);
                ((ArrayList) this.LIZ).add(xPlanHandCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573650MVc(InjectionAware injectionAware, C573640MVb data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1773O = new C1704980uMP<>(injectionAware, data, this);
    }
}
