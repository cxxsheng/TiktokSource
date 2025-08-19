package Y;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridStyleManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListStyleManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ASListenerS0S1103000_49 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i2 = 2;
    public int i3;
    public int i4;
    public Object l1;
    public String s0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS0S1103000_49 aSListenerS0S1103000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            aSListenerS0S1103000_49.i3++;
        }
        if (aSListenerS0S1103000_49.i3 == aSListenerS0S1103000_49.i2 || i == 1) {
            final CommodityGridStyleManager commodityGridStyleManager = (CommodityGridStyleManager) aSListenerS0S1103000_49.l1;
            final String str = aSListenerS0S1103000_49.s0;
            final int i2 = aSListenerS0S1103000_49.i4;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1EeK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    commodityGridStyleManager.LIZ.LIZLLL(str);
                    commodityGridStyleManager.LIZ.LIZJ(i2);
                }
            });
            recyclerView.removeOnScrollListener(aSListenerS0S1103000_49);
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS0S1103000_49 aSListenerS0S1103000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            aSListenerS0S1103000_49.i3++;
        }
        if (aSListenerS0S1103000_49.i3 == aSListenerS0S1103000_49.i2 || i == 1) {
            final SearchListStyleManager searchListStyleManager = (SearchListStyleManager) aSListenerS0S1103000_49.l1;
            final String str = aSListenerS0S1103000_49.s0;
            final int i2 = aSListenerS0S1103000_49.i4;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1EeL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    searchListStyleManager.a.LIZLLL(str);
                    searchListStyleManager.a.LIZJ(i2);
                }
            });
            recyclerView.removeOnScrollListener(aSListenerS0S1103000_49);
        }
    }

    public ASListenerS0S1103000_49(CommodityGridStyleManager commodityGridStyleManager, String str, int i, int i2) {
        this.$t = i2;
        this.l1 = commodityGridStyleManager;
        this.s0 = str;
        this.i4 = i;
    }

    public ASListenerS0S1103000_49(SearchListStyleManager searchListStyleManager, String str, int i, int i2) {
        this.$t = i2;
        this.l1 = searchListStyleManager;
        this.s0 = str;
        this.i4 = i;
    }
}
