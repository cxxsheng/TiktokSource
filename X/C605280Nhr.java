package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nhr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605280Nhr {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C605280Nhr) {
            return CheckNpe.checkEqual(((C605280Nhr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubScribeVO:%s,%s,%s,%s", LIZ());
    }

    public C605280Nhr(String productId, String name, long j, boolean z) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = productId;
        this.LIZIZ = name;
        this.LIZJ = j;
        this.LIZLLL = z;
    }
}
