package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568500MBh<DATA> {
    public final DATA LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C568500MBh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C568500MBh)) {
            return false;
        }
        C568500MBh c568500MBh = (C568500MBh) obj;
        return Intrinsics.areEqual(this.LIZ, c568500MBh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c568500MBh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c568500MBh.LIZJ);
    }

    public final int hashCode() {
        DATA data = this.LIZ;
        return ((((data == null ? 0 : data.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Page(data=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", displayName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C568500MBh(String name, Object obj) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = obj;
        this.LIZIZ = name;
        this.LIZJ = name;
    }
}
