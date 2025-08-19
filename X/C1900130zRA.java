package X;

import android.content.Context;

/* renamed from: X.0zRA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900130zRA {
    public final String LIZ;
    public final C1900120zR9 LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0036 A[Catch: FileNotFoundException -> 0x009d, PHI: r4
      0x0036: PHI (r4v1 java.io.File) = (r4v0 java.io.File), (r4v2 java.io.File) binds: [B:4:0x001d, B:6:0x0034] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {FileNotFoundException -> 0x009d, blocks: (B:3:0x0005, B:5:0x001f, B:7:0x0036), top: B:28:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.airbnb.lottie.LottieResult<com.airbnb.lottie.LottieComposition> LIZIZ() {
        /*
            r7 = this;
            X.0zR9 r5 = r7.LIZIZ
            r5.getClass()
            java.lang.String r6 = r5.LIZIZ     // Catch: java.io.FileNotFoundException -> L9d
            java.io.File r4 = new java.io.File     // Catch: java.io.FileNotFoundException -> L9d
            android.content.Context r0 = r5.LIZ     // Catch: java.io.FileNotFoundException -> L9d
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)     // Catch: java.io.FileNotFoundException -> L9d
            com.airbnb.lottie.network.FileExtension r2 = com.airbnb.lottie.network.FileExtension.Json     // Catch: java.io.FileNotFoundException -> L9d
            r3 = 0
            java.lang.String r0 = X.C1900120zR9.LIZ(r6, r2, r3)     // Catch: java.io.FileNotFoundException -> L9d
            r4.<init>(r1, r0)     // Catch: java.io.FileNotFoundException -> L9d
            boolean r0 = r4.exists()     // Catch: java.io.FileNotFoundException -> L9d
            if (r0 != 0) goto L36
            java.io.File r4 = new java.io.File     // Catch: java.io.FileNotFoundException -> L9d
            android.content.Context r0 = r5.LIZ     // Catch: java.io.FileNotFoundException -> L9d
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)     // Catch: java.io.FileNotFoundException -> L9d
            com.airbnb.lottie.network.FileExtension r0 = com.airbnb.lottie.network.FileExtension.Zip     // Catch: java.io.FileNotFoundException -> L9d
            java.lang.String r0 = X.C1900120zR9.LIZ(r6, r0, r3)     // Catch: java.io.FileNotFoundException -> L9d
            r4.<init>(r1, r0)     // Catch: java.io.FileNotFoundException -> L9d
            boolean r0 = r4.exists()     // Catch: java.io.FileNotFoundException -> L9d
            if (r0 == 0) goto L9d
        L36:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L9d
            r3.<init>(r4)     // Catch: java.io.FileNotFoundException -> L9d
            java.lang.String r1 = r4.getAbsolutePath()
            java.lang.String r0 = ".zip"
            boolean r0 = r1.endsWith(r0)
            if (r0 == 0) goto L49
            com.airbnb.lottie.network.FileExtension r2 = com.airbnb.lottie.network.FileExtension.Zip
        L49:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Cache hit for "
            r1.append(r0)
            java.lang.String r0 = r5.LIZIZ
            r1.append(r0)
            java.lang.String r0 = " at "
            r1.append(r0)
            java.lang.String r0 = r4.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.airbnb.lottie.L.debug(r0)
            androidx.core.util.Pair r0 = new androidx.core.util.Pair
            r0.<init>(r2, r3)
            F r1 = r0.first
            S r2 = r0.second
            java.io.InputStream r2 = (java.io.InputStream) r2
            com.airbnb.lottie.network.FileExtension r0 = com.airbnb.lottie.network.FileExtension.Zip
            if (r1 != r0) goto L96
            java.util.zip.ZipInputStream r1 = new java.util.zip.ZipInputStream
            r1.<init>(r2)
            java.lang.String r0 = r7.LIZ
            com.airbnb.lottie.LottieResult r1 = com.airbnb.lottie.LottieCompositionFactory.fromZipStreamSync(r1, r0)
        L84:
            java.lang.Object r0 = r1.getValue()
            if (r0 == 0) goto L9d
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L9d
            com.airbnb.lottie.LottieResult r0 = new com.airbnb.lottie.LottieResult
            r0.<init>(r1)
            return r0
        L96:
            java.lang.String r0 = r7.LIZ
            com.airbnb.lottie.LottieResult r1 = com.airbnb.lottie.LottieCompositionFactory.fromJsonInputStreamSync(r2, r0)
            goto L84
        L9d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Animation for "
            r1.append(r0)
            java.lang.String r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = " not found in cache. Fetching from network."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.airbnb.lottie.L.debug(r0)
            com.airbnb.lottie.LottieResult r0 = r7.LIZ()     // Catch: java.io.IOException -> Lbc
            return r0
        Lbc:
            r1 = move-exception
            com.airbnb.lottie.LottieResult r0 = new com.airbnb.lottie.LottieResult
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1900130zRA.LIZIZ():com.airbnb.lottie.LottieResult");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.airbnb.lottie.LottieResult LIZ() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1900130zRA.LIZ():com.airbnb.lottie.LottieResult");
    }

    public C1900130zRA(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.LIZ = str;
        this.LIZIZ = new C1900120zR9(applicationContext, str);
    }
}
