package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0USI, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USI {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PackageInfo:%s", this.LIZ);
    }

    public C0USI(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = version;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0USI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0USI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
