package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoodnewstyle.ShareGoodNewStyleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoodnewstyle.ShareGoodNewStyleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoodnewstyle.ShareGoodNewStyleState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570510MJa extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C570990MKw> f1672O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C570990MKw> LJIJ() {
        return this.f1672O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJI
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareGoodNewStyleCellLogic shareGoodNewStyleCellLogic = new ShareGoodNewStyleCellLogic(this.LIZJ.f1672O);
                shareGoodNewStyleCellLogic.setClass(ShareGoodNewStyleState.class, ShareGoodNewStyleCellUI.class);
                ((ArrayList) this.LIZ).add(shareGoodNewStyleCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570510MJa(InjectionAware injectionAware, C570990MKw data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1672O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(baseContent, this, contextLJIILLIIL, zLJJJJJL) { // from class: X.0MJU
            public final /* synthetic */ C570510MJa LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                C570510MJa c570510MJa = this.LJIIJ;
                Message message2 = this.LJIIIZ;
                c570510MJa.getClass();
                if (C562960Lvn.LIZ(message2) && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                C570510MJa c570510MJa = this.LJIIJ;
                Message message2 = this.LJIIIZ;
                c570510MJa.getClass();
                if (C562960Lvn.LIZ(message2) && (!(this instanceof C570260MIb))) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                C570510MJa c570510MJa = this.LJIIJ;
                Message message2 = this.LJIIIZ;
                c570510MJa.getClass();
                if (C562960Lvn.LIZ(message2) && super.LJIL()) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent, zLJJJJJL);
                this.LJIIJ = this;
            }
        };
    }
}
