package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776710USc {
    public final float LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776710USc) {
            return CheckNpe.checkEqual(((C776710USc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchMultiColumnPercentFocusHittingArea$HittingPercent:%s,%s", LIZ());
    }

    public C776710USc(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
