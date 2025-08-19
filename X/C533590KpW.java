package X;

import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHistoryPageViewModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0KpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533590KpW extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneHistoryPageViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533590KpW(CoroutineExceptionHandler.Key key, XrRingToneHistoryPageViewModel xrRingToneHistoryPageViewModel) {
        super(key);
        this.a = xrRingToneHistoryPageViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRingToneHistoryPageViewModel xrRingToneHistoryPageViewModel = this.a;
        xrRingToneHistoryPageViewModel.d = false;
        xrRingToneHistoryPageViewModel.e = 0;
        xrRingToneHistoryPageViewModel.Zk1(CollectionsKt__CollectionsKt.emptyList(), true);
    }
}
