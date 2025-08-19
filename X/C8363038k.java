package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;

/* renamed from: X.038k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8363038k {
    public final boolean LIZ;
    public final Set<String> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizExceptionConfig{isEnableUpload=");
        sb.append(this.LIZ);
        sb.append(", sampledLogTypes=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C8363038k(boolean z, Set<String> set) {
        this.LIZ = z;
        this.LIZIZ = set;
    }
}
