package X;

import android.util.Log;
import com.ss.android.ugc.aweme.familiar.utils.FamiliarDelayTask;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0EuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383700EuL extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ FamiliarDelayTask a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C383700EuL(CoroutineExceptionHandler.Key key, FamiliarDelayTask familiarDelayTask) {
        super(key);
        this.a = familiarDelayTask;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        FamiliarDelayTask familiarDelayTask = this.a;
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        familiarDelayTask.getClass();
        C986103ma.LIZ("FamiliarDelayTask", stackTraceString);
    }
}
