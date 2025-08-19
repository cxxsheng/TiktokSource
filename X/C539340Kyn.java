package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539340Kyn {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C539340Kyn() {
        this(false, (int) (0 == true ? 1 : 0), 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C539340Kyn) {
            return CheckNpe.checkEqual(((C539340Kyn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FaceCheckResult:%s,%s,%s", LIZ());
    }

    public C539340Kyn(boolean z, int i, String failTips) {
        Intrinsics.checkNotNullParameter(failTips, "failTips");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = failTips;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C539340Kyn(boolean z, int i, int i2) {
        String str;
        z = (i2 & 1) != 0 ? false : z;
        i = (i2 & 2) != 0 ? -1 : i;
        if ((i2 & 4) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(z, i, str);
    }
}
