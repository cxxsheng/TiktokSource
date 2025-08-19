package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPO {
    public String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public long LIZLLL;

    public C0UPO() {
        this(null, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPO) {
            return CheckNpe.checkEqual(((C0UPO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImgReWriterStatus:%s,%s,%s,%s", LIZ());
    }

    public C0UPO(String originResUrl, int i) {
        String status;
        if ((i & 1) != 0) {
            status = "fail";
        } else {
            status = null;
        }
        originResUrl = (i & 2) != 0 ? "" : originResUrl;
        String offlineResUrl = (i & 4) != 0 ? "" : null;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(originResUrl, "originResUrl");
        Intrinsics.checkNotNullParameter(offlineResUrl, "offlineResUrl");
        this.LIZ = status;
        this.LIZIZ = originResUrl;
        this.LIZJ = offlineResUrl;
        this.LIZLLL = 0L;
    }
}
