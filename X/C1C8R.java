package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Objects;

/* renamed from: X.1C8R, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C8R {
    public C1C3J LIZ;
    public C19900012mp LIZIZ;
    public final C1C8U LIZJ = new C1C8U();
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1C8R) {
            return CheckNpe.checkEqual(((C1C8R) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OneCardSchemaInfo:%s,%s", LIZ());
    }

    public C1C8R(String str, String str2) {
        this.LIZLLL = str;
        this.LJ = str2;
        new LinkedHashMap();
    }
}
