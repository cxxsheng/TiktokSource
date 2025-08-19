package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.livematrixInvite.LiveMatrixInviteCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.livematrixInvite.LiveMatrixInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.livematrixInvite.LiveMatrixInviteState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570610MJk extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MKA> f1682O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MKA> LJIJ() {
        return this.f1682O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJR
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                LiveMatrixInviteCellLogic liveMatrixInviteCellLogic = new LiveMatrixInviteCellLogic(this.LIZJ.f1682O);
                liveMatrixInviteCellLogic.setClass(LiveMatrixInviteState.class, LiveMatrixInviteCellUI.class);
                ((ArrayList) this.LIZ).add(liveMatrixInviteCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570610MJk(InjectionAware injectionAware, C0MKA data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1682O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MK2
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }
        };
    }
}
