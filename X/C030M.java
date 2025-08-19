package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030M, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030M {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C030M)) {
            return false;
        }
        C030M c030m = (C030M) obj;
        return Intrinsics.areEqual(this.LIZ, c030m.LIZ) && this.LIZIZ == c030m.LIZIZ && Intrinsics.areEqual(this.LIZJ, c030m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c030m.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreeRideContext(path=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", sequenceName=");
        sb.append(this.LIZJ);
        sb.append(", headers=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C030M(String path, int i, String sequenceName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(sequenceName, "sequenceName");
        this.LIZ = path;
        this.LIZIZ = i;
        this.LIZJ = sequenceName;
        this.LIZLLL = map;
    }
}
