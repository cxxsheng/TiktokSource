package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992570bpM {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public String LIZLLL;
    public String LJ;
    public int LJFF;
    public String LJI;

    public /* synthetic */ C992570bpM() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C992570bpM) {
            return CheckNpe.checkEqual(((C992570bpM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ISharkLoader$SharkLoadResult:%s,%s,%s", LIZ());
    }

    public C992570bpM(int i, String schema, int i2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = i;
        this.LIZIZ = schema;
        this.LIZJ = i2;
        this.LIZLLL = "";
        this.LJ = "";
        this.LJI = "";
    }
}
