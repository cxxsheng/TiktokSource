package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetrends.ShareTrendsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetrends.ShareTrendsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetrends.ShareTrendsState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUZ extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MUY> f1757O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MUY> LJIJ() {
        return this.f1757O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MUa
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareTrendsCellLogic shareTrendsCellLogic = new ShareTrendsCellLogic(this.LIZJ.f1757O);
                shareTrendsCellLogic.setClass(ShareTrendsState.class, ShareTrendsCellUI.class);
                ((ArrayList) this.LIZ).add(shareTrendsCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUZ(InjectionAware injectionAware, C0MUY data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1757O = new C1704980uMP<>(injectionAware, data, this);
    }
}
