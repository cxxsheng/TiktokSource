package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0knK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337270knK extends C0Z3R<C1215930hdc, BaseListPresenter<C1215930hdc>> implements InterfaceC1351320l9z {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351320l9z
    public final boolean shouldSetRefreshListener() {
        C1215930hdc c1215930hdc = this.mModel;
        if (c1215930hdc != null) {
            return c1215930hdc.e;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
    public C1337270knK(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof C1215930hdc ? abstractC1023460cdB : null;
        this.mPresenter = new BaseListPresenter();
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.mPresenter.sendRequest(Integer.valueOf(i));
    }
}
