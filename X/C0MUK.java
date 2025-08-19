package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetemplate.ShareTemplateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetemplate.ShareTemplateCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetemplate.ShareTemplateState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUK extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MUJ> f1755O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MUJ> LJIJ() {
        return this.f1755O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MUL
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareTemplateCellLogic shareTemplateCellLogic = new ShareTemplateCellLogic(this.LIZJ.f1755O);
                shareTemplateCellLogic.setClass(ShareTemplateState.class, ShareTemplateCellUI.class);
                ((ArrayList) this.LIZ).add(shareTemplateCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUK(InjectionAware injectionAware, C0MUJ data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1755O = new C1704980uMP<>(injectionAware, data, this);
    }
}
