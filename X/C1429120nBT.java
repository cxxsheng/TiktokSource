package X;

import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nBT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429120nBT {
    public final IBaseSchemaHandler<?> LIZ;
    public final Class<?> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1429120nBT)) {
            return false;
        }
        C1429120nBT c1429120nBT = (C1429120nBT) obj;
        return Intrinsics.areEqual(this.LIZ, c1429120nBT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1429120nBT.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Class<?> cls = this.LIZIZ;
        return iHashCode + (cls == null ? 0 : cls.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaHandlerData(schemaHandler=");
        sb.append(this.LIZ);
        sb.append(", modelClassType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1429120nBT(IBaseSchemaHandler<?> schemaHandler, Class<?> cls) {
        Intrinsics.checkNotNullParameter(schemaHandler, "schemaHandler");
        this.LIZ = schemaHandler;
        this.LIZIZ = cls;
    }
}
