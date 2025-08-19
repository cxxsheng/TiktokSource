package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.091D, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C091D {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C091D) {
            return CheckNpe.checkEqual(((C091D) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloudAlbumSettingEvent:%s", LIZ());
    }

    public C091D(boolean z) {
        this.LIZ = z;
    }
}
