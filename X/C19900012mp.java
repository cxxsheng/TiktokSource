package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12mp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19900012mp {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19900012mp) {
            return CheckNpe.checkEqual(((C19900012mp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MetaSchemaResult:%s,%s,%s", LIZ());
    }

    public C19900012mp(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
