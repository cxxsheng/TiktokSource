package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupReceiveCellLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupReceiveCellUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupReceiveState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705170uMi extends C1705130uMe {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MM7> f3690O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MM7> LJIJ() {
        return this.f3690O;
    }

    @Override // X.C1705130uMe, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uMm
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                IncentiveChatGroupReceiveCellLogic incentiveChatGroupReceiveCellLogic = new IncentiveChatGroupReceiveCellLogic(this.LIZJ.f3690O);
                incentiveChatGroupReceiveCellLogic.setClass(IncentiveChatGroupReceiveState.class, IncentiveChatGroupReceiveCellUI.class);
                ((ArrayList) this.LIZ).add(incentiveChatGroupReceiveCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1705170uMi(InjectionAware injectionAware, C0MM7 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3690O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0uJ5
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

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
