package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newyearcelebrate.NewYearCelebrateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newyearcelebrate.NewYearCelebrateCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newyearcelebrate.NewYearCelebrateState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MTD, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MTD extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTC> f1740O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTC> LJIJ() {
        return this.f1740O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MTE
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                NewYearCelebrateCellLogic newYearCelebrateCellLogic = new NewYearCelebrateCellLogic(this.LIZJ.f1740O);
                newYearCelebrateCellLogic.setClass(NewYearCelebrateState.class, NewYearCelebrateCellUI.class);
                ((ArrayList) this.LIZ).add(newYearCelebrateCellLogic);
                WallpaperMaskCellLogic wallpaperMaskCellLogic = new WallpaperMaskCellLogic(this.LIZJ.f1740O);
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
    public C0MTD(InjectionAware injectionAware, C0MTC data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1740O = new C1704980uMP<>(injectionAware, data, this);
    }
}
