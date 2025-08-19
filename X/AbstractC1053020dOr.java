package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1053020dOr {
    public final String LIZ;
    public final String LIZIZ;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('-');
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC1053020dOr(String event, String sessionId) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = event;
        this.LIZIZ = sessionId;
    }
}
