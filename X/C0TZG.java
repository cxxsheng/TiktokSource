package X;

/* renamed from: X.0TZG, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZG {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        r9 = r5.outHeight;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0TZI LIZ(java.lang.String r12) {
        /*
            java.lang.String r4 = "1"
            java.lang.String r3 = "obtimsi"
            java.lang.String r2 = "c.s.a.u.aw.vid11.ut.ima38"
            java.lang.String r0 = "imagePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            r6 = 0
            if (r0 != 0) goto L75
            android.graphics.BitmapFactory$Options r5 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Exception -> L6a
            r5.<init>()     // Catch: java.lang.Exception -> L6a
            r0 = 1
            r5.inJustDecodeBounds = r0     // Catch: java.lang.Exception -> L6a
            com.ss.android.ugc.tools.utils.FileAdapterUtils.LIZLLL(r12, r5)     // Catch: java.lang.Exception -> L6a
            int r8 = r5.outWidth     // Catch: java.lang.Exception -> L6a
            if (r8 <= 0) goto L69
            int r9 = r5.outHeight     // Catch: java.lang.Exception -> L6a
            if (r9 <= 0) goto L69
            r0 = 23
            int r10 = com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager.LJ(r0, r12)     // Catch: java.lang.Throwable -> L40
            r0 = 90
            if (r10 == r0) goto L34
            r0 = 270(0x10e, float:3.78E-43)
            if (r10 == r0) goto L34
            goto L38
        L34:
            int r8 = r5.outHeight     // Catch: java.lang.Throwable -> L40
            int r9 = r5.outWidth     // Catch: java.lang.Throwable -> L40
        L38:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3e
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L3e
            goto L4e
        L3e:
            r1 = move-exception
            goto L42
        L40:
            r1 = move-exception
            r10 = -1
        L42:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Exception -> L6a
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)     // Catch: java.lang.Exception -> L6a
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Exception -> L6a
        L4e:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L6a
            r0 = 26
            if (r1 < r0) goto L66
            android.graphics.ColorSpace r0 = r5.outColorSpace     // Catch: java.lang.Exception -> L6a
            if (r0 == 0) goto L64
            java.lang.String r12 = r0.getName()     // Catch: java.lang.Exception -> L6a
        L5c:
            X.0TZI r7 = new X.0TZI     // Catch: java.lang.Exception -> L6a
            java.lang.String r11 = r5.outMimeType     // Catch: java.lang.Exception -> L6a
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L6a
            goto L68
        L64:
            r12 = r6
            goto L5c
        L66:
            r12 = r6
            goto L5c
        L68:
            return r7
        L69:
            return r6
        L6a:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            X.16av r0 = X.C20845416av.LIZIZ
            X.C1G59.LJIIIZ(r0, r1)
        L75:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TZG.LIZ(java.lang.String):X.0TZI");
    }
}
