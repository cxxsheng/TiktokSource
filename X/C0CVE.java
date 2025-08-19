package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CVE {
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CVE) && Intrinsics.areEqual(this.LIZ, ((C0CVE) obj).LIZ);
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
        sb.append("NLEDataSession(nleData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CVE() {
        this(null);
    }

    public C0CVE(String str) {
        this.LIZ = str;
    }
}
