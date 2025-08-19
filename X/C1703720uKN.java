package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketnewstylespring.RedPacketNewStyleSpringCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketnewstylespring.RedPacketNewStyleSpringCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketnewstylespring.RedPacketNewStyleSpringState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703720uKN extends C1703610uKC {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1703900uKf> f3673O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1703900uKf> LJIJ() {
        return this.f3673O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uKM
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                RedPacketNewStyleSpringCellLogic redPacketNewStyleSpringCellLogic = new RedPacketNewStyleSpringCellLogic(this.LIZJ.f3673O);
                redPacketNewStyleSpringCellLogic.setClass(RedPacketNewStyleSpringState.class, RedPacketNewStyleSpringCellUI.class);
                ((ArrayList) this.LIZ).add(redPacketNewStyleSpringCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703720uKN(InjectionAware injectionAware, C1703900uKf data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3673O = new C1704980uMP<>(injectionAware, data, this);
    }
}
