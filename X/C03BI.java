package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03BI, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BI {
    public final String LIZ;
    public final HashMap<String, C03BI> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03BI)) {
            return false;
        }
        C03BI c03bi = (C03BI) obj;
        return Intrinsics.areEqual(this.LIZ, c03bi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03bi.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        HashMap<String, C03BI> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FieldInfo(name=");
        sb.append(this.LIZ);
        sb.append(", subMapping=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03BI(String name, HashMap<String, C03BI> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = map;
    }
}
