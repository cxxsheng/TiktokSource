package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318680CUl extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318680CUl() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318680CUl)) {
            return false;
        }
        C318680CUl c318680CUl = (C318680CUl) obj;
        return this.LIZ == c318680CUl.LIZ && Intrinsics.areEqual(this.LIZIZ, c318680CUl.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowsPreviewApiError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318680CUl(int i) {
        this.LIZ = -22;
        this.LIZIZ = "infini WindowsPreviewApi is null";
    }
}
