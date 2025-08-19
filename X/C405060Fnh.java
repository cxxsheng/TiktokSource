package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405060Fnh {
    public final int LIZ = 4;
    public final boolean LIZIZ = true;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405060Fnh) {
            return CheckNpe.checkEqual(((C405060Fnh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogShowParam:%s,%s", LIZ());
    }
}
