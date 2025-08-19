package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C359301Ky {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C359301Ky)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleDownloaderErrorInfo(errorCode=");
        sb.append((Object) null);
        sb.append(", errorException=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
