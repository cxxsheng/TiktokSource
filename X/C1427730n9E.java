package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n9E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427730n9E {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Integer.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1427730n9E) {
            return CheckNpe.checkEqual(((C1427730n9E) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadImageXConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1427730n9E(String hostName, int i, int i2, String accessKeyId, String secretAccessKey, String sessionToken, String serviceId, String traceId) {
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
        Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        this.LIZ = hostName;
        this.LIZIZ = accessKeyId;
        this.LIZJ = secretAccessKey;
        this.LIZLLL = sessionToken;
        this.LJ = serviceId;
        this.LJFF = traceId;
        this.LJI = i;
        this.LJII = i2;
    }
}
