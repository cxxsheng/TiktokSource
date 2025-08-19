package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketexchange.RedPacketExchangeCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketexchange.RedPacketExchangeCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketexchange.RedPacketExchangeState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uK6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703550uK6 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1703830uKY> f3665O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1703830uKY> LJIJ() {
        return this.f3665O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uJz
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                RedPacketExchangeCellLogic redPacketExchangeCellLogic = new RedPacketExchangeCellLogic(this.LIZJ.f3665O);
                redPacketExchangeCellLogic.setClass(RedPacketExchangeState.class, RedPacketExchangeCellUI.class);
                ((ArrayList) this.LIZ).add(redPacketExchangeCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703550uK6(InjectionAware injectionAware, C1703830uKY data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3665O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0uJE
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
