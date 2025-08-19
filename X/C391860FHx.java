package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391860FHx<T> {
    public final T LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C391860FHx)) {
            return false;
        }
        C391860FHx c391860FHx = (C391860FHx) obj;
        return Intrinsics.areEqual(this.LIZ, c391860FHx.LIZ) && this.LIZIZ == c391860FHx.LIZIZ && this.LIZJ == c391860FHx.LIZJ && Intrinsics.areEqual(this.LIZLLL, c391860FHx.LIZLLL);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        return ((((((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Range(item=");
        sb.append(this.LIZ);
        sb.append(", start=");
        sb.append(this.LIZIZ);
        sb.append(", end=");
        sb.append(this.LIZJ);
        sb.append(", tag=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C391860FHx(int i, int i2, Object obj) {
        this(i, i2, "", obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C391860FHx(int i, int i2, String str, Object obj) {
        this.LIZ = obj;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str;
        if (i <= i2) {
            return;
        }
        "Reversed range is not supported".toString();
        throw new IllegalArgumentException("Reversed range is not supported");
    }
}
