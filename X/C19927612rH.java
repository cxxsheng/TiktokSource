package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.net.InetAddress;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12rH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19927612rH {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final List<String> LIZLLL;
    public final List<InetAddress> LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19927612rH) {
            return CheckNpe.checkEqual(((C19927612rH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HttpDnsRecord:%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19927612rH(String host, long j, long j2, List<String> ips, List<? extends InetAddress> addrList, String cip) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(ips, "ips");
        Intrinsics.checkNotNullParameter(addrList, "addrList");
        Intrinsics.checkNotNullParameter(cip, "cip");
        this.LIZ = host;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = ips;
        this.LJ = addrList;
        this.LJFF = cip;
    }
}
