package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319010CVs {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319010CVs) && Intrinsics.areEqual(this.LIZ, ((C319010CVs) obj).LIZ);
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
        sb.append("DynamicDisplayConfig(fontScale=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319010CVs() {
        this(null);
    }

    public C319010CVs(String str) {
        this.LIZ = str;
    }
}
