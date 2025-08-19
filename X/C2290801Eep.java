package X;

import Y.ASListenerS35S0100000_49;
import Y.ATListenerS460S0200000_49;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGrid;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridData;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2290801Eep {
    public final CommodityGridData LIZ;
    public final CommodityGrid LIZIZ;
    public float LIZJ;
    public int LIZLLL;
    public int LJ;
    public C2290791Eeo LJFF;

    public final ListViewHolder LIZ(RecyclerView recyclerView) {
        View childAt;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (childAt = layoutManager.getChildAt(layoutManager.getChildCount() - 1)) == null) {
            return null;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
        JavaOnlyArray javaOnlyArray = this.LIZ.LJIJI;
        if (javaOnlyArray == null || !javaOnlyArray.contains(Integer.valueOf(childAdapterPosition))) {
            return null;
        }
        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(childAt);
        if (!(childViewHolder instanceof ListViewHolder)) {
            return null;
        }
        return (ListViewHolder) childViewHolder;
    }

    public final boolean LIZIZ(RecyclerView recyclerView) {
        View childAt;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (childAt = layoutManager.getChildAt(layoutManager.getChildCount() - 1)) == null) {
            return false;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
        JavaOnlyArray javaOnlyArray = this.LIZ.LJIJI;
        if (javaOnlyArray == null) {
            return false;
        }
        return javaOnlyArray.contains(Integer.valueOf(childAdapterPosition));
    }

    public final void LIZJ(boolean z) {
        if (z) {
            C617840O5b c617840O5b = this.LIZ.LJIILLIIL;
            if (c617840O5b != null) {
                c617840O5b.onEvent("bounceViewStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "show")), null);
                return;
            }
            return;
        }
        C617840O5b c617840O5b2 = this.LIZ.LJIILLIIL;
        if (c617840O5b2 == null) {
            return;
        }
        c617840O5b2.onEvent("bounceViewStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "hide")), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2290801Eep(CommodityGridData commodityGridData, CommodityGrid commodityGrid) {
        Intrinsics.checkNotNullParameter(commodityGridData, "commodityGridData");
        Intrinsics.checkNotNullParameter(commodityGrid, "commodityGrid");
        this.LIZ = commodityGridData;
        this.LIZIZ = commodityGrid;
        this.LIZJ = -1.0f;
        T view = commodityGrid.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        RecyclerView recyclerView = (RecyclerView) view;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new ATListenerS460S0200000_49(this, recyclerView, 1));
        recyclerView.addOnScrollListener(new ASListenerS35S0100000_49(this, 9));
    }
}
