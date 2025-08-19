package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aDP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930600aDP {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C930600aDP) {
            return CheckNpe.checkEqual(((C930600aDP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorAttr:%s", LIZ());
    }

    public C930600aDP() {
        this(false);
    }

    public C930600aDP(boolean z) {
        this.LIZ = z;
    }
}
