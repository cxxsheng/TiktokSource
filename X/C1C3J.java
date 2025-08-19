package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1C3J, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C3J {
    public final String LIZ;
    public final SchemaInfo LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1C3J) {
            return CheckNpe.checkEqual(((C1C3J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiSchemaResult:%s,%s", LIZ());
    }

    public C1C3J(String str, SchemaInfo schemaInfo) {
        this.LIZ = str;
        this.LIZIZ = schemaInfo;
    }
}
