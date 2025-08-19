package X;

import com.toutiao.proxyserver.speed.ConnectionQuality;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1I0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380451I0i {
    public AtomicReference<ConnectionQuality> LIZLLL;
    public int LJFF;
    public final C2380441I0h LIZ = new C2380441I0h();
    public volatile boolean LIZIZ = false;
    public final AtomicReference<ConnectionQuality> LIZJ = new AtomicReference<>(ConnectionQuality.UNKNOWN);
    public final ArrayList<InterfaceC2380471I0k> LJ = new ArrayList<>();

    public final synchronized ConnectionQuality LIZIZ() {
        ConnectionQuality connectionQuality;
        C2380441I0h c2380441I0h = this.LIZ;
        if (c2380441I0h == null) {
            return ConnectionQuality.UNKNOWN;
        }
        double d = c2380441I0h.LIZIZ;
        if (d < 0.0d) {
            connectionQuality = ConnectionQuality.UNKNOWN;
        } else if (d < 150.0d) {
            connectionQuality = ConnectionQuality.POOR;
        } else if (d < 550.0d) {
            connectionQuality = ConnectionQuality.MODERATE;
        } else if (d < 2000.0d) {
            connectionQuality = ConnectionQuality.GOOD;
        } else {
            connectionQuality = ConnectionQuality.EXCELLENT;
        }
        return connectionQuality;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[Catch: all -> 0x00dd, LOOP:0: B:35:0x00a8->B:36:0x00aa, LOOP_END, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x0016, B:9:0x0020, B:11:0x0033, B:12:0x0037, B:14:0x0040, B:16:0x0044, B:34:0x0093, B:36:0x00aa, B:27:0x0079, B:29:0x0081, B:32:0x0089, B:39:0x00c2, B:41:0x00ce), top: B:49:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZ(long r11, long r13) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2380451I0i.LIZ(long, long):void");
    }
}
