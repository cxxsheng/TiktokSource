package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebinvite.ShareWebInviteCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebinvite.ShareWebInviteCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebinvite.ShareWebInviteState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570530MJc extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571010MKy> f1674O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571010MKy> LJIJ() {
        return this.f1674O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJO
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareWebInviteCellLogic shareWebInviteCellLogic = new ShareWebInviteCellLogic(this.LIZJ.f1674O);
                shareWebInviteCellLogic.setClass(ShareWebInviteState.class, ShareWebInviteCellUI.class);
                ((ArrayList) this.LIZ).add(shareWebInviteCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570530MJc(InjectionAware injectionAware, C571010MKy data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1674O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MFN
            public final /* synthetic */ BaseContent LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                ShareWebContent shareWebContent;
                BaseContent baseContent2 = this.LJIIIZ;
                Boolean boolValueOf = null;
                if ((baseContent2 instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContent2) != null) {
                    boolValueOf = Boolean.valueOf(shareWebContent.getDisableForward());
                }
                return !C0G0D.LIZLLL(boolValueOf);
            }

            {
                this.LJIIIZ = baseContent;
            }
        };
    }
}
