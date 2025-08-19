package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite.ShareGameInviteCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite.ShareGameInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite.ShareGameInviteState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uK7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703560uK7 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1703820uKX> f3666O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1703820uKX> LJIJ() {
        return this.f3666O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uJu
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareGameInviteCellLogic shareGameInviteCellLogic = new ShareGameInviteCellLogic(this.LIZJ.f3666O);
                shareGameInviteCellLogic.setClass(ShareGameInviteState.class, ShareGameInviteCellUI.class);
                ((ArrayList) this.LIZ).add(shareGameInviteCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703560uK7(InjectionAware injectionAware, C1703820uKX data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3666O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0uJF
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }
        };
    }
}
