package X;

import io.reactivex.Observer;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.09Gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2386009Gl extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ Observer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2386009Gl(CoroutineExceptionHandler.Key key, BehaviorSubject behaviorSubject) {
        super(key);
        this.a = behaviorSubject;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.onNext(new C09IA(new Exception(th.getMessage())));
    }
}
