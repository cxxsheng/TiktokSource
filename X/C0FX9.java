package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0FX9, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FX9 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0FX9(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMWidgetEditFragment imPetWidgetCoroutineScope error ");
        sb.append(th.getMessage());
        C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("imPetWidgetCoroutineScope error ");
        sb2.append(th.getMessage());
        IMLog.LIZJ(StringBuilderCache.release(sb2));
    }
}
