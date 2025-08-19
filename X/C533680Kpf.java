package X;

import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneRecommendPageViewModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Kpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533680Kpf extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneRecommendPageViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533680Kpf(CoroutineExceptionHandler.Key key, XrRingToneRecommendPageViewModel xrRingToneRecommendPageViewModel) {
        super(key);
        this.a = xrRingToneRecommendPageViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRingToneRecommendPageViewModel xrRingToneRecommendPageViewModel = this.a;
        xrRingToneRecommendPageViewModel.d = false;
        xrRingToneRecommendPageViewModel.e = 0;
        xrRingToneRecommendPageViewModel.Zk1(CollectionsKt__CollectionsKt.emptyList(), true);
    }
}
