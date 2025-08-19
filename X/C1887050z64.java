package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0z64, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887050z64 implements InterfaceC1887040z63 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static InterfaceC2272151Dpq LIZJ;
    public static InterfaceC2272151Dpq LIZLLL;
    public static String LJIIIZ;
    public static final ReadWriteLock LJ = new ReentrantReadWriteLock();
    public static final byte[] LJFF = new byte[0];
    public static int LJI = 4096;
    public static int LJII = 4096;
    public static int LJIIIIZZ = 2;
    public static boolean LJIIJ = false;
    public static int LJIIJJI = 4;

    public static Object LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.bmf_mods_lite.");
        sb.append("Sharpen");
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb));
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (X.C1887050z64.LIZLLL.getQueuingTaskNum() <= X.C1887050z64.LJIIJJI) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        if (X.C1887050z64.LIZJ.getQueuingTaskNum() <= X.C1887050z64.LJIIJJI) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.common.references.CloseableReference<android.graphics.Bitmap> LIZIZ(android.graphics.Bitmap r12, com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory r13, int r14, float r15, float r16, float r17, boolean r18, float r19, float r20) throws com.bytedance.fresco.sharp.SharpTaskTooManyException {
        /*
            r11 = this;
            boolean r1 = X.C1887050z64.LJIIJ
            r0 = 4
            r3 = 3
            if (r1 == 0) goto L35
            if (r14 != r3) goto L28
            X.1Dpq r0 = X.C1887050z64.LIZJ
            int r1 = r0.getQueuingTaskNum()
            int r0 = X.C1887050z64.LJIIJJI
            if (r1 > r0) goto L5f
        L12:
            X.1Dpq r0 = X.C1887050z64.LIZJ
            if (r0 == 0) goto L3d
        L16:
            byte[] r2 = X.C1887050z64.LJFF
            monitor-enter(r2)
            r10 = r20
            r9 = r19
            r8 = r18
            r6 = r16
            r5 = r15
            r7 = r17
            r4 = r12
            if (r14 != r3) goto L46
            goto L3f
        L28:
            if (r14 != r0) goto L35
            X.1Dpq r0 = X.C1887050z64.LIZLLL
            int r1 = r0.getQueuingTaskNum()
            int r0 = X.C1887050z64.LJIIJJI
            if (r1 > r0) goto L5f
            goto L39
        L35:
            if (r14 == r3) goto L12
            if (r14 != r0) goto L16
        L39:
            X.1Dpq r0 = X.C1887050z64.LIZLLL
            if (r0 != 0) goto L16
        L3d:
            r0 = 0
            return r0
        L3f:
            X.1Dpq r3 = X.C1887050z64.LIZJ     // Catch: java.lang.Throwable -> L5c
            android.graphics.Bitmap r0 = r3.ProcessBitmap(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5c
            goto L4c
        L46:
            X.1Dpq r3 = X.C1887050z64.LIZLLL     // Catch: java.lang.Throwable -> L5c
            android.graphics.Bitmap r0 = r3.ProcessBitmap(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5c
        L4c:
            if (r0 == 0) goto L54
            com.facebook.common.references.CloseableReference r0 = r13.createBitmap(r0)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5c
            return r0
        L54:
            java.lang.Exception r1 = new java.lang.Exception     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "ProcessMultiScaleBitmap result is null!"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L5c
            throw r1     // Catch: java.lang.Throwable -> L5c
        L5c:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5c
            throw r0
        L5f:
            com.bytedance.fresco.sharp.SharpTaskTooManyException r2 = new com.bytedance.fresco.sharp.SharpTaskTooManyException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Do not do SharpProcess because the current number of sharp tasks:"
            r1.append(r0)
            X.1Dpq r0 = X.C1887050z64.LIZJ
            int r0 = r0.getQueuingTaskNum()
            r1.append(r0)
            java.lang.String r0 = ", mQueuingTaskNum:"
            r1.append(r0)
            int r0 = X.C1887050z64.LJIIJJI
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = -200000(0xfffffffffffcf2c0, float:NaN)
            r2.<init>(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1887050z64.LIZIZ(android.graphics.Bitmap, com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory, int, float, float, float, boolean, float, float):com.facebook.common.references.CloseableReference");
    }
}
