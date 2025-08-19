package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02R0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02R0 {
    public final String LIZ;
    public final String LIZIZ;
    public final LinkedHashMap<String, C02R0> LIZJ;
    public Long LIZLLL;

    public C02R0() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02R0)) {
            return false;
        }
        C02R0 c02r0 = (C02R0) obj;
        return Intrinsics.areEqual(this.LIZ, c02r0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02r0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02r0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c02r0.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Long l = this.LIZLLL;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TreeNode(name=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(", children=");
        sb.append(this.LIZJ);
        sb.append(", value=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02R0(String name, String path, int i) {
        LinkedHashMap<String, C02R0> children;
        path = (i & 2) != 0 ? name : path;
        if ((i & 4) != 0) {
            children = new LinkedHashMap<>();
        } else {
            children = null;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(children, "children");
        this.LIZ = name;
        this.LIZIZ = path;
        this.LIZJ = children;
        this.LIZLLL = null;
    }
}
