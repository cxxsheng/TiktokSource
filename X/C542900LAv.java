package X;

/* renamed from: X.0LAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542900LAv {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LIZ(android.content.Context r8, android.graphics.BitmapFactory.Options r9, java.lang.String r10) throws java.io.IOException {
        /*
            r2 = 1
            if (r10 == 0) goto L12
            int r0 = r10.length()
            if (r0 == 0) goto L12
            r0 = 0
        La:
            java.lang.String r5 = "c.s.a.u.clo.cam1.ut.bit5"
            java.lang.String r4 = "1"
            r3 = 0
            if (r0 != 0) goto L2f
            goto L14
        L12:
            r0 = 1
            goto La
        L14:
            android.net.Uri r0 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> L27
            java.lang.String r1 = "content"
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.getScheme()     // Catch: java.lang.Exception -> L27
        L20:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L27
            goto L31
        L25:
            r0 = r3
            goto L20
        L27:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "ismeduripat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
        L2f:
            r2 = 0
            goto L33
        L31:
            if (r0 == 0) goto L2f
        L33:
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r6 = "decbit"
            if (r2 == 0) goto L71
            android.net.Uri r2 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r1 = "r"
            if (r8 == 0) goto L4c
            if (r2 == 0) goto L4c
            android.content.ContentResolver r0 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L5f
            android.os.ParcelFileDescriptor r1 = r0.openFileDescriptor(r2, r1)     // Catch: java.lang.Throwable -> L5f
            goto L4d
        L4c:
            r1 = r3
        L4d:
            if (r1 == 0) goto L50
            goto L52
        L50:
            r0 = r3
            goto L56
        L52:
            java.io.FileDescriptor r0 = r1.getFileDescriptor()     // Catch: java.lang.Throwable -> L5d
        L56:
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFileDescriptor(r0, r3, r9)     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L69
            goto L66
        L5d:
            r0 = move-exception
            goto L61
        L5f:
            r0 = move-exception
            r1 = r3
        L61:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r4)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L69
        L66:
            r1.close()
        L69:
            return r3
        L6a:
            r0 = move-exception
            if (r1 == 0) goto L70
            r1.close()
        L70:
            throw r0
        L71:
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r10, r9)     // Catch: java.lang.Throwable -> L76
            return r3
        L76:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C542900LAv.LIZ(android.content.Context, android.graphics.BitmapFactory$Options, java.lang.String):android.graphics.Bitmap");
    }
}
