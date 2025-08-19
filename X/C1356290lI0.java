package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lI0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1356290lI0 {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1356290lI0) {
            return CheckNpe.checkEqual(((C1356290lI0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletCinemaListEnableScrollEvent:%s,%s", LIZ());
    }

    public C1356290lI0(boolean z, String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = z;
        this.LIZIZ = pageName;
    }
}
