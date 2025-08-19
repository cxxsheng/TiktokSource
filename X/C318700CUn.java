package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318700CUn extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318700CUn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318700CUn)) {
            return false;
        }
        C318700CUn c318700CUn = (C318700CUn) obj;
        return this.LIZ == c318700CUn.LIZ && Intrinsics.areEqual(this.LIZIZ, c318700CUn.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnknownError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318700CUn(int i) {
        this.LIZ = -9999;
        this.LIZIZ = "unknown error";
    }
}
