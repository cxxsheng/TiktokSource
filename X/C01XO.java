package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XO<T> {
    public final T LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01XO)) {
            return false;
        }
        C01XO c01xo = (C01XO) obj;
        return Intrinsics.areEqual(this.LIZ, c01xo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01xo.LIZIZ) && this.LIZJ == c01xo.LIZJ;
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        return ((((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(data=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", code=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01XO(int i, Object obj, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = obj;
        this.LIZIZ = message;
        this.LIZJ = i;
    }
}
