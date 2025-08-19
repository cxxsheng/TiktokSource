package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketnewstyle.RedPacketNewStyleCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketnewstyle.RedPacketNewStyleCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketnewstyle.RedPacketNewStyleState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703640uKF extends C1703610uKC {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1703880uKd> f3670O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1703880uKd> LJIJ() {
        return this.f3670O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uKG
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                RedPacketNewStyleCellLogic redPacketNewStyleCellLogic = new RedPacketNewStyleCellLogic(this.LIZJ.f3670O);
                redPacketNewStyleCellLogic.setClass(RedPacketNewStyleState.class, RedPacketNewStyleCellUI.class);
                ((ArrayList) this.LIZ).add(redPacketNewStyleCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703640uKF(InjectionAware injectionAware, C1703880uKd data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3670O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // X.C1703610uKC, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0uIG
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return ImRefMsgUIOptExp.LIZ();
            }
        };
    }
}
