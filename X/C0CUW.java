package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUW, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CUW extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C0CUW() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CUW)) {
            return false;
        }
        C0CUW c0cuw = (C0CUW) obj;
        return this.LIZ == c0cuw.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cuw.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyConfigNullError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CUW(int i) {
        this.LIZ = -24;
        this.LIZIZ = "applyConfig is null";
    }
}
