package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC797740VAz extends Lifecycle {
    @Override // androidx.lifecycle.Lifecycle
    public final void addObserver(LifecycleObserver p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.Lifecycle
    public final void removeObserver(LifecycleObserver p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }
}
