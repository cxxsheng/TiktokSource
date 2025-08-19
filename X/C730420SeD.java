package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730420SeD {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C730420SeD) && Intrinsics.areEqual(this.LIZ, ((C730420SeD) obj).LIZ);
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
        sb.append("FontData(fontFileName=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C730420SeD() {
        this(null);
    }

    public C730420SeD(String str) {
        this.LIZ = str;
    }
}
