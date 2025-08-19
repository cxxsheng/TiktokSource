package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.16gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20881216gh {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20881216gh) {
            return CheckNpe.checkEqual(((C20881216gh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorLinkMicFinishEvent:%s,%s,%s", LIZ());
    }

    public C20881216gh(int i, boolean z, boolean z2, int i2) {
        z = (i2 & 2) != 0 ? false : z;
        z2 = (i2 & 4) != 0 ? false : z2;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
