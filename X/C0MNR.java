package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNR, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MNR extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MNU> f1719O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MNU> LJIJ() {
        return this.f1719O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MNQ
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                RecallTextCellLogic recallTextCellLogic = new RecallTextCellLogic(this.LIZJ.f1719O);
                recallTextCellLogic.setClass(RecallTextState.class, RecallTextCellUI.class);
                ((ArrayList) this.LIZ).add(recallTextCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MNR(InjectionAware injectionAware, C0MNU data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1719O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zIsSelf = message.isSelf();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zIsSelf) { // from class: X.0MNS
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return false;
            }
        };
    }
}
