package X;

/* renamed from: X.1BfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214601BfD {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r12, android.os.Bundle r13) {
        /*
            java.lang.String r4 = "SEEDLING_SUPPORT_SDK(3000004)"
            boolean r0 = com.oplus.pantanal.seedling.util.SeedlingTool.isSupportSystemSendIntent(r12)
            r3 = 0
            if (r0 != 0) goto La
            return r3
        La:
            android.content.ContentResolver r9 = r12.getContentResolver()
            java.lang.String r0 = "content://com.oplus.pantanal.ums.IntentProvider"
            android.net.Uri r2 = android.net.Uri.parse(r0)
            r1 = 240008(0x3a988, float:3.36323E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            if (r0 != 0) goto L56
            r0 = 1
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r3] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L56
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;"
            r12.<init>(r3, r0)
            r0 = -1744500486(0xffffffff980508fa, float:-1.719438E-24)
            r12.setHashTokenValue(r0)
            r12.psm = r3
            r6 = 240008(0x3a988, float:3.36323E-40)
            java.lang.String r7 = "android/content/ContentResolver"
            java.lang.String r8 = "acquireUnstableContentProviderClient"
            java.lang.String r11 = "android.content.ContentProviderClient"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L56
            java.lang.Object r2 = r1.getReturnValue()
            android.content.ContentProviderClient r2 = (android.content.ContentProviderClient) r2
            goto L5a
        L56:
            android.content.ContentProviderClient r2 = r9.acquireUnstableContentProviderClient(r2)
        L5a:
            com.oplus.pantanal.seedling.util.Logger r5 = com.oplus.pantanal.seedling.util.Logger.INSTANCE     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "seedlingIntent to UMS start: "
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.oplus.pantanal.seedling.intent.IIntentResultCallBack> r0 = com.oplus.pantanal.seedling.intent.a.c     // Catch: java.lang.Throwable -> L87
            com.oplus.pantanal.seedling.intent.a r0 = com.oplus.pantanal.seedling.intent.a.b.LIZ()     // Catch: java.lang.Throwable -> L87
            r0.getClass()     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = com.oplus.pantanal.seedling.intent.a.LIZ(r13)     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r0)     // Catch: java.lang.Throwable -> L87
            r5.i(r4, r0)     // Catch: java.lang.Throwable -> L87
            r1 = 0
            if (r2 == 0) goto L86
            java.lang.String r0 = "start_intents"
            android.os.Bundle r1 = r2.call(r0, r1, r13)     // Catch: java.lang.Throwable -> L87
            r2.close()     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L86
            java.lang.String r0 = "result"
            int r3 = r1.getInt(r0, r3)     // Catch: java.lang.Throwable -> L87
        L86:
            return r3
        L87:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto La9
            if (r2 == 0) goto L9a
            r2.close()
        L9a:
            com.oplus.pantanal.seedling.util.Logger r2 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r1 = r0.getMessage()
            java.lang.String r0 = "seedlingIntent to UMS error:"
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r1)
            r2.e(r4, r0)
        La9:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2214601BfD.LIZ(android.content.Context, android.os.Bundle):int");
    }
}
