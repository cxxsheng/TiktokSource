package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MJZ extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MK6> f1671O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MK6> LJIJ() {
        return this.f1671O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJS
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                NewShootTogetherCellLogic newShootTogetherCellLogic = new NewShootTogetherCellLogic(this.LIZJ.f1671O);
                newShootTogetherCellLogic.setClass(NewShootTogetherState.class, NewShootTogetherCellUI.class);
                ((ArrayList) this.LIZ).add(newShootTogetherCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MJZ(InjectionAware injectionAware, C0MK6 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1671O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MFs
            public final /* synthetic */ Message LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                NewShootTogetherContent newShootTogetherContent;
                boolean z;
                Object contentObj = this.LJIIIZ.getContentObj();
                if (contentObj instanceof NewShootTogetherContent) {
                    newShootTogetherContent = (NewShootTogetherContent) contentObj;
                } else {
                    newShootTogetherContent = null;
                }
                if (newShootTogetherContent == null) {
                    return false;
                }
                String conversationId = this.LJIIIZ.getConversationId();
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                if (!newShootTogetherContent.isLoraTemplate() || !newShootTogetherContent.isCurrentUserSponsor()) {
                    return false;
                }
                ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
                if (!ShootTogetherHelper.LJIJJ()) {
                    return false;
                }
                if (conversationLJII != null && conversationLJII.isGroupChat()) {
                    z = true;
                } else {
                    z = false;
                }
                Intrinsics.checkNotNull(conversationId);
                if (!ShootTogetherHelper.LJIIJ(conversationId, z, false, true)) {
                    return false;
                }
                return true;
            }

            {
                this.LJIIIZ = message;
            }
        };
    }
}
