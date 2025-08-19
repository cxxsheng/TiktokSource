package Y;

import X.C1621630sBy;
import X.ViewOnClickListenerC1648200ssp;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ASListenerS3S0101000_32 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i1 = C1621630sBy.LIZJ(40.0f);
    public Object l0;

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

    public ASListenerS3S0101000_32(GiftMVITabView giftMVITabView, int i) {
        this.$t = i;
        this.l0 = giftMVITabView;
    }

    public ASListenerS3S0101000_32(ViewOnClickListenerC1648200ssp viewOnClickListenerC1648200ssp, int i) {
        this.$t = i;
        this.l0 = viewOnClickListenerC1648200ssp;
    }

    public static final void onScrollStateChanged$0(ASListenerS3S0101000_32 aSListenerS3S0101000_32, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (!((GiftMVITabView) aSListenerS3S0101000_32.l0).LJIJJLI()) {
            if (i == 0) {
                if (!((GiftMVITabView) aSListenerS3S0101000_32.l0).LJIJJLI()) {
                    recyclerView.setHorizontalFadingEdgeEnabled(true);
                }
            } else {
                if (!(!((GiftMVITabView) aSListenerS3S0101000_32.l0).LJIJJLI())) {
                    return;
                }
                recyclerView.setFadingEdgeLength(aSListenerS3S0101000_32.i1);
                recyclerView.setHorizontalFadingEdgeEnabled(true);
            }
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS3S0101000_32 aSListenerS3S0101000_32, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (!((ViewOnClickListenerC1648200ssp) aSListenerS3S0101000_32.l0).isScreenPortrait()) {
            if (i == 0) {
                RecyclerView recyclerView2 = ((ViewOnClickListenerC1648200ssp) aSListenerS3S0101000_32.l0).b;
                if (recyclerView2 != null) {
                    recyclerView2.setHorizontalFadingEdgeEnabled(true);
                    return;
                }
                return;
            }
            RecyclerView recyclerView3 = ((ViewOnClickListenerC1648200ssp) aSListenerS3S0101000_32.l0).b;
            if (recyclerView3 != null) {
                recyclerView3.setFadingEdgeLength(aSListenerS3S0101000_32.i1);
            }
            RecyclerView recyclerView4 = ((ViewOnClickListenerC1648200ssp) aSListenerS3S0101000_32.l0).b;
            if (recyclerView4 == null) {
                return;
            }
            recyclerView4.setHorizontalFadingEdgeEnabled(true);
        }
    }

    public static final void onScrolled$1(ASListenerS3S0101000_32 aSListenerS3S0101000_32, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!(!((ViewOnClickListenerC1648200ssp) aSListenerS3S0101000_32.l0).isScreenPortrait())) {
            RecyclerView recyclerView2 = ((ViewOnClickListenerC1648200ssp) aSListenerS3S0101000_32.l0).b;
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerView2 != null) {
                layoutManager = recyclerView2.getLayoutManager();
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                ViewOnClickListenerC1648200ssp viewOnClickListenerC1648200ssp = (ViewOnClickListenerC1648200ssp) aSListenerS3S0101000_32.l0;
                linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                linearLayoutManager.findLastCompletelyVisibleItemPosition();
                viewOnClickListenerC1648200ssp.getClass();
            }
        }
    }

    public static final void onScrolled$0(ASListenerS3S0101000_32 aSListenerS3S0101000_32, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!(!((GiftMVITabView) aSListenerS3S0101000_32.l0).LJIJJLI())) {
            if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                    linearLayoutManager.findLastCompletelyVisibleItemPosition();
                }
                ((GiftMVITabView) aSListenerS3S0101000_32.l0).getClass();
                ((GiftMVITabView) aSListenerS3S0101000_32.l0).getClass();
            }
            ((GiftMVITabView) aSListenerS3S0101000_32.l0).LJIL();
        }
    }
}
