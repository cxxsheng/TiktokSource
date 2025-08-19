package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0BmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302410BmW {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C302410BmW) {
            return CheckNpe.checkEqual(((C302410BmW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PixStartRandomLinkEvent:%s", LIZ());
    }

    public C302410BmW(boolean z) {
        this.LIZ = z;
    }
}
