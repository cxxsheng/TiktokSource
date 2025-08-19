package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534570pvY {
    public String LIZ;

    public C1534570pvY() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1534570pvY) && Intrinsics.areEqual(this.LIZ, ((C1534570pvY) obj).LIZ);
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
        sb.append("CopyData(copyText=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1534570pvY(int i) {
        this.LIZ = null;
    }
}
