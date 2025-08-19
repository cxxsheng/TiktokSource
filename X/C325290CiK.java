package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325290CiK {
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
        if (obj instanceof C325290CiK) {
            return CheckNpe.checkEqual(((C325290CiK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Record:%s,%s,%s", LIZ());
    }

    public C325290CiK(String productId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.LIZ = productId;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
