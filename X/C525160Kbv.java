package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Kbv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525160Kbv extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C525160Kbv(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncScope.exception err: ");
        sb.append(th.getMessage());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        C525150Kbu.LIZIZ("asyncScope", "fallback_report", th);
    }
}
