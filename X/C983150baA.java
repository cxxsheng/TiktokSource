package X;

import Y.ASListenerS14S0100000_23;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983150baA extends AbstractC982660bZN implements InterfaceC982730bZU {
    public boolean h;
    public final List<RecyclerView.OnScrollListener> i;
    public int j;

    @Override // X.InterfaceC982730bZU
    public final void LJJJLL() {
        MutableLiveData<Integer> mutableLiveData;
        C982670bZO c982670bZO = this.a;
        C984610bcW c984610bcW = c982670bZO.LJIIJ;
        if (c984610bcW != null && (mutableLiveData = c984610bcW.b) != null) {
            mutableLiveData.setValue(Integer.valueOf(c982670bZO.LJFF));
        }
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        InterfaceC991760bo3 scrollStrategy;
        GuessLikeRecyclerView recyclerView;
        GuessLikeRecyclerView recyclerView2;
        GuessLikeRecyclerView recyclerView3;
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null && (recyclerView3 = interfaceC982810bZc.getRecyclerView()) != null) {
            scrollStrategy = recyclerView3.getScrollStrategy();
        } else {
            scrollStrategy = null;
        }
        if (scrollStrategy instanceof C984720bch) {
            ((C984720bch) scrollStrategy).g = new InterfaceC985460bdt() { // from class: X.0ba9
                @Override // X.InterfaceC985460bdt
                public final void LIZJ() {
                    C983130ba8 c983130ba8;
                    GuessLikeRecyclerView recyclerView4;
                    InterfaceC983120ba7 interfaceC983120ba7;
                    C983150baA c983150baA = this.LIZ;
                    if (c983150baA.j == 0) {
                        InterfaceC982810bZc interfaceC982810bZc2 = c983150baA.a.LJIIL;
                        if (interfaceC982810bZc2 != null && (recyclerView4 = interfaceC982810bZc2.getRecyclerView()) != null && (interfaceC983120ba7 = this.LIZ.a.LIZ.LJIILJJIL) != null) {
                            interfaceC983120ba7.onScrollStateChanged(recyclerView4, 0);
                        }
                        C982670bZO c982670bZO = this.LIZ.a;
                        if (c982670bZO != null && (c983130ba8 = c982670bZO.LJII) != null) {
                            c983130ba8.Yk1(c982670bZO.LJFF, 0);
                        }
                    }
                }
            };
        }
        InterfaceC982810bZc interfaceC982810bZc2 = this.a.LJIIL;
        if (interfaceC982810bZc2 != null && (recyclerView2 = interfaceC982810bZc2.getRecyclerView()) != null) {
            recyclerView2.addOnScrollListener(new ASListenerS14S0100000_23(this, 3));
        }
        for (RecyclerView.OnScrollListener onScrollListener : this.i) {
            InterfaceC982810bZc interfaceC982810bZc3 = this.a.LJIIL;
            if (interfaceC982810bZc3 != null && (recyclerView = interfaceC982810bZc3.getRecyclerView()) != null) {
                recyclerView.addOnScrollListener(onScrollListener);
            }
        }
        ((ArrayList) this.i).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C983150baA(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.i = new ArrayList();
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LIZLLL(NearbyC2FeedData<?> data) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        C982670bZO c982670bZO = this.a;
        C984610bcW c984610bcW = c982670bZO.LJIIJ;
        if (c984610bcW != null && (mutableLiveData = c984610bcW.a) != null) {
            mutableLiveData.setValue(Integer.valueOf(c982670bZO.LJFF));
        }
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJI(C973470bKY data) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        C982670bZO c982670bZO = this.a;
        C984610bcW c984610bcW = c982670bZO.LJIIJ;
        if (c984610bcW != null && (mutableLiveData = c984610bcW.a) != null) {
            mutableLiveData.setValue(Integer.valueOf(c982670bZO.LJFF));
        }
    }

    @Override // X.InterfaceC982730bZU
    public final void LJLZ(RecyclerView.OnScrollListener listener) {
        GuessLikeRecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null && (recyclerView = interfaceC982810bZc.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(listener);
        } else {
            ((ArrayList) this.i).add(listener);
        }
    }
}
