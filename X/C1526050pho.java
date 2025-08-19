package X;

import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526050pho {
    public final String LIZ;
    public final SchemaModelUnion LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1526050pho)) {
            return false;
        }
        C1526050pho c1526050pho = (C1526050pho) obj;
        return Intrinsics.areEqual(this.LIZ, c1526050pho.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1526050pho.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1526050pho.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SchemaModelUnion schemaModelUnion = this.LIZIZ;
        int iHashCode2 = (iHashCode + (schemaModelUnion == null ? 0 : schemaModelUnion.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(sessionId=");
        sb.append(this.LIZ);
        sb.append(", schemaModelUnion=");
        sb.append(this.LIZIZ);
        sb.append(", userAgent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1526050pho() {
        this(null, null, null);
    }

    public C1526050pho(String str, SchemaModelUnion schemaModelUnion, String str2) {
        this.LIZ = str;
        this.LIZIZ = schemaModelUnion;
        this.LIZJ = str2;
    }
}
