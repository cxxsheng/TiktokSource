package Y;

import X.AbstractC285920B2l;
import X.C0BIF;
import X.C2284211EMe;
import X.C286050B2y;
import X.C286060B2z;
import X.C301220Bkb;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.ui.CenterScrollLayoutManager;
import com.bytedance.android.livesdk.drawer.history.LiveHistoryFragment;
import com.bytedance.android.livesdk.feed.drawerfeed.singledraw.SingleListDrawFragment;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadTagsWidget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ASListenerS0S0200000_6 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 1:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 2:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$1(this, recyclerView, i);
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
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS0S0200000_6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$1(ASListenerS0S0200000_6 aSListenerS0S0200000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget = (TripPoiHeadTagsWidget) aSListenerS0S0200000_6.l0;
            if (!tripPoiHeadTagsWidget.A) {
                tripPoiHeadTagsWidget.A = true;
                ((C0BIF) aSListenerS0S0200000_6.l1).LIZJ();
            }
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0200000_6 aSListenerS0S0200000_6, RecyclerView recyclerView, int i) {
        View childAt;
        AbstractC285920B2l abstractC285920B2l;
        AbstractC285920B2l abstractC285920B2l2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (childAt = ((CenterScrollLayoutManager) aSListenerS0S0200000_6.l0).getChildAt(0)) != null) {
            SingleListDrawFragment singleListDrawFragment = (SingleListDrawFragment) aSListenerS0S0200000_6.l1;
            CenterScrollLayoutManager centerScrollLayoutManager = (CenterScrollLayoutManager) aSListenerS0S0200000_6.l0;
            C286050B2y c286050B2y = singleListDrawFragment.e;
            if (c286050B2y != null && (abstractC285920B2l2 = c286050B2y.d) != null) {
                abstractC285920B2l2.LJFF = centerScrollLayoutManager.getPosition(childAt);
            }
            C286050B2y c286050B2y2 = singleListDrawFragment.e;
            if (c286050B2y2 != null && (abstractC285920B2l = c286050B2y2.d) != null) {
                abstractC285920B2l.LJI = childAt.getTop();
            }
        }
    }

    public static final void onScrolled$0(ASListenerS0S0200000_6 aSListenerS0S0200000_6, RecyclerView recyclerView, int i, int i2) {
        LiveHistoryFragment liveHistoryFragment;
        FeedExtra feedExtra;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (((LinearLayoutManager) aSListenerS0S0200000_6.l0).findLastVisibleItemPosition() >= ((LinearLayoutManager) aSListenerS0S0200000_6.l0).getItemCount() - 3 && (feedExtra = (liveHistoryFragment = (LiveHistoryFragment) aSListenerS0S0200000_6.l1).g) != null && feedExtra.hasMore) {
            liveHistoryFragment.vV(feedExtra.g);
        }
    }

    public static final void onScrolled$2(ASListenerS0S0200000_6 aSListenerS0S0200000_6, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int itemCount = ((LinearLayoutManager) aSListenerS0S0200000_6.l0).getItemCount();
        if (itemCount > 6 && ((LinearLayoutManager) aSListenerS0S0200000_6.l0).findLastCompletelyVisibleItemPosition() == itemCount - 1) {
            if (recyclerView.getScrollState() != 1) {
                ((C301220Bkb) aSListenerS0S0200000_6.l1).getClass();
                return;
            }
            ICollectClickListener iCollectClickListener = ((C301220Bkb) aSListenerS0S0200000_6.l1).b;
            if (iCollectClickListener == null) {
                return;
            }
            iCollectClickListener.gq(ICollectClickListener.ToMoreEnterMethod.DRAG_ON_START);
        }
    }

    public static final void onScrolled$1(ASListenerS0S0200000_6 aSListenerS0S0200000_6, RecyclerView recyclerView, int i, int i2) {
        SingleListDrawFragment singleListDrawFragment;
        C286060B2z c286060B2z;
        long jLJFF;
        AbstractC285920B2l abstractC285920B2l;
        C2284211EMe c2284211EMe;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        int itemCount = ((CenterScrollLayoutManager) aSListenerS0S0200000_6.l0).getItemCount();
        int iFindLastVisibleItemPosition = ((CenterScrollLayoutManager) aSListenerS0S0200000_6.l0).findLastVisibleItemPosition();
        if (iFindLastVisibleItemPosition > 0 && iFindLastVisibleItemPosition >= itemCount - 3 && (c286060B2z = (singleListDrawFragment = (SingleListDrawFragment) aSListenerS0S0200000_6.l1).g) != null && !c286060B2z.h) {
            NextLiveData<Long> nextLiveData = c286060B2z.b;
            if (nextLiveData != null) {
                C286050B2y c286050B2y = singleListDrawFragment.e;
                if (c286050B2y != null && (abstractC285920B2l = c286050B2y.d) != null && (c2284211EMe = abstractC285920B2l.LIZ) != null) {
                    jLJFF = c2284211EMe.LJFF();
                } else {
                    jLJFF = -1;
                }
                nextLiveData.setValue(Long.valueOf(jLJFF));
            }
            C286060B2z c286060B2z2 = ((SingleListDrawFragment) aSListenerS0S0200000_6.l1).g;
            if (c286060B2z2 != null) {
                c286060B2z2.h = true;
            }
        }
    }
}
