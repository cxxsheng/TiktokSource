package X;

import com.bytedance.bpea.basics.CertContext;
import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iCU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237550iCU {
    public final CertContext LIZIZ;
    public final C1237560iCV LIZLLL;
    public C963370b4G LIZ = null;
    public PrivacyEvent LIZJ = null;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1237550iCU) {
            return CheckNpe.checkEqual(((C1237550iCU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiControlHolder$TransformInfo:%s,%s,%s,%s", LIZ());
    }

    public C1237550iCU(CertContext certContext, C1237560iCV c1237560iCV) {
        this.LIZIZ = certContext;
        this.LIZLLL = c1237560iCV;
    }
}
