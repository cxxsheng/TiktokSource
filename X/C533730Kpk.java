package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneSearchPageViewModel;
import com.ss.android.ugc.aweme.music.network.bean.SearchMusic;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Kpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533730Kpk extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneSearchPageViewModel a;
    public final /* synthetic */ long b;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel = this.a;
        xrRingToneSearchPageViewModel.d = false;
        xrRingToneSearchPageViewModel.c = 0;
        MutableLiveData<List<SearchMusic>> mutableLiveData = xrRingToneSearchPageViewModel.g;
        List<SearchMusic> value = mutableLiveData.getValue();
        if (value == null) {
            value = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableLiveData.setValue(value);
        XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel2 = this.a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        xrRingToneSearchPageViewModel2.getClass();
        XrRingToneSearchPageViewModel.Yk1(0, jCurrentTimeMillis);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533730Kpk(CoroutineExceptionHandler.Key key, XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel, long j) {
        super(key);
        this.a = xrRingToneSearchPageViewModel;
        this.b = j;
    }
}
