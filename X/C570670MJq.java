package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallengesimple.ShareChallengeSimpleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallengesimple.ShareChallengeSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallengesimple.ShareChallengeSimpleState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570670MJq extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MKI> f1688O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MKI> LJIJ() {
        return this.f1688O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJG
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareChallengeSimpleCellLogic shareChallengeSimpleCellLogic = new ShareChallengeSimpleCellLogic(this.LIZJ.f1688O);
                shareChallengeSimpleCellLogic.setClass(ShareChallengeSimpleState.class, ShareChallengeSimpleCellUI.class);
                ((ArrayList) this.LIZ).add(shareChallengeSimpleCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570670MJq(InjectionAware injectionAware, C0MKI data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1688O = new C1704980uMP<>(injectionAware, data, this);
    }
}
