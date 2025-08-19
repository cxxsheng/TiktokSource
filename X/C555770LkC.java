package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555770LkC {
    public static final /* synthetic */ int LIZIZ = 0;
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C555770LkC) {
            return CheckNpe.checkEqual(((C555770LkC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestPoolConfig:%s", LIZ());
    }

    public C555770LkC() {
        this(false);
    }

    public C555770LkC(boolean z) {
        this.LIZ = z;
    }
}
