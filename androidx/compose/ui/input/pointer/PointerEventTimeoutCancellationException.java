package androidx.compose.ui.input.pointer;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CancellationException;

/* loaded from: classes54.dex */
public final class PointerEventTimeoutCancellationException extends CancellationException {
    public static final int $stable = 0;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PointerEventTimeoutCancellationException(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timed out waiting for ");
        sb.append(j);
        sb.append(" ms");
        super(StringBuilderCache.release(sb));
    }
}
