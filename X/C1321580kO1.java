package X;

import Y.AContinuationS676S0100000_28;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.api.SearchApi;

/* renamed from: X.0kO1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321580kO1 extends ViewModel {
    public final NextLiveData<C1321550kNy<AbstractC1321560kNz>> a = new NextLiveData<>();
    public final NextLiveData<C1321550kNy<AbstractC1321560kNz>> b = new NextLiveData<>();

    public final void Yk1(int i, String str, String str2, boolean z) {
        if (z) {
            SearchApi.LJII(i, str, str2).continueWith(new AContinuationS676S0100000_28(this, 2), Task.UI_THREAD_EXECUTOR);
        } else {
            SearchApi.LJII(i, str, str2).continueWith(new AContinuationS676S0100000_28(this, 3), Task.UI_THREAD_EXECUTOR);
        }
    }
}
