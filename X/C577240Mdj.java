package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.shareminiapp.ShareMiniAppCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.shareminiapp.ShareMiniAppCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.shareminiapp.ShareMiniAppState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577240Mdj extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C577250Mdk> f1808O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C577250Mdk> LJIJ() {
        return this.f1808O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0Mdi
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareMiniAppCellLogic shareMiniAppCellLogic = new ShareMiniAppCellLogic(this.LIZJ.f1808O);
                shareMiniAppCellLogic.setClass(ShareMiniAppState.class, ShareMiniAppCellUI.class);
                ((ArrayList) this.LIZ).add(shareMiniAppCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C577240Mdj(InjectionAware injectionAware, C577250Mdk data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1808O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0Mdl
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }
        };
    }
}
