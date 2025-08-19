package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406320mah extends C0Z3R<C410060Fvl, C1406330mai> implements InterfaceC1351320l9z {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 30000;
    }

    @Override // X.InterfaceC1351320l9z
    public final boolean shouldSetRefreshListener() {
        return true;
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
        return !this.mModel.b;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadMore() {
        return !this.mModel.c;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void unInit() {
        this.mPresenter.unBindView();
        this.mPresenter.unBindModel();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, X.0mai] */
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.mModel = new C410060Fvl();
        this.mPresenter = new BaseListPresenter<C410060Fvl>() { // from class: X.0mai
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
                                c0xh9.onLoadMoreResult(((C410060Fvl) t3).a, ((C410060Fvl) t3).c);
                                return;
                            }
                            return;
                        }
                        C0XH9 c0xh92 = (C0XH9) this.mView;
                        T t4 = this.mModel;
                        c0xh92.onLoadLatestResult(((C410060Fvl) t4).a, ((C410060Fvl) t4).b);
                        return;
                    }
                    if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                        ((C0XH9) this.mView).showLoadEmpty();
                        return;
                    }
                    C0XH9 c0xh93 = (C0XH9) this.mView;
                    T t5 = this.mModel;
                    c0xh93.onRefreshResult(((C410060Fvl) t5).a, ((C410060Fvl) t5).c);
                }
            }
        };
        return true;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam);
    }
}
