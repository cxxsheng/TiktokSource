package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318620CUf extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318620CUf() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318620CUf)) {
            return false;
        }
        C318620CUf c318620CUf = (C318620CUf) obj;
        return this.LIZ == c318620CUf.LIZ && Intrinsics.areEqual(this.LIZIZ, c318620CUf.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PackUUIDIsEmptyError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318620CUf(int i) {
        this.LIZ = -36;
        this.LIZIZ = "pack uuid is empty";
    }
}
