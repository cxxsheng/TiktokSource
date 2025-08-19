package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k3J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308740k3J {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1308740k3J) {
            return CheckNpe.checkEqual(((C1308740k3J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EyeRemindMobBean:%s,%s,%s,%s", LIZ());
    }

    public C1308740k3J(String enterFrom, int i, int i2, String gId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(gId, "gId");
        this.LIZ = enterFrom;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = gId;
    }
}
