package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.privatedomain.model.PoiVisitStoreAwemeListModel;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.16El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20783616El extends C0Z3R<PoiVisitStoreAwemeListModel, BaseListPresenter<PoiVisitStoreAwemeListModel>> implements InterfaceC1351320l9z, InterfaceC1351280l9v {
    public final FeedParam a;

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        this.mModel.getClass();
        return true;
    }

    @Override // X.InterfaceC1351320l9z
    public final boolean shouldSetRefreshListener() {
        this.mModel.getClass();
        return false;
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        PRESENTER presenter = this.mPresenter;
        if (presenter instanceof C20783716Em) {
            ((C20783716Em) presenter).a = c0z31;
        }
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        PRESENTER presenter = this.mPresenter;
        if (presenter instanceof C20783716Em) {
            ((C20783716Em) presenter).b = true;
        }
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        int i2;
        FeedParam feedParam = this.a;
        if (feedParam != null && feedParam.isMyProfile()) {
            i2 = 1000;
        } else {
            i2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        return i2 + i;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
    public C20783616El(AbstractC1023460cdB abstractC1023460cdB, FeedParam feedParam) {
        this.a = feedParam;
        if (abstractC1023460cdB instanceof PoiVisitStoreAwemeListModel) {
            this.mModel = abstractC1023460cdB;
        } else {
            this.mModel = new PoiVisitStoreAwemeListModel(feedParam.isMyProfile(), feedParam.getUid(), feedParam.getSecUid());
        }
        this.mPresenter = new BaseListPresenter();
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        this.mPresenter.sendRequest(Integer.valueOf(i));
    }
}
