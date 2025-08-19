package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776840USp {
    public final int LIZ;
    public final int LIZJ;
    public final int LIZIZ = 20;
    public final int LIZLLL = 28;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776840USp) {
            return CheckNpe.checkEqual(((C776840USp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvatarTagUI:%s,%s,%s,%s", LIZ());
    }

    public C776840USp(int i, int i2) {
        this.LIZ = i;
        this.LIZJ = i2;
    }
}
