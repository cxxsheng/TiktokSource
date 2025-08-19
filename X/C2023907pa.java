package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2023907pa {
    public boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{0L, 0, Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2023907pa) {
            return CheckNpe.checkEqual(((C2023907pa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewReplaceViewModel$ReplaceRecord:%s,%s,%s", LIZ());
    }
}
