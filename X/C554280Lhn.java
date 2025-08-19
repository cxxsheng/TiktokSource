package X;

import Y.AObjectS70S0200000_13;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lhn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C554280Lhn<K extends FlowAwemeSet> implements InterfaceC1351250l9s, InterfaceC1351320l9z {
    public AbstractC554310Lhq<K> a;
    public FragmentActivity b;
    public final TransmitHandler c;
    public AObjectS70S0200000_13 d;
    public InterfaceC2264641Ddj e;
    public boolean f;

    public boolean LIZ(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public int getPageType(int i) {
        return 0;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean inOriginState() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public boolean isDataEmpty() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351320l9z
    public final /* synthetic */ boolean shouldSetRefreshListener() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return this.a;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return !BaseDataFlowViewModel.this.r;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadMore() {
        return !BaseDataFlowViewModel.this.q;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        Boolean value = BaseDataFlowViewModel.this.c.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(BaseDataFlowViewModel.this.e.getValue(), bool) && !Intrinsics.areEqual(BaseDataFlowViewModel.this.f.getValue(), bool)) {
            return false;
        }
        return true;
    }

    public C554280Lhn(AbstractC554310Lhq<K> flowVM) {
        Intrinsics.checkNotNullParameter(flowVM, "flowVM");
        this.a = flowVM;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonDetailOperator_<init>_mainHandler");
        this.c = transmitHandler;
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.e = detailFragmentPanel;
        this.d = new AObjectS70S0200000_13(this, detailFragmentPanel, 12);
        MutableLiveData<K> mutableLiveDataOl1 = this.a.ol1();
        AObjectS70S0200000_13 aObjectS70S0200000_13 = this.d;
        if (aObjectS70S0200000_13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataObserver");
            aObjectS70S0200000_13 = null;
        }
        mutableLiveDataOl1.observeForever(aObjectS70S0200000_13);
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        FragmentActivity activity = owner.getActivity();
        Intrinsics.checkNotNull(activity);
        this.b = activity;
        if (activity != null) {
            C554890Lim.LIZ(activity).a.setValue(Boolean.valueOf(BaseDataFlowViewModel.this.r));
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        AbstractC554310Lhq<K> abstractC554310Lhq = this.a;
        if (!abstractC554310Lhq.a.LIZLLL) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC554310Lhq.nl1()).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((Aweme) next).getAid(), aid)) {
                BaseDataFlowViewModel.El1(this.a, new C554340Lht(i));
                this.a.tl1();
                return true;
            }
            i = i2;
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        HashMap<String, Object> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("feedParam", feedParam), TuplesKt.to("poiType", Integer.valueOf(i2)), TuplesKt.to("isHashTag", Boolean.valueOf(z)));
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    if (this.a.Yk1()) {
                        this.a.rl1(mapHashMapOf);
                        return;
                    } else {
                        this.c.post(new Runnable(this) { // from class: X.0Lhe
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ C554280Lhn<K> a;

                            {
                                this.a = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                C554280Lhn<K> c554280Lhn = this.a;
                                InterfaceC2264641Ddj interfaceC2264641Ddj = c554280Lhn.e;
                                if (interfaceC2264641Ddj != null) {
                                    interfaceC2264641Ddj.onLoadMoreResult(c554280Lhn.a.nl1(), Intrinsics.areEqual(BaseDataFlowViewModel.this.e.getValue(), Boolean.TRUE));
                                }
                            }
                        });
                        return;
                    }
                }
                return;
            }
            if (this.a.Zk1()) {
                this.a.sl1(mapHashMapOf);
                return;
            } else {
                this.c.post(new Runnable(this) { // from class: X.0Lhm
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C554280Lhn<K> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C554280Lhn<K> c554280Lhn = this.a;
                        InterfaceC2264641Ddj interfaceC2264641Ddj = c554280Lhn.e;
                        if (interfaceC2264641Ddj != null) {
                            interfaceC2264641Ddj.onLoadLatestResult(c554280Lhn.a.nl1(), Intrinsics.areEqual(BaseDataFlowViewModel.this.f.getValue(), Boolean.TRUE));
                        }
                    }
                });
                return;
            }
        }
        this.a.qU(mapHashMapOf);
    }
}
