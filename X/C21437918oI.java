package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18oI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21437918oI {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public C21437918oI() {
        this(false, null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21437918oI) {
            return CheckNpe.checkEqual(((C21437918oI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadAuthorization:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21437918oI(boolean z, String hostName, String accessKey, String secretKey, String spaceName, String sessionToken, String errMsg, int i) {
        z = (i & 1) != 0 ? false : z;
        hostName = (i & 2) != 0 ? "" : hostName;
        accessKey = (i & 4) != 0 ? "" : accessKey;
        secretKey = (i & 8) != 0 ? "" : secretKey;
        spaceName = (i & 16) != 0 ? "" : spaceName;
        sessionToken = (i & 32) != 0 ? "" : sessionToken;
        errMsg = (i & 64) != 0 ? "" : errMsg;
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ = z;
        this.LIZIZ = hostName;
        this.LIZJ = accessKey;
        this.LIZLLL = secretKey;
        this.LJ = spaceName;
        this.LJFF = sessionToken;
        this.LJI = errMsg;
    }
}
