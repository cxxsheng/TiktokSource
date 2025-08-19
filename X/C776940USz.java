package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776940USz {
    public final int LIZ;
    public final int LIZIZ;

    public C776940USz() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776940USz) {
            return CheckNpe.checkEqual(((C776940USz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemVisibleLinearLayoutManager$FadingEdgeLengthParams:%s,%s", LIZ());
    }

    public C776940USz(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
    }
}
