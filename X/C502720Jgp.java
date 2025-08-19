package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Jgp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502720Jgp extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C855560XaZ a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C502720Jgp(CoroutineExceptionHandler.Key key, C855560XaZ c855560XaZ) {
        super(key);
        this.a = c855560XaZ;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        String str = this.a.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exception occur in coroutineScopeIO ");
        sb.append(th.getMessage());
        ALog.e(str, StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
    }
}
