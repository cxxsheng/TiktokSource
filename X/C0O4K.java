package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4K, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O4K<T> {
    public final T LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0O4K)) {
            return false;
        }
        C0O4K c0o4k = (C0O4K) obj;
        return Intrinsics.areEqual(this.LIZ, c0o4k.LIZ) && this.LIZIZ == c0o4k.LIZIZ && this.LIZJ == c0o4k.LIZJ && this.LIZLLL == c0o4k.LIZLLL && Intrinsics.areEqual(this.LJ, c0o4k.LJ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        return ((((((((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateInfo(state=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", async=");
        sb.append(this.LIZLLL);
        sb.append(", methodName=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0O4K(int i, int i2, Object obj, boolean z, String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        this.LIZ = obj;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = methodName;
    }
}
