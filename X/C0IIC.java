package X;

import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0IIC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IIC extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0IIC(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraverseProcessor >>> visit view  exception = ");
        sb.append(th.getMessage());
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
    }
}
