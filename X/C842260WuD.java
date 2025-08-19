package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842260WuD {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C842260WuD) {
            return CheckNpe.checkEqual(((C842260WuD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GestureGuide:%s", LIZ());
    }

    public C842260WuD(boolean z) {
        this.LIZ = z;
    }
}
