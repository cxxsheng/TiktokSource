package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11A7, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11A7 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11A7) {
            return CheckNpe.checkEqual(((C11A7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SchemeOpenResult:%s,%s,%s", LIZ());
    }

    public C11A7(String scheme, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        this.LIZ = scheme;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
