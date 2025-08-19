package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.feedliveshareinvite.FeedLiveShareInviteCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.feedliveshareinvite.FeedLiveShareInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.feedliveshareinvite.FeedLiveShareInviteState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703530uK4 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1703780uKT> f3663O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1703780uKT> LJIJ() {
        return this.f3663O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uJx
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FeedLiveShareInviteCellLogic feedLiveShareInviteCellLogic = new FeedLiveShareInviteCellLogic(this.LIZJ.f3663O);
                feedLiveShareInviteCellLogic.setClass(FeedLiveShareInviteState.class, FeedLiveShareInviteCellUI.class);
                ((ArrayList) this.LIZ).add(feedLiveShareInviteCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703530uK4(InjectionAware injectionAware, C1703780uKT data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3663O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0uJC
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }
        };
    }
}
