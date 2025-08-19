package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;

/* renamed from: X.0u6K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695010u6K extends ViewModel {
    public SeriesFlowVM a;
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        SeriesFlowVM seriesFlowVM = this.a;
        if (seriesFlowVM != null) {
            seriesFlowVM.onCleared();
        }
    }
}
