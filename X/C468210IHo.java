package X;

import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0IHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468210IHo extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C468210IHo(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentCoroutineScope exception ");
        sb.append(th.getMessage());
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
    }
}
