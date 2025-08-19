package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite.CloudGameInviteCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite.CloudGameInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite.CloudGameInviteState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMD, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MMD extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MME> f1709O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MME> LJIJ() {
        return this.f1709O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MMC
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                CloudGameInviteCellLogic cloudGameInviteCellLogic = new CloudGameInviteCellLogic(this.LIZJ.f1709O);
                cloudGameInviteCellLogic.setClass(CloudGameInviteState.class, CloudGameInviteCellUI.class);
                ((ArrayList) this.LIZ).add(cloudGameInviteCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MMD(InjectionAware injectionAware, C0MME data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1709O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MMG
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }
        };
    }
}
