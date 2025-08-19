package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lL6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358210lL6 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1358210lL6) {
            return CheckNpe.checkEqual(((C1358210lL6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IBackgroundPlayableGuideRepository$RequestParams:%s", LIZ());
    }

    public C1358210lL6(boolean z) {
        this.LIZ = z;
    }
}
