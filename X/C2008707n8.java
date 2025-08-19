package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07n8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2008707n8 {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2008707n8) {
            return CheckNpe.checkEqual(((C2008707n8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedPanelSelectPos:%s", LIZ());
    }

    public C2008707n8(int i) {
        this.LIZ = i;
    }
}
