package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FM {
    public C01FM() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.FALSE};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FM) {
            return CheckNpe.checkEqual(((C01FM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallRefreshExtra:%s", LIZ());
    }
}
