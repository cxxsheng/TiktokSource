package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb.ShareWebState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ML0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0ML0 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571020MKz> f1701O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571020MKz> LJIJ() {
        return this.f1701O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0ML3
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareWebCellLogic shareWebCellLogic = new ShareWebCellLogic(this.LIZJ.f1701O);
                shareWebCellLogic.setClass(ShareWebState.class, ShareWebCellUI.class);
                ((ArrayList) this.LIZ).add(shareWebCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ML0(InjectionAware injectionAware, C571020MKz data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1701O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0ML1
            public final /* synthetic */ BaseContent LJIIIZ;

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

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                ShareWebContent shareWebContent;
                if (!super.LJIL()) {
                    BaseContent baseContent2 = this.LJIIIZ;
                    if (!(baseContent2 instanceof ShareWebContent) || (shareWebContent = (ShareWebContent) baseContent2) == null || !shareWebContent.isDisableRecall()) {
                        return false;
                    }
                }
                return true;
            }

            {
                this.LJIIIZ = baseContent;
            }
        };
    }
}
