package X;

import Y.ASListenerS0S0102000_49;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGrid;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2290451EeG {
    public final CommodityGridData LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2290451EeG(CommodityGridData commodityGridData, CommodityGrid commodityGrid) {
        Intrinsics.checkNotNullParameter(commodityGridData, "commodityGridData");
        Intrinsics.checkNotNullParameter(commodityGrid, "commodityGrid");
        this.LIZ = commodityGridData;
        ((RecyclerView) commodityGrid.getView()).addOnScrollListener(new ASListenerS0S0102000_49(this, 0));
    }
}
