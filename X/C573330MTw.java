package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.poirank.PoiRankCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.poirank.PoiRankCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.poirank.PoiRankState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573330MTw extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573320MTv> f1750O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573320MTv> LJIJ() {
        return this.f1750O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MTx
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                PoiRankCellLogic poiRankCellLogic = new PoiRankCellLogic(this.LIZJ.f1750O);
                poiRankCellLogic.setClass(PoiRankState.class, PoiRankCellUI.class);
                ((ArrayList) this.LIZ).add(poiRankCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573330MTw(InjectionAware injectionAware, C573320MTv data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1750O = new C1704980uMP<>(injectionAware, data, this);
    }
}
