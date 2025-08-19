package X;

import com.bytedance.live.artist.core.CoreEngine;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.19Jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21562219Jx extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ CoreEngine a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21562219Jx(CoroutineExceptionHandler.Key key, CoreEngine coreEngine) {
        super(key);
        this.a = coreEngine;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.LJIJ.LIZIZ("core coroutine exception", th);
    }
}
