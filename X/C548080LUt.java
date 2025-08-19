package X;

/* renamed from: X.0LUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548080LUt {
    public static final C548080LUt LIZ = new C548080LUt();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZIZ(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            kotlinx.coroutines.CancellableContinuationImpl r8 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r10)
            r4 = 1
            r8.<init>(r0, r4)
            r8.initCancellability()
            X.0LSu r7 = new X.0LSu
            r6 = 0
            r7.<init>(r6)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            com.ss.android.ugc.aweme.property.AVPreferences r1 = r0.LJIJJLI()
            java.lang.String r0 = ""
            java.lang.String r2 = r1.getSdkV4AuthKey(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L2b
            java.lang.String r2 = X.C1382910lyw.LIZ()
        L2b:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            r5 = 0
            if (r0 != 0) goto L84
            int r0 = r9.length()
            if (r0 != 0) goto L41
            r0 = 1
        L39:
            if (r0 != 0) goto L84
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            goto L43
        L41:
            r0 = 0
            goto L39
        L43:
            X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Exception -> L8a
            X.0RSX r0 = r0.LJJLIIIJLJLI()     // Catch: java.lang.Exception -> L8a
            com.google.gson.Gson r1 = r0.getGson()     // Catch: java.lang.Exception -> L8a
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig> r0 = com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig.class
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L8a
            r3.element = r0     // Catch: java.lang.Exception -> L8a
            com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig r0 = (com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig) r0     // Catch: java.lang.Exception -> L8a
            com.ss.android.ugc.aweme.shortvideo.UploadImageConfig r2 = r0.d     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "frameUploadConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Exception -> L8a
            T r0 = r3.element     // Catch: java.lang.Exception -> L8a
            com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig r0 = (com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig) r0     // Catch: java.lang.Exception -> L8a
            com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig r1 = r0.b     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "uploadSettingConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "CoverDiagnoseTest"
            com.ss.bduploader.BDImageUploader r1 = X.C21442218oz.LJ(r2, r1, r0)     // Catch: java.lang.Exception -> L8a
            java.lang.String[] r0 = new java.lang.String[r4]     // Catch: java.lang.Exception -> L8a
            r0[r6] = r9     // Catch: java.lang.Exception -> L8a
            r1.setFilePath(r4, r0)     // Catch: java.lang.Exception -> L8a
            X.0LV2 r0 = new X.0LV2     // Catch: java.lang.Exception -> L8a
            r0.<init>()     // Catch: java.lang.Exception -> L8a
            r1.setListener(r0)     // Catch: java.lang.Exception -> L8a
            r1.start()     // Catch: java.lang.Exception -> L8a
            goto L9b
        L84:
            r7.LIZ = r6
            r8.resume(r7, r5)
            goto L9b
        L8a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.edi.new4.dia1.ut.dia38"
            java.lang.String r2 = "upttos1bbdsdk"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r7.LIZ = r6
            r8.resume(r7, r5)
        L9b:
            java.lang.Object r1 = r8.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto La8
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r10)
        La8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C548080LUt.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(androidx.lifecycle.LifecycleCoroutineScope r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.utils.DiagnoseImageUploadUtils$getImageUri$1
            if (r0 == 0) goto L4b
            r4 = r14
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.utils.DiagnoseImageUploadUtils$getImageUri$1 r4 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.utils.DiagnoseImageUploadUtils$getImageUri$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 != r1) goto L60
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.0LSu r3 = (X.C547570LSu) r3
            boolean r0 = r3.LIZ
            if (r0 == 0) goto L51
            java.lang.String r0 = r3.LIZIZ
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.CoroutineDispatcher r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            r7 = 0
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.utils.DiagnoseImageUploadUtils$getImageUri$uploadImageDeffer$1 r8 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.utils.DiagnoseImageUploadUtils$getImageUri$uploadImageDeffer$1
            r8.<init>(r13, r7)
            r9 = 2
            r5 = r12
            r10 = r7
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r5, r6, r7, r8, r9, r10)
            r4.label = r1
            java.lang.Object r3 = r0.await(r4)
            if (r3 != r2) goto L22
            return r2
        L4b:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.utils.DiagnoseImageUploadUtils$getImageUri$1 r4 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.utils.DiagnoseImageUploadUtils$getImageUri$1
            r4.<init>(r11, r14)
            goto L12
        L51:
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = "Image upload failed"
            r1.<init>(r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C548080LUt.LIZ(androidx.lifecycle.LifecycleCoroutineScope, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
