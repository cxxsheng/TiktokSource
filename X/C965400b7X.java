package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965400b7X {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965400b7X)) {
            return false;
        }
        C965400b7X c965400b7X = (C965400b7X) obj;
        return Intrinsics.areEqual(this.LIZ, c965400b7X.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965400b7X.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadSchemaInfo(schema=");
        sb.append(this.LIZ);
        sb.append(", initData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965400b7X(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
        this.LIZIZ = null;
    }
}
