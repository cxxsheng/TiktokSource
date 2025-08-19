package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318570CUa extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318570CUa() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318570CUa)) {
            return false;
        }
        C318570CUa c318570CUa = (C318570CUa) obj;
        return this.LIZ == c318570CUa.LIZ && Intrinsics.areEqual(this.LIZIZ, c318570CUa.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyManagerNullError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318570CUa(int i) {
        this.LIZ = -20;
        this.LIZIZ = "apply manager is null";
    }
}
