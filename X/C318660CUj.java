package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318660CUj extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318660CUj() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318660CUj)) {
            return false;
        }
        C318660CUj c318660CUj = (C318660CUj) obj;
        return this.LIZ == c318660CUj.LIZ && Intrinsics.areEqual(this.LIZIZ, c318660CUj.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TarotNullError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318660CUj(int i) {
        this.LIZ = -32;
        this.LIZIZ = "tarot is null";
    }
}
