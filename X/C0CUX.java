package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUX, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CUX extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C0CUX() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CUX)) {
            return false;
        }
        C0CUX c0cux = (C0CUX) obj;
        return this.LIZ == c0cux.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cux.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CannotFindPackError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CUX(int i) {
        this.LIZ = -37;
        this.LIZIZ = "cannot find pack by uuid";
    }
}
