package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0X7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847730X7g {
    public final int LIZ;
    public final int LIZIZ = 1;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C847730X7g) {
            return CheckNpe.checkEqual(((C847730X7g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EzListOptimizeConfig:%s,%s", LIZ());
    }

    public C847730X7g(int i) {
        this.LIZ = i;
    }
}
