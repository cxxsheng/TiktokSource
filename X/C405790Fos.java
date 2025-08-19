package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405790Fos {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405790Fos) {
            return CheckNpe.checkEqual(((C405790Fos) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomControlConfig:%s", LIZ());
    }

    public C405790Fos() {
        this(false);
    }

    public C405790Fos(boolean z) {
        this.LIZ = z;
    }
}
