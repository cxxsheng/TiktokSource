package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedPresenter;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import org.json.JSONException;

/* renamed from: X.0Z2M, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2M extends SearchGeneralFeedPresenter<SearchGeneralFeedModel> {
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedPresenter, X.C0Z50, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        super.onSuccess();
        T t2 = this.mModel;
        if (((AbstractC888670Yms) t2).a == 4 && ((AbstractC888670Yms) t2).isDataEmpty()) {
            ((C0Z51) this.mView).showLoadEmpty();
        }
    }

    public C0Z2M(CachalotContext cachalotContext) {
        super(cachalotContext);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedPresenter, X.C0Z50, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) throws JSONException {
        super.onFailed(exc);
        if (((AbstractC888670Yms) this.mModel).a == 1) {
            C0Z2L.LIZJ();
        }
    }
}
