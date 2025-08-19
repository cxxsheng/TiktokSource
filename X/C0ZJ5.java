package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.tab.ISearchCommodityTabViewModel;

/* renamed from: X.0ZJ5, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJ5 extends ViewModel implements ISearchCommodityTabViewModel {
    public final NextLiveData<Integer> a = new NextLiveData<>();
    public final NextLiveData<Integer> b = new NextLiveData<>();

    @Override // com.ss.android.ugc.aweme.discover.tab.ISearchCommodityTabViewModel
    public final NextLiveData YM() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.discover.tab.ISearchCommodityTabViewModel
    public final MutableLiveData getFirstTabRefreshStatus() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.discover.tab.ISearchCommodityTabViewModel
    public final void Te(int i) {
        this.a.postValue(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.discover.tab.ISearchCommodityTabViewModel
    public final void setFirstTabRefreshStatus(int i) {
        this.b.postValue(Integer.valueOf(i));
    }
}
