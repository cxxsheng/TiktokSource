package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.urgemerged.UrgeMergedCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.urgemerged.UrgeMergedCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.urgemerged.UrgeMergedState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWY, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MWY extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573420MUf> f1779O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573420MUf> LJIJ() {
        return this.f1779O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MWZ
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                UrgeMergedCellLogic urgeMergedCellLogic = new UrgeMergedCellLogic(this.LIZJ.f1779O);
                urgeMergedCellLogic.setClass(UrgeMergedState.class, UrgeMergedCellUI.class);
                ((ArrayList) this.LIZ).add(urgeMergedCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MWY(InjectionAware injectionAware, C573420MUf data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1779O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MWa
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }
        };
    }
}
