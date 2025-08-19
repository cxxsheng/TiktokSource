package X;

import O.O;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Eu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383520Eu3 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C383520Eu3(CoroutineExceptionHandler.Key key, String str) {
        super(key);
        this.a = str;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        String str = this.a;
        if (th != null) {
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(th, O.C("CategoryCoroutine: ", str));
        } else {
            LogLevel logLevel2 = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(O.C("CategoryCoroutine: ", str));
        }
    }
}
