package X;

import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Gn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430140Gn3 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C430130Gn2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C430140Gn3(CoroutineExceptionHandler.Key key, C430130Gn2 c430130Gn2) {
        super(key);
        this.a = c430130Gn2;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        PandaLog.LIZIZ(FunctoolsKt.LIZIZ(this.a), th.getMessage());
    }
}
