package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776580URp {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776580URp) {
            return CheckNpe.checkEqual(((C776580URp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyCatAdTrackModel:%s,%s,%s", LIZ());
    }

    public C776580URp() {
        this(false, 0, "");
    }

    public C776580URp(boolean z, int i, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
