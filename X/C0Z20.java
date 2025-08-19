package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Z20, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z20 extends C0Z54<SearchLiveModel> {
    @Override // X.C0Z54, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        super.onSuccess();
        if (((AbstractC1023460cdB) this.mModel).getListQueryType() == 4 && ((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
            ((C0XH9) this.mView).showLoadEmpty();
        }
    }

    public C0Z20(final C897300Z1x c897300Z1x) {
        if (c897300Z1x != null) {
            MutableLiveData<Integer> mutableLiveData = SearchStateViewModel.Yk1(c897300Z1x.getActivity()).searchState;
            SearchObserver searchObserver = new SearchObserver();
            searchObserver.LIZ(new SearchStateListener() { // from class: X.0Z24
                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final /* synthetic */ void LIZIZ() {
                    SearchStateListener.CC.$default$onPageHidden(this);
                }

                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final /* synthetic */ void onPageResume() {
                    SearchStateListener.CC.$default$onPageResume(this);
                }

                @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
                public final void LIZ(boolean z) {
                    C897300Z1x c897300Z1x2 = c897300Z1x;
                    if (z) {
                        if (c897300Z1x2.T1 && (c897300Z1x2.OV() instanceof C882840YdT)) {
                            BaseAdapter<SearchLiveStruct> baseAdapterOV = c897300Z1x2.OV();
                            Intrinsics.checkNotNull(baseAdapterOV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.live.SearchLiveAdapter");
                            ((C882840YdT) baseAdapterOV).onResume();
                            return;
                        }
                        return;
                    }
                    if (!c897300Z1x2.T1 || !(c897300Z1x2.OV() instanceof C882840YdT)) {
                        return;
                    }
                    BaseAdapter<SearchLiveStruct> baseAdapterOV2 = c897300Z1x2.OV();
                    Intrinsics.checkNotNull(baseAdapterOV2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.live.SearchLiveAdapter");
                    ((C882840YdT) baseAdapterOV2).onPause();
                }
            });
            mutableLiveData.observe(c897300Z1x, searchObserver);
        }
    }

    @Override // X.C0Z54, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) throws JSONException {
        super.onFailed(exc);
        if ((exc instanceof SearchLiveModel.FirstPageRecommendLiveLoadException) && ((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
            ((C0XH9) this.mView).showLoadEmpty();
        }
        if (((AbstractC1023460cdB) this.mModel).getListQueryType() == 1) {
            C0Z2L.LIZJ();
        }
    }
}
