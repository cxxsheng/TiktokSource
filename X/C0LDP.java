package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LDP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LDP {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LDP)) {
            return false;
        }
        C0LDP c0ldp = (C0LDP) obj;
        return Intrinsics.areEqual(this.LIZ, c0ldp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ldp.LIZIZ) && this.LIZJ == c0ldp.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvertUriResult(path=");
        sb.append(this.LIZ);
        sb.append(", method=");
        sb.append(this.LIZIZ);
        sb.append(", hasCopy=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LDP(String str, String method, boolean z) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = str;
        this.LIZIZ = method;
        this.LIZJ = z;
    }
}
