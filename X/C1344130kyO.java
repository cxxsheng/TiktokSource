package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344130kyO extends C0Z3R<C411440Fxz, C1344140kyP> implements InterfaceC1351320l9z {
    public WeakReference<InterfaceC2264641Ddj> a;

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 36000;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final Object getViewModel() {
        MODEL mModel = this.mModel;
        Intrinsics.checkNotNullExpressionValue(mModel, "mModel");
        return mModel;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        return this.mModel.isDataEmpty();
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean isLoading() {
        return this.mPresenter.isLoading();
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return !this.mModel.i;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadMore() {
        return !this.mModel.j;
    }

    @Override // X.InterfaceC1351320l9z
    public final boolean shouldSetRefreshListener() {
        C411440Fxz c411440Fxz = this.mModel;
        if (c411440Fxz != null) {
            return c411440Fxz.i;
        }
        return true;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void unInit() {
        this.mPresenter.unBindView();
        this.mPresenter.unBindModel();
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        super.bindView(detailFragmentPanel);
        this.a = new WeakReference<>(detailFragmentPanel);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, X.0kyP] */
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.mModel = new C411440Fxz();
        this.mPresenter = new BaseListPresenter<C411440Fxz>() { // from class: X.0kyP
            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ
            public final void showLoading() {
            }

            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                T t2 = this.mModel;
                if (t2 != 0 && this.mView != 0) {
                    int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
                    if (listQueryType != 1) {
                        if (listQueryType != 2) {
                            if (listQueryType == 4) {
                                C0XH9 c0xh9 = (C0XH9) this.mView;
                                T t3 = this.mModel;
                                c0xh9.onLoadMoreResult(((C411440Fxz) t3).g, ((C411440Fxz) t3).j);
                                return;
                            }
                            return;
                        }
                        C0XH9 c0xh92 = (C0XH9) this.mView;
                        T t4 = this.mModel;
                        c0xh92.onLoadLatestResult(((C411440Fxz) t4).g, ((C411440Fxz) t4).i);
                        return;
                    }
                    if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                        ((C0XH9) this.mView).showLoadEmpty();
                        return;
                    }
                    C0XH9 c0xh93 = (C0XH9) this.mView;
                    T t5 = this.mModel;
                    c0xh93.onRefreshResult(((C411440Fxz) t5).g, ((C411440Fxz) t5).j);
                }
            }
        };
        return true;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        WeakReference<InterfaceC2264641Ddj> weakReference;
        InterfaceC2264641Ddj interfaceC2264641Ddj;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (1 == i && (weakReference = this.a) != null && (interfaceC2264641Ddj = weakReference.get()) != null && (activity = interfaceC2264641Ddj.getFragment().getActivity()) != null) {
            activity.getIntent();
        }
        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam);
    }
}
