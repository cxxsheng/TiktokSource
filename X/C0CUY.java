package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CUY extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C0CUY() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CUY)) {
            return false;
        }
        C0CUY c0cuy = (C0CUY) obj;
        return this.LIZ == c0cuy.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cuy.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateCoreApiError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CUY(int i) {
        this.LIZ = -28;
        this.LIZIZ = "infini GenericTemplateCoreApiError is null";
    }
}
