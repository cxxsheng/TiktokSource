package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776150UPy {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776150UPy) {
            return CheckNpe.checkEqual(((C776150UPy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BinderConfigManager$SampleConfig:%s,%s", LIZ());
    }

    public C776150UPy() {
        this(false, false);
    }

    public C776150UPy(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
