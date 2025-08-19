package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.05cJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1432005cJ {
    public C1432005cJ() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{null, Boolean.FALSE, null, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1432005cJ) {
            return CheckNpe.checkEqual(((C1432005cJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExtendedCommonItemView$ExtendItemData:%s,%s,%s,%s", LIZ());
    }
}
