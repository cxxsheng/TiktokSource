package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Jk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504720Jk3 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C504720Jk3(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2 ; NearbyC2RefreshHandler ;  , track : ");
        sb.append(Log.getStackTraceString(th));
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        new ALambdaS843S0100000_12(th, 27);
    }
}
