package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.List;

/* renamed from: X.1H2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355461H2f {
    public final boolean LIZ;
    public final List<ThreadPoolType> LIZIZ;
    public final List<String> LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;

    public static void LIZ(Object obj) {
        if (obj != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("should not be null!");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(illegalStateException);
        throw illegalStateException;
    }

    public static void LIZIZ(long j) {
        if (j != 0) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("should not be zero!");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(illegalStateException);
        throw illegalStateException;
    }

    public C2355461H2f(C2355471H2g c2355471H2g) {
        this.LIZ = c2355471H2g.LIZ;
        List<ThreadPoolType> list = c2355471H2g.LIZIZ;
        LIZ(list);
        this.LIZIZ = list;
        List<String> list2 = c2355471H2g.LIZJ;
        LIZ(list2);
        this.LIZJ = list2;
        long j = c2355471H2g.LIZLLL;
        LIZIZ(j);
        this.LIZLLL = j;
        long j2 = c2355471H2g.LJ;
        LIZIZ(j2);
        this.LJ = j2;
        long j3 = c2355471H2g.LJFF;
        LIZIZ(j3);
        this.LJFF = j3;
    }
}
