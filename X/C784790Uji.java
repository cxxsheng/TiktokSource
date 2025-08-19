package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784790Uji {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C784790Uji) {
            return CheckNpe.checkEqual(((C784790Uji) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnResponseBackParams:%s,%s,%s", LIZ());
    }

    public C784790Uji(String uniqueKey, int i, int i2) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
