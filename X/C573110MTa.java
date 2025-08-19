package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.welcomefanscard.WelcomeWordsCardCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.welcomefanscard.WelcomeWordsCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.welcomefanscard.WelcomeWordsCardState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573110MTa extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTZ> f1746O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTZ> LJIJ() {
        return this.f1746O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MTb
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                WelcomeWordsCardCellLogic welcomeWordsCardCellLogic = new WelcomeWordsCardCellLogic(this.LIZJ.f1746O);
                welcomeWordsCardCellLogic.setClass(WelcomeWordsCardState.class, WelcomeWordsCardCellUI.class);
                ((ArrayList) this.LIZ).add(welcomeWordsCardCellLogic);
                WallpaperMaskCellLogic wallpaperMaskCellLogic = new WallpaperMaskCellLogic(this.LIZJ.f1746O);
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
    public C573110MTa(InjectionAware injectionAware, C0MTZ data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1746O = new C1704980uMP<>(injectionAware, data, this);
    }
}
