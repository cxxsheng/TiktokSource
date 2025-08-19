package X;

/* renamed from: X.0EpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380580EpJ {
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.tencent.wcdb.orm.TableBinding LIZ(X.C376760Ej9 r11) {
        /*
            java.lang.String r8 = ",className:"
            java.lang.String r3 = "reflect getWCDBTableBinding failed,pkg:"
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r9 = ""
            r4 = 0
            java.lang.Class<? extends X.0EkO> r0 = r11.LIZIZ     // Catch: java.lang.Throwable -> L5e
            java.lang.Package r0 = r0.getPackage()     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L19
            java.lang.String r7 = r0.getName()     // Catch: java.lang.Throwable -> L5e
            goto L1a
        L19:
            r7 = r4
        L1a:
            java.lang.Class<? extends X.0EkO> r0 = r11.LIZIZ     // Catch: java.lang.Throwable -> L61
            java.lang.String r9 = r0.getSimpleName()     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r0.<init>()     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = ".DB"
            java.lang.String r0 = O.O.C(r7, r0, r9)     // Catch: java.lang.Throwable -> L61
            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = "INSTANCE"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L61
            r0 = 1
            r1.setAccessible(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.Object r5 = r1.get(r4)     // Catch: java.lang.Throwable -> L61
            if (r5 != 0) goto L52
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0Ek5> r0 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog.LIZ     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r11.LIZ     // Catch: java.lang.Throwable -> L61
            X.0Ek5 r2 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog.LIZLLL(r0)     // Catch: java.lang.Throwable -> L61
            X.0EjU r1 = X.C376970EjU.LIZIZ     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = ", DbEntity object null"
            java.lang.String r0 = O.O.C(r3, r7, r8, r9, r0)     // Catch: java.lang.Throwable -> L61
            r2.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L61
        L52:
            boolean r0 = r5 instanceof com.tencent.wcdb.orm.TableBinding     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L5c
            com.tencent.wcdb.orm.TableBinding r5 = (com.tencent.wcdb.orm.TableBinding) r5     // Catch: java.lang.Throwable -> L61
        L58:
            kotlin.Result.m1866constructorimpl(r5)     // Catch: java.lang.Throwable -> L61
            goto L74
        L5c:
            r5 = r4
            goto L58
        L5e:
            r5 = move-exception
            r7 = r9
            goto L62
        L61:
            r5 = move-exception
        L62:
            java.lang.String r3 = "c.s.a.u.aw.localize.dat.dat1.ref14"
            java.lang.String r2 = "getWCDBTableBinding"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r5)
        L74:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r5)
            if (r3 == 0) goto L93
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0Ek5> r0 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog.LIZ
            java.lang.String r0 = r11.LIZ
            X.0Ek5 r2 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog.LIZLLL(r0)
            X.0EjU r1 = X.C376970EjU.LIZIZ
            java.lang.String r6 = "reflect getWCDBTableBinding error,pkg:"
            java.lang.String r10 = ",  "
            java.lang.String r11 = r3.getMessage()
            java.lang.String r0 = O.O.C(r6, r7, r8, r9, r10, r11)
            r2.LIZ(r1, r0)
        L93:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r5)
            if (r0 != 0) goto L9a
            r4 = r5
        L9a:
            com.tencent.wcdb.orm.TableBinding r4 = (com.tencent.wcdb.orm.TableBinding) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C380580EpJ.LIZ(X.0Ej9):com.tencent.wcdb.orm.TableBinding");
    }
}
