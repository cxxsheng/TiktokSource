package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6Z, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T6Z extends AbstractC745490T6a {
    public final WaveException LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" Failed exception:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T6Z(Object sourceTag, WaveException exception, C0T5O happenTime) {
        super(sourceTag, exception, happenTime);
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        this.LIZLLL = exception;
    }
}
