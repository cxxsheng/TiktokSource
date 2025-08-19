package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplayletsimple.SharePlayletSimpleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplayletsimple.SharePlayletSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplayletsimple.SharePlayletSimpleState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571410MMm extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571470MMs> f1714O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571470MMs> LJIJ() {
        return this.f1714O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MMl
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                SharePlayletSimpleCellLogic sharePlayletSimpleCellLogic = new SharePlayletSimpleCellLogic(this.LIZJ.f1714O);
                sharePlayletSimpleCellLogic.setClass(SharePlayletSimpleState.class, SharePlayletSimpleCellUI.class);
                ((ArrayList) this.LIZ).add(sharePlayletSimpleCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571410MMm(InjectionAware injectionAware, C571470MMs data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1714O = new C1704980uMP<>(injectionAware, data, this);
    }
}
