package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchSugResponse;
import com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment;
import com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Deque;
import java.util.LinkedList;

/* renamed from: X.0gLM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166170gLM extends C2244551CmQ<C0G80<ECSearchSugResponse>, InterfaceC1166190gLO> implements Observer<ECSearchSugResponse> {
    public final TransmitHandler a;
    public final ECSearchSugViewModel b;
    public long c;
    public final String d;
    public final Deque<C1167020gMj> e;
    public SearchSugRequest f;
    public final RunnableC1166160gLL g;

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        Object data;
        T t2 = this.mModel;
        if (t2 != 0) {
            data = t2.getData();
        } else {
            data = null;
        }
        ((LiveData) this.b.a.getValue()).setValue(data);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        ((LiveData) this.b.a.getValue()).setValue(null);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        ECSearchSugResponse eCSearchSugResponse = (ECSearchSugResponse) obj;
        K k = this.mView;
        if (k != 0) {
            if (eCSearchSugResponse != null) {
                C1972707hK.LIZ.LJII(eCSearchSugResponse.getLogPb(), eCSearchSugResponse.getRequestId());
                ((InterfaceC1166190gLO) this.mView).QL0(eCSearchSugResponse);
                return;
            }
            ((InterfaceC1166190gLO) k).D1();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0gLL] */
    public C1166170gLM(Fragment fragment) {
        Fragment parentFragment;
        ECSearchParam eCSearchParam;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECSearchSugPresenter_<init>_han");
        this.a = transmitHandler;
        this.c = 0L;
        this.d = "";
        this.e = new LinkedList();
        this.g = new Runnable() { // from class: X.0gLL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1166170gLM c1166170gLM = this.a;
                c1166170gLM.sendRequest(c1166170gLM.f);
            }
        };
        if (fragment.getActivity() != null) {
            fragment.getActivity();
            Fragment parentFragment2 = null;
            if (!fragment.isDetached() && (fragment instanceof ECSearchSugFragment)) {
                parentFragment = fragment.getParentFragment();
            } else {
                parentFragment = null;
            }
            ECSearchSugViewModel eCSearchSugViewModelLIZ = C2045007sz.LIZ(parentFragment);
            this.b = eCSearchSugViewModelLIZ;
            ((LiveData) eCSearchSugViewModelLIZ.a.getValue()).observe(fragment, this);
            fragment.getActivity();
            if (!fragment.isDetached() && (fragment instanceof ECSearchSugFragment)) {
                parentFragment2 = fragment.getParentFragment();
            }
            ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(parentFragment2);
            if (eCSearchViewModelLIZ != null && (eCSearchParam = eCSearchViewModelLIZ.j) != null) {
                eCSearchParam.getSearchEnterParam();
            }
        }
        bindModel(new C1167030gMk(this));
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            iCommodityBusinessServiceLIZ.LJIL();
            this.d = "";
        }
    }
}
