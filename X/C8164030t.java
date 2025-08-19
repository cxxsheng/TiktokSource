package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8164030t {
    public final String LIZ;

    public C8164030t() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8164030t) && Intrinsics.areEqual(this.LIZ, ((C8164030t) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageTemplateFetcherRequest(name=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C8164030t(int i) {
        this.LIZ = null;
    }
}
