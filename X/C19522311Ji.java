package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11Ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19522311Ji {
    public final long LIZ = 16;
    public final long LIZIZ = 30;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19522311Ji) {
            return CheckNpe.checkEqual(((C19522311Ji) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoFrameBalancer$Threshold:%s,%s", LIZ());
    }
}
