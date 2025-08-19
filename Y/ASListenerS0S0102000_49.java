package Y;

import X.C2290451EeG;
import X.C2290461EeH;
import X.C617840O5b;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridData;
import com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListData;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes46.dex */
public class ASListenerS0S0102000_49 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS0S0102000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrolled$0(ASListenerS0S0102000_49 aSListenerS0S0102000_49, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        CommodityGridData commodityGridData = ((C2290451EeG) aSListenerS0S0102000_49.l0).LIZ;
        if (commodityGridData.LJJIFFI) {
            return;
        }
        int i3 = aSListenerS0S0102000_49.i1 + i;
        aSListenerS0S0102000_49.i1 = i3;
        if (i3 != aSListenerS0S0102000_49.i2) {
            C617840O5b c617840O5b = commodityGridData.LJIILLIIL;
            if (c617840O5b != null) {
                c617840O5b.onEvent("scroll", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("scrollLeft", Integer.valueOf(i3))), null);
            }
            aSListenerS0S0102000_49.i2 = aSListenerS0S0102000_49.i1;
        }
    }

    public static final void onScrolled$1(ASListenerS0S0102000_49 aSListenerS0S0102000_49, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        int x;
        int iRoundToInt;
        int iRoundToInt2;
        Float preferItemWidth;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        SearchListData searchListData = ((C2290461EeH) aSListenerS0S0102000_49.l0).a;
        if (searchListData.LJJIIZ) {
            return;
        }
        if (searchListData.LJJIJIL) {
            if (i != 0) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                    if (viewFindViewByPosition != null) {
                        x = (int) viewFindViewByPosition.getX();
                    } else {
                        x = 0;
                    }
                    int i3 = -x;
                    ILynxSearchList.HorizontalStyle horizontalStyle = ((C2290461EeH) aSListenerS0S0102000_49.l0).a.LIZLLL;
                    if (horizontalStyle != null) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, horizontalStyle.getLeftMargin(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt = 0;
                    }
                    int i4 = i3 + iRoundToInt;
                    for (int i5 = 0; i5 < iFindFirstVisibleItemPosition; i5++) {
                        ILynxSearchList.HorizontalStyle horizontalStyle2 = ((C2290461EeH) aSListenerS0S0102000_49.l0).a.LIZLLL;
                        if (horizontalStyle2 != null && (preferItemWidth = horizontalStyle2.getPreferItemWidth()) != null) {
                            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, preferItemWidth.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            iRoundToInt2 = 0;
                        }
                        i4 += iRoundToInt2;
                    }
                    C617840O5b c617840O5b = ((C2290461EeH) aSListenerS0S0102000_49.l0).a.LJIJJ;
                    if (c617840O5b != null) {
                        c617840O5b.onEvent("scroll", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("scrollLeft", Integer.valueOf(i4))), null);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int i6 = aSListenerS0S0102000_49.i1 + i;
        aSListenerS0S0102000_49.i1 = i6;
        if (i6 != aSListenerS0S0102000_49.i2) {
            C617840O5b c617840O5b2 = searchListData.LJIJJ;
            if (c617840O5b2 != null) {
                c617840O5b2.onEvent("scroll", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("scrollLeft", Integer.valueOf(i6))), null);
            }
            aSListenerS0S0102000_49.i2 = aSListenerS0S0102000_49.i1;
        }
    }
}
