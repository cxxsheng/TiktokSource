package X;

import com.bytedance.android.livesdk.player.LivePlayerService;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0ZZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905960ZZf implements InterfaceC906200Za3 {
    public static final C905960ZZf LIZIZ = new C905960ZZf();
    public static final int LIZJ;
    public static final ConcurrentLinkedQueue<HandlerThreadC906180Za1> LIZLLL;
    public static final boolean LJ;

    static {
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        LIZJ = ((C906100ZZt) livePlayerService.getConfig(C906100ZZt.class)).LIZIZ();
        LIZLLL = new ConcurrentLinkedQueue<>();
        LJ = ((C906100ZZt) livePlayerService.getConfig(C906100ZZt.class)).LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.HandlerThreadC906180Za1 LIZ(final int r8) {
        /*
            r7 = this;
            java.lang.String r0 = "single-live-player-thread"
            com.bytedance.android.livesdk.player.performance.PlayerHandlerThreadPool$take$newThread$1 r5 = new com.bytedance.android.livesdk.player.performance.PlayerHandlerThreadPool$take$newThread$1
            r5.<init>()
            boolean r0 = X.C905960ZZf.LJ
            r4 = 0
            r6 = 0
            if (r0 == 0) goto L28
            java.util.concurrent.ConcurrentLinkedQueue<X.0Za1> r0 = X.C905960ZZf.LIZLLL
            java.util.Iterator r1 = r0.iterator()
        L13:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r2 = r1.next()
            r0 = r2
            X.0Za1 r0 = (X.HandlerThreadC906180Za1) r0
            int r0 = r0.c
            if (r0 != 0) goto L13
        L24:
            X.0Za1 r2 = (X.HandlerThreadC906180Za1) r2
            if (r2 != 0) goto L77
        L28:
            java.util.concurrent.ConcurrentLinkedQueue<X.0Za1> r0 = X.C905960ZZf.LIZLLL
            int r1 = r0.size()
            int r0 = X.C905960ZZf.LIZJ
            if (r1 >= r0) goto L3c
            java.lang.String r0 = "N"
            java.lang.Object r2 = r5.invoke(r0)
            X.0Za1 r2 = (X.HandlerThreadC906180Za1) r2
            if (r2 != 0) goto L77
        L3c:
            java.util.concurrent.ConcurrentLinkedQueue<X.0Za1> r0 = X.C905960ZZf.LIZLLL
            java.util.Iterator r3 = r0.iterator()
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6a
            java.lang.Object r6 = r3.next()
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6a
            r0 = r6
            X.0Za1 r0 = (X.HandlerThreadC906180Za1) r0
            int r2 = r0.c
        L57:
            java.lang.Object r1 = r3.next()
            r0 = r1
            X.0Za1 r0 = (X.HandlerThreadC906180Za1) r0
            int r0 = r0.c
            if (r2 <= r0) goto L64
            r6 = r1
            r2 = r0
        L64:
            boolean r0 = r3.hasNext()
            if (r0 != 0) goto L57
        L6a:
            r2 = r6
            X.0Za1 r2 = (X.HandlerThreadC906180Za1) r2
            if (r2 != 0) goto L77
            java.lang.String r0 = "B"
            java.lang.Object r2 = r5.invoke(r0)
            X.0Za1 r2 = (X.HandlerThreadC906180Za1) r2
        L77:
            boolean r0 = r2.b
            if (r0 == 0) goto L82
            int r0 = r2.c
            if (r0 == 0) goto L81
            r2.c = r4
        L81:
            return r2
        L82:
            int r1 = r2.c
            int r0 = r1 + 1
            if (r0 == r1) goto L81
            r2.c = r0
            return r2
        L8b:
            r2 = r6
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C905960ZZf.LIZ(int):X.0Za1");
    }
}
