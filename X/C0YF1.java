package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YF1, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YF1 extends C875200YEx implements C0YFM {
    public final View LJFF;

    @Override // X.C0YFM
    public final View getContainer() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YF1(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LJFF = itemView;
    }

    @Override // X.C0YFM
    public final void LIZ(Aweme aweme, SearchCommodityAwemeExtra searchCommodityAwemeExtra, C874810YDk c874810YDk, ItemMobParam itemMobParam, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick, Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> onBind) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        LIZIZ(searchCommodityAwemeExtra, onClick, onBind);
    }
}
