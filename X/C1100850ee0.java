package X;

import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgExtra;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgTraceConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ee0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100850ee0 {
    public final IMProxyReceiveMsgExtra LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public long LIZLLL;

    public final long LIZIZ(int i) {
        long jLIZJ = LIZJ(i);
        if (jLIZJ == 0) {
            return 0L;
        }
        return Math.max(0L, jLIZJ / 1000000);
    }

    public final long LIZJ(int i) {
        long j;
        long metrics = this.LIZ.getMetrics(i);
        long j2 = 0;
        if (metrics == 0) {
            return 0L;
        }
        if (IMProxyReceiveMsgTraceConstants.LJIIJJI <= i && i <= IMProxyReceiveMsgTraceConstants.LJIILLIIL) {
            j = 1000;
        } else {
            j = 1;
            j2 = this.LIZLLL;
        }
        return (metrics * j) + (j2 * 1000000);
    }

    public final long LIZ(int i, int i2) {
        long jLIZJ = LIZJ(i);
        if (jLIZJ == 0) {
            return -100001L;
        }
        long jLIZJ2 = LIZJ(i2);
        if (jLIZJ2 == 0) {
            return -100001L;
        }
        return Math.max(-100000L, (jLIZJ2 - jLIZJ) / 1000000);
    }

    public C1100850ee0(IMProxyReceiveMsgExtra proxyReceiveMsgExtra, long j, long j2) {
        Intrinsics.checkNotNullParameter(proxyReceiveMsgExtra, "proxyReceiveMsgExtra");
        this.LIZ = proxyReceiveMsgExtra;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
