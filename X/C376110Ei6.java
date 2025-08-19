package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Ei6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376110Ei6 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C376110Ei6(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadDefaultData failed: ");
        sb.append(th);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
    }
}
