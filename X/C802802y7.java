package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C802802y7 {
    public C802802y7() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{null, null, 0};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C802802y7) {
            return CheckNpe.checkEqual(((C802802y7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IECMallOpenService$NitaViewConfig:%s,%s,%s", LIZ());
    }
}
