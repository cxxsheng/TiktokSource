package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hubble.feed.model.C2MiddlePageInnerModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0knC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337190knC extends C0Z3R<C2MiddlePageInnerModel, BaseListPresenter<C2MiddlePageInnerModel>> implements InterfaceC1351320l9z {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351320l9z
    public final boolean shouldSetRefreshListener() {
        if (this.mModel != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
    public C1337190knC(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof C2MiddlePageInnerModel ? abstractC1023460cdB : null;
        this.mPresenter = new BaseListPresenter();
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.mPresenter.sendRequest(Integer.valueOf(i));
    }
}
