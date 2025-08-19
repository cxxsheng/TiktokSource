package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526290Kdk {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C526290Kdk) {
            return CheckNpe.checkEqual(((C526290Kdk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VersionInfo:%s,%s", LIZ());
    }

    public C526290Kdk(String version, boolean z) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = version;
        this.LIZIZ = z;
    }
}
