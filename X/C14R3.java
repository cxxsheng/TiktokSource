package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14R3, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14R3 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14R3) {
            return CheckNpe.checkEqual(((C14R3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectionGoodQueryParam:%s,%s,%s,%s", LIZ());
    }

    public C14R3(int i, int i2, String guestUid) {
        Intrinsics.checkNotNullParameter(guestUid, "guestUid");
        this.LIZ = i;
        this.LIZIZ = 20;
        this.LIZJ = i2;
        this.LIZLLL = guestUid;
    }
}
