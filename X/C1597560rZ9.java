package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rZ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597560rZ9 implements InterfaceC1591640rPb {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C1597560rZ9() {
        this(false, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1597560rZ9) {
            return CheckNpe.checkEqual(((C1597560rZ9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotCommentFeatureConfig:%s,%s", LIZ());
    }

    public C1597560rZ9(boolean z, int i) {
        boolean z2;
        if ((i & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i & 2) != 0 ? false : z;
        this.LIZ = z2;
        this.LIZIZ = z;
    }
}
