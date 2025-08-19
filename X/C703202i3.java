package X;

import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("open_for_good_h5_config")
/* renamed from: X.02i3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C703202i3 {
    public static final C703202i3 LIZ = new C703202i3();
    public static volatile C656602aX LIZIZ;

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00a9: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:393385), block:B:38:0x00a9 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C656602aX LIZ() throws java.lang.Throwable {
        /*
            r9 = this;
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r1 = "open_for_good_h5_config"
            java.lang.Class<X.02aX> r0 = X.C656602aX.class
            r5 = 0
            java.lang.Object r0 = r2.getValueSafely(r1, r0, r5)
            X.02aX r0 = (X.C656602aX) r0
            if (r0 != 0) goto Lcb
            long r7 = android.os.SystemClock.uptimeMillis()
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L70
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L70
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L70
            android.content.res.AssetManager r1 = r0.getAssets()     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L70
            java.lang.String r0 = "ofg_h5_config.json"
            java.io.InputStream r6 = r1.open(r0)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L70
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            r4.<init>()     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r0]     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
        L34:
            int r2 = r6.read(r3)     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            r1 = -1
            r0 = 0
            if (r2 == r1) goto L40
            r4.write(r3, r0, r2)     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            goto L34
        L40:
            com.google.gson.Gson r2 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            java.lang.String r0 = "UTF-8"
            java.lang.String r1 = r4.toString(r0)     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            java.lang.Class<X.02aX> r0 = X.C656602aX.class
            java.lang.Object r2 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            X.02aX r2 = (X.C656602aX) r2     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            if (r2 == 0) goto L68
            com.google.gson.JsonObject r0 = r2.LIZIZ()     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            if (r0 == 0) goto L68
            int r0 = r0.size()     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            if (r0 <= 0) goto L68
            java.lang.String r1 = "OpenForGoodH5Settings"
            java.lang.String r0 = "load local domains success"
            X.C703402i5.LIZJ(r1, r0)     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            goto L93
        L68:
            X.C703402i5.LIZLLL()     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> La8
            goto L94
        L6c:
            r4 = move-exception
            goto L72
        L6e:
            r0 = move-exception
            goto Laa
        L70:
            r4 = move-exception
            r6 = r5
        L72:
            java.lang.String r3 = "c.s.a.u.aw.ope5.h5.set1.ope94"
            java.lang.String r2 = "gloccon"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La8
            java.lang.String r2 = "OpenForGoodH5Settings"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = "load local domains error, "
            r1.append(r0)     // Catch: java.lang.Throwable -> La8
            r1.append(r4)     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> La8
            X.C703402i5.LIZIZ(r2, r0, r5)     // Catch: java.lang.Throwable -> La8
            goto L94
        L93:
            r5 = r2
        L94:
            com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(r6)
            if (r5 == 0) goto Laf
            X.02aX r0 = X.C703202i3.LIZIZ
            if (r0 != 0) goto Laf
            monitor-enter(r9)
            X.02aX r0 = X.C703202i3.LIZIZ     // Catch: java.lang.Throwable -> La5
            if (r0 != 0) goto Lae
            X.C703202i3.LIZIZ = r5     // Catch: java.lang.Throwable -> La5
            goto Lae
        La5:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        La8:
            r0 = move-exception
            r5 = r6
        Laa:
            com.ss.android.ugc.aweme.utils.FileUtils.LIZIZ(r5)
            throw r0
        Lae:
            monitor-exit(r9)
        Laf:
            java.lang.String r3 = "OpenForGoodH5Settings"
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "load local domains finished, duration: "
            r2.append(r0)
            long r0 = android.os.SystemClock.uptimeMillis()
            long r0 = r0 - r7
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C703402i5.LIZJ(r3, r0)
            X.02aX r0 = X.C703202i3.LIZIZ
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703202i3.LIZ():X.02aX");
    }
}
