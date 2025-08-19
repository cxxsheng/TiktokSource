package X;

import android.util.Log;
import com.ss.android.ugc.aweme.familiar.notice.utils.FakeFamiliarDotHelper;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0EuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383620EuD extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C383620EuD(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        CoroutineScope coroutineScope = FakeFamiliarDotHelper.LIZ;
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        FakeFamiliarDotHelper.LIZ(stackTraceString);
    }
}
