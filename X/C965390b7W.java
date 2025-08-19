package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965390b7W {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965390b7W)) {
            return false;
        }
        C965390b7W c965390b7W = (C965390b7W) obj;
        return Intrinsics.areEqual(this.LIZ, c965390b7W.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965390b7W.LIZIZ);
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

    public C965390b7W(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
        this.LIZIZ = null;
    }
}
