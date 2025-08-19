package X;

import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHotPageViewModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Kpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533650Kpc extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneHotPageViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533650Kpc(CoroutineExceptionHandler.Key key, XrRingToneHotPageViewModel xrRingToneHotPageViewModel) {
        super(key);
        this.a = xrRingToneHotPageViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRingToneHotPageViewModel xrRingToneHotPageViewModel = this.a;
        xrRingToneHotPageViewModel.d = false;
        xrRingToneHotPageViewModel.e = 0;
        xrRingToneHotPageViewModel.Zk1(CollectionsKt__CollectionsKt.emptyList(), true);
    }
}
