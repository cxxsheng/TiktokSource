package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318870CVe {
    public String LIZ;

    public C318870CVe() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C318870CVe) && Intrinsics.areEqual(this.LIZ, ((C318870CVe) obj).LIZ);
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
        sb.append("SearchParams(searchId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318870CVe(int i) {
        this.LIZ = null;
    }
}
