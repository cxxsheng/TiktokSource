package X;

import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0EcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372550EcM extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C372550EcM(CoroutineExceptionHandler.Key key, String str) {
        super(key);
        this.a = str;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        String str = this.a;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        RelationLog.LIZ(str, message);
    }
}
