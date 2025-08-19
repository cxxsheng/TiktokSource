package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19517211Hj {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19517211Hj) && Intrinsics.areEqual(this.LIZ, ((C19517211Hj) obj).LIZ);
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
        sb.append("OpenVideoRequestParam(scene=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19517211Hj() {
        this(null);
    }

    public C19517211Hj(String str) {
        this.LIZ = str;
    }
}
