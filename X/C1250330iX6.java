package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iX6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250330iX6 {
    public String LIZ;
    public List<String> LIZIZ;
    public final String LIZJ;

    public C1250330iX6() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1250330iX6) {
            return CheckNpe.checkEqual(((C1250330iX6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ParseResult:%s,%s,%s", LIZ());
    }

    public C1250330iX6(List parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.LIZ = null;
        this.LIZIZ = parameters;
        this.LIZJ = null;
    }
}
