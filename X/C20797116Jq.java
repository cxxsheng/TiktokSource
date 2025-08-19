package X;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.ss.android.ugc.aweme.poi.search.model.SearchPoiRequest;

/* renamed from: X.16Jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20797116Jq extends BaseListPresenter<C20796616Jl> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        if (objArr.length > 1 && ((SearchPoiRequest) objArr[1]).getForceFinishLastRequest()) {
            C20796616Jl c20796616Jl = (C20796616Jl) getModel();
            ListenableFuture<SearchPOI> listenableFuture = c20796616Jl.g;
            if (listenableFuture != null && !listenableFuture.isCancelled() && !c20796616Jl.g.isDone()) {
                c20796616Jl.g.cancel(true);
            }
            c20796616Jl.resetLoadingStatus(null);
        }
        return super.sendRequest(objArr);
    }
}
