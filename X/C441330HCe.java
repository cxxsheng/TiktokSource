package X;

/* renamed from: X.0HCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441330HCe {
    public static final C441330HCe LIZ = new C441330HCe();

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r5) {
        /*
            java.lang.String r0 = "shortcutId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L4a
            r0 = 26
            if (r1 < r0) goto L56
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> L4a
            android.content.Context r1 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L4a
            java.lang.Class<android.content.pm.ShortcutManager> r0 = android.content.pm.ShortcutManager.class
            java.lang.Object r0 = r1.getSystemService(r0)     // Catch: java.lang.Exception -> L4a
            android.content.pm.ShortcutManager r0 = (android.content.pm.ShortcutManager) r0     // Catch: java.lang.Exception -> L4a
            r3 = 0
            if (r0 == 0) goto L56
            java.util.List r0 = r0.getPinnedShortcuts()     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L56
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L4a
        L27:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L44
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L4a
            r0 = r1
            android.content.pm.ShortcutInfo r0 = (android.content.pm.ShortcutInfo) r0     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L41
            java.lang.String r0 = r0.getId()     // Catch: java.lang.Exception -> L4a
        L3a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L27
            goto L43
        L41:
            r0 = r3
            goto L3a
        L43:
            r3 = r1
        L44:
            android.content.pm.ShortcutInfo r3 = (android.content.pm.ShortcutInfo) r3     // Catch: java.lang.Exception -> L4a
            if (r3 == 0) goto L56
            r2 = 1
            goto L57
        L4a:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ug.leg.api.des.ut.sho125"
            java.lang.String r2 = "chsho8exi1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L56:
            r2 = 0
        L57:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "shortcutId "
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r0 = " install check is "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "DesktopAppUtils"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441330HCe.LIZ(java.lang.String):boolean");
    }
}
