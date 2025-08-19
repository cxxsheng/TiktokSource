package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0H2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C438760H2h {
    public static C438750H2g LIZ;

    public ThreadPoolExecutor LIZ() {
        throw null;
    }

    public ThreadPoolExecutor LIZJ() {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0H2g] */
    public static C438760H2h LIZIZ() {
        C438750H2g c438750H2g = LIZ;
        if (c438750H2g == null || c438750H2g.LIZ() == null || LIZ.LIZJ() == null) {
            LIZ = new C438760H2h() { // from class: X.0H2g
                public TransmitThreadPoolExecutor LIZIZ;
                public TransmitThreadPoolExecutor LIZJ;

                @Override // X.C438760H2h
                public final ThreadPoolExecutor LIZJ() {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = new TransmitThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    }
                    return this.LIZIZ;
                }

                @Override // X.C438760H2h
                public final ThreadPoolExecutor LIZ() {
                    if (this.LIZJ == null) {
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        if (iAvailableProcessors <= 0) {
                            iAvailableProcessors = 1;
                        }
                        this.LIZJ = new TransmitThreadPoolExecutor(Math.min(iAvailableProcessors, 4), Math.min(iAvailableProcessors, 4), 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    }
                    return this.LIZJ;
                }
            };
        }
        return LIZ;
    }
}
