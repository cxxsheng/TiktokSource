package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Bpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221161Bpn {
    public final int LIZ;
    public final AbstractC2221171Bpo LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GkFSBlockBuffer$Companion$CacheItem:%s", this.LIZIZ);
    }

    public C2221161Bpn(AbstractC2221171Bpo abstractC2221171Bpo) {
        this.LIZIZ = abstractC2221171Bpo;
        this.LIZ = abstractC2221171Bpo.LIZ();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2221161Bpn)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2221161Bpn) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
