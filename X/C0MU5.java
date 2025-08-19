package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recommendgroupinvitecard.RecommendGroupInviteCardCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recommendgroupinvitecard.RecommendGroupInviteCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recommendgroupinvitecard.RecommendGroupInviteCardState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MU5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MU5 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTR> f1751O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTR> LJIJ() {
        return this.f1751O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MU6
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                RecommendGroupInviteCardCellLogic recommendGroupInviteCardCellLogic = new RecommendGroupInviteCardCellLogic(this.LIZJ.f1751O);
                recommendGroupInviteCardCellLogic.setClass(RecommendGroupInviteCardState.class, RecommendGroupInviteCardCellUI.class);
                ((ArrayList) this.LIZ).add(recommendGroupInviteCardCellLogic);
                WallpaperMaskCellLogic wallpaperMaskCellLogic = new WallpaperMaskCellLogic(this.LIZJ.f1751O);
                wallpaperMaskCellLogic.setClass(WallpaperMaskState.class, WallpaperMaskCellUI.class);
                ((ArrayList) this.LIZ).add(wallpaperMaskCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MU5(InjectionAware injectionAware, C0MTR data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1751O = new C1704980uMP<>(injectionAware, data, this);
    }
}
