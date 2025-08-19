package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318600CUd extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318600CUd() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318600CUd)) {
            return false;
        }
        C318600CUd c318600CUd = (C318600CUd) obj;
        return this.LIZ == c318600CUd.LIZ && Intrinsics.areEqual(this.LIZIZ, c318600CUd.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreationDataNullError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318600CUd(int i) {
        this.LIZ = -23;
        this.LIZIZ = "creationData is null";
    }
}
