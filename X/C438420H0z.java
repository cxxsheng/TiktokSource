package X;

import android.media.AudioManager;

/* renamed from: X.0H0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438420H0z {
    public static AudioManager LIZ;

    static {
        new C438420H0z();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015 A[Catch: all -> 0x0030, PHI: r3
      0x0015: PHI (r3v2 android.media.AudioManager) = (r3v1 android.media.AudioManager), (r3v4 android.media.AudioManager) binds: [B:4:0x0008, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0015, B:13:0x002b), top: B:18:0x0006 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZ(android.content.Context r6) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5 = -1
            android.media.AudioManager r3 = X.C438420H0z.LIZ     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L15
            java.lang.String r0 = "audio"
            java.lang.Object r3 = r6.getSystemService(r0)     // Catch: java.lang.Throwable -> L30
            android.media.AudioManager r3 = (android.media.AudioManager) r3     // Catch: java.lang.Throwable -> L30
            X.C438420H0z.LIZ = r3     // Catch: java.lang.Throwable -> L30
            goto L27
        L15:
            r0 = 3
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(r3, r0)     // Catch: java.lang.Throwable -> L30
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(r3, r0)     // Catch: java.lang.Throwable -> L30
            int r0 = r3.getRingerMode()     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L29
            if (r1 == 0) goto L2a
            goto L2b
        L27:
            if (r3 != 0) goto L15
        L29:
            r5 = 0
        L2a:
            return r5
        L2b:
            int r0 = r2 * 100
            int r5 = r0 / r1
            return r5
        L30:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ut.vol5"
            java.lang.String r0 = "gauva"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C438420H0z.LIZ(android.content.Context):int");
    }
}
