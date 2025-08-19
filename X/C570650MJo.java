package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallenge.ShareChallengeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallenge.ShareChallengeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallenge.ShareChallengeState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570650MJo extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MK7> f1686O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MK7> LJIJ() {
        return this.f1686O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJF
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareChallengeCellLogic shareChallengeCellLogic = new ShareChallengeCellLogic(this.LIZJ.f1686O);
                shareChallengeCellLogic.setClass(ShareChallengeState.class, ShareChallengeCellUI.class);
                ((ArrayList) this.LIZ).add(shareChallengeCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570650MJo(InjectionAware injectionAware, C0MK7 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1686O = new C1704980uMP<>(injectionAware, data, this);
    }
}
