package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;

/* renamed from: X.0I9C, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I9C {
    public static int LJ = -1;
    public final PackageManager LIZ;
    public final ComponentName LIZIZ;
    public final boolean LIZJ;
    public final SharedPreferences LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0I9C(android.content.Context r12, X.C466050I9g r13) {
        /*
            r11 = this;
            r11.<init>()
            android.content.Context r0 = r12.getApplicationContext()
            android.content.SharedPreferences r3 = X.C466460IAv.LIZ(r12, r13)
            r11.LIZLLL = r3
            android.content.pm.PackageManager r2 = r0.getPackageManager()
            r11.LIZ = r2
            android.content.ComponentName r1 = new android.content.ComponentName
            java.lang.Class<com.bytedance.bdinstall.migrate.MigrateDetectorActivity> r0 = com.bytedance.bdinstall.migrate.MigrateDetectorActivity.class
            r1.<init>(r12, r0)
            r11.LIZIZ = r1
            int r10 = X.C0I9C.LJ
            r0 = -1
            r9 = 0
            if (r10 != r0) goto L28
            int r10 = r2.getComponentEnabledSetting(r1)     // Catch: java.lang.Exception -> L6f
            X.C0I9C.LJ = r10     // Catch: java.lang.Exception -> L6f
        L28:
            java.lang.String r0 = "component_state"
            int r8 = r3.getInt(r0, r9)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "MigrateDetector#isMigrateInternal cs="
            r7.<init>(r0)
            java.lang.String r6 = "UNKNOWN"
            java.lang.String r5 = "STATE_DISABLED"
            java.lang.String r4 = "STATE_ENABLED"
            java.lang.String r3 = "STATE_DEFAULT"
            r2 = 2
            r1 = 1
            if (r10 == 0) goto L6d
            if (r10 == r1) goto L6b
            if (r10 == r2) goto L69
            r0 = r6
        L46:
            r7.append(r0)
            java.lang.String r0 = " ss="
            r7.append(r0)
            if (r8 == 0) goto L67
            if (r8 == r1) goto L65
            if (r8 != r2) goto L55
            r6 = r5
        L55:
            r7.append(r6)
            java.lang.String r0 = r7.toString()
            X.C0I9Q.LIZ(r0)
            if (r10 != 0) goto L7b
            if (r8 != r2) goto L7b
            r9 = 1
            goto L7b
        L65:
            r6 = r4
            goto L55
        L67:
            r6 = r3
            goto L55
        L69:
            r0 = r5
            goto L46
        L6b:
            r0 = r4
            goto L46
        L6d:
            r0 = r3
            goto L46
        L6f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bdinstall.mig1.MigrateDetector"
            java.lang.String r0 = "isMigrateInternal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L7b:
            r11.LIZJ = r9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MigrateDetector#constructor migrate="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0I9Q.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I9C.<init>(android.content.Context, X.0I9g):void");
    }

    public static void LIZ(Context context, C466050I9g c466050I9g, String str, boolean z) {
        SharedPreferences.Editor editorEdit = C466460IAv.LIZ(context, c466050I9g).edit();
        editorEdit.putString("old_did", str);
        if (z) {
            editorEdit.putBoolean("is_migrate", true);
        } else {
            editorEdit.remove("is_migrate");
        }
        editorEdit.apply();
    }
}
