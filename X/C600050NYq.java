package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600050NYq {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C600050NYq) {
            return CheckNpe.checkEqual(((C600050NYq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreDownloadInfoEntity:%s,%s", LIZ());
    }

    public C600050NYq(String cdnUrl, String version) {
        Intrinsics.checkNotNullParameter(cdnUrl, "cdnUrl");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = cdnUrl;
        this.LIZIZ = version;
    }
}
