package X;

import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.08wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2322808wh extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ CancellableContinuation a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2322808wh(CoroutineExceptionHandler.Key key, CancellableContinuationImpl cancellableContinuationImpl) {
        super(key);
        this.a = cancellableContinuationImpl;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        CancellableContinuation cancellableContinuation = this.a;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Result.m1866constructorimpl(listEmptyList);
        cancellableContinuation.resumeWith(listEmptyList);
    }
}
