package X;

import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneCollectPageViewModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0KpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533610KpY extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneCollectPageViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533610KpY(CoroutineExceptionHandler.Key key, XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel) {
        super(key);
        this.a = xrRingToneCollectPageViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel = this.a;
        xrRingToneCollectPageViewModel.d = false;
        xrRingToneCollectPageViewModel.e = 0;
        xrRingToneCollectPageViewModel.Zk1(CollectionsKt__CollectionsKt.emptyList(), true);
    }
}
