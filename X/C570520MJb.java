package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebactivitygood.ShareWebActivityGoodCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebactivitygood.ShareWebActivityGoodCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebactivitygood.ShareWebActivityGoodState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570520MJb extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571000MKx> f1673O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571000MKx> LJIJ() {
        return this.f1673O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJN
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareWebActivityGoodCellLogic shareWebActivityGoodCellLogic = new ShareWebActivityGoodCellLogic(this.LIZJ.f1673O);
                shareWebActivityGoodCellLogic.setClass(ShareWebActivityGoodState.class, ShareWebActivityGoodCellUI.class);
                ((ArrayList) this.LIZ).add(shareWebActivityGoodCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570520MJb(InjectionAware injectionAware, C571000MKx data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1673O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MFM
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
