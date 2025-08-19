package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1988907jw extends AbstractC1764420vuH {
    public final Object[] LIZ() {
        return new Object[]{0, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1988907jw) {
            return CheckNpe.checkEqual(((C1988907jw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VERecordPreInitManager$State$ErrorState:%s,%s", LIZ());
    }
}
