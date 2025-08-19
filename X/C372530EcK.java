package X;

import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneDetailViewModel;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0EcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372530EcK extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneDetailViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C372530EcK(CoroutineExceptionHandler.Key key, XrRingToneDetailViewModel xrRingToneDetailViewModel) {
        super(key);
        this.a = xrRingToneDetailViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.d.setValue(null);
    }
}
