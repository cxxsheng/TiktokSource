package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RpU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC711930RpU<T> {
    public final void LIZ(String debug) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(": ");
        sb.append(debug);
        StringBuilderCache.release(sb);
    }
}
