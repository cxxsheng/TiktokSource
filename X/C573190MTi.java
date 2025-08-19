package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.joinfansgroup.JoinFansGroupCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.joinfansgroup.JoinFansGroupCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.joinfansgroup.JoinFansGroupState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573190MTi extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTK> f1747O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTK> LJIJ() {
        return this.f1747O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MTj
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                JoinFansGroupCellLogic joinFansGroupCellLogic = new JoinFansGroupCellLogic(this.LIZJ.f1747O);
                joinFansGroupCellLogic.setClass(JoinFansGroupState.class, JoinFansGroupCellUI.class);
                ((ArrayList) this.LIZ).add(joinFansGroupCellLogic);
                WallpaperMaskCellLogic wallpaperMaskCellLogic = new WallpaperMaskCellLogic(this.LIZJ.f1747O);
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
    public C573190MTi(InjectionAware injectionAware, C0MTK data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1747O = new C1704980uMP<>(injectionAware, data, this);
    }
}
