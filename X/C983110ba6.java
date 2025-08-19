package X;

import Y.ASListenerS14S0100000_23;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ba6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983110ba6 extends AbstractC982700bZR implements InterfaceC982730bZU {
    public boolean j;
    public final List<RecyclerView.OnScrollListener> k;

    @Override // X.InterfaceC982730bZU
    public final void LJJJLL() {
        MutableLiveData<Integer> mutableLiveData;
        C982690bZQ c982690bZQ = this.a;
        C984610bcW c984610bcW = c982690bZQ.LJIIL;
        if (c984610bcW != null && (mutableLiveData = c984610bcW.b) != null) {
            mutableLiveData.setValue(Integer.valueOf(c982690bZQ.LJI));
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null && (recyclerView2 = c2Feed.getRecyclerView()) != null) {
            recyclerView2.addOnScrollListener(new ASListenerS14S0100000_23(this, 2));
        }
        for (RecyclerView.OnScrollListener onScrollListener : this.k) {
            C2Feed c2Feed2 = this.a.LJIILJJIL;
            if (c2Feed2 != null && (recyclerView = c2Feed2.getRecyclerView()) != null) {
                recyclerView.addOnScrollListener(onScrollListener);
            }
        }
        ((ArrayList) this.k).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C983110ba6(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new ArrayList();
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LIZLLL(NearbyC2FeedData<?> data) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        C982690bZQ c982690bZQ = this.a;
        C984610bcW c984610bcW = c982690bZQ.LJIIL;
        if (c984610bcW != null && (mutableLiveData = c984610bcW.a) != null) {
            mutableLiveData.setValue(Integer.valueOf(c982690bZQ.LJI));
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJI(C973470bKY data) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        C982690bZQ c982690bZQ = this.a;
        C984610bcW c984610bcW = c982690bZQ.LJIIL;
        if (c984610bcW != null && (mutableLiveData = c984610bcW.a) != null) {
            mutableLiveData.setValue(Integer.valueOf(c982690bZQ.LJI));
        }
    }

    @Override // X.InterfaceC982730bZU
    public final void LJLZ(RecyclerView.OnScrollListener listener) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(listener);
        } else {
            ((ArrayList) this.k).add(listener);
        }
    }
}
