package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilation.ShareCompilationCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilation.ShareCompilationCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilation.ShareCompilationState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571530MMy extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571540MMz> f1716O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571540MMz> LJIJ() {
        return this.f1716O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MMx
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareCompilationCellLogic shareCompilationCellLogic = new ShareCompilationCellLogic(this.LIZJ.f1716O);
                shareCompilationCellLogic.setClass(ShareCompilationState.class, ShareCompilationCellUI.class);
                ((ArrayList) this.LIZ).add(shareCompilationCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571530MMy(InjectionAware injectionAware, C571540MMz data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1716O = new C1704980uMP<>(injectionAware, data, this);
    }
}
