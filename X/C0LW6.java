package X;

import android.graphics.Paint;
import com.bytedance.common.utility.Logger;

/* renamed from: X.0LW6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LW6 {
    public static volatile long LIZ;
    public static volatile String LIZIZ;
    public static final Paint LIZJ = new Paint(6);
    public static C548330LVs LIZLLL;

    public static C548330LVs LIZ() {
        if (LIZLLL == null) {
            try {
                LIZLLL = new C548330LVs();
                C2317371Fga.LJ();
            } catch (Exception e) {
                Logger.throwException(e);
            }
        }
        return LIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    static {
        /*
            X.0LW6 r0 = new X.0LW6
            r0 = -1
            X.C0LW6.LIZ = r0
            android.graphics.Paint r1 = new android.graphics.Paint
            r0 = 6
            r1.<init>(r0)
            X.C0LW6.LIZJ = r1
            java.lang.String r0 = X.C0LW6.LIZIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r3 = ""
            if (r0 != 0) goto L30
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = X.C0LW6.LIZ
            long r4 = r4 - r0
            r1 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L30
            java.lang.String r1 = X.C0LW6.LIZIZ
        L27:
            java.lang.String r0 = "mounted"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4d
            goto L41
        L30:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3f
            X.C0LW6.LIZ = r0     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()     // Catch: java.lang.Throwable -> L3f
            X.C0LW6.LIZIZ = r0     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = X.C0LW6.LIZIZ     // Catch: java.lang.Throwable -> L3f
            goto L27
        L3f:
            r1 = r3
            goto L27
        L41:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Throwable -> L4d
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L4d
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r0)     // Catch: java.lang.Throwable -> L4d
            if (r0 != 0) goto L52
        L4d:
            java.io.File r0 = new java.io.File
            r0.<init>(r3)
        L52:
            java.lang.String r0 = r0.getAbsolutePath()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = "/tt_video/vesdk/xg/workspace/"
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LW6.<clinit>():void");
    }
}
