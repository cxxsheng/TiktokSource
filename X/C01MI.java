package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MI {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01MI)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallImagePrefetchParams(imageUrls=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
