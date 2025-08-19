package X;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0iOE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244830iOE {
    public static final Map<String, Integer> LIZ = new ConcurrentHashMap();

    public static void LIZJ() {
        Iterator it = ((ConcurrentHashMap) LIZ).keySet().iterator();
        while (it.hasNext()) {
            LIZIZ((String) it.next());
        }
    }

    public static void LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            ((ConcurrentHashMap) LIZ).put(str, -3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r6, java.lang.String r7) {
        /*
            X.0iTG r1 = X.C1247950iTG.LJIILIIL
            java.lang.String r0 = "LifecycleMonitor.get()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            boolean r0 = r1.LJFF()
            r1 = -3
            if (r0 == 0) goto L94
            java.util.Map<java.lang.String, java.lang.Integer> r0 = X.C1244830iOE.LIZ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.get(r7)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L94
            int r2 = r0.intValue()
        L1e:
            java.lang.String r5 = "checkSelfPermission: "
            java.lang.String r4 = "EventPermissionUtils"
            if (r2 != r1) goto L96
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L92
            int r1 = android.os.Process.myPid()
            int r0 = android.os.Process.myUid()
            int r1 = r6.checkPermission(r7, r1, r0)
            r0 = -1
            if (r1 != r0) goto L5f
            r2 = -1
        L3a:
            java.util.Map<java.lang.String, java.lang.Integer> r1 = X.C1244830iOE.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            r1.put(r7, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r7)
            java.lang.String r0 = " -> status="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1247770iSy.LIZIZ(r4, r0)
            return r2
        L5f:
            java.lang.String r3 = X.C0HKI.LIZLLL(r7)
            if (r3 == 0) goto L92
            int r1 = android.os.Build.VERSION.SDK_INT
            java.lang.String r0 = "appops"
            java.lang.Object r2 = r6.getSystemService(r0)
            android.app.AppOpsManager r2 = (android.app.AppOpsManager) r2
            if (r2 == 0) goto L92
            r0 = 29
            if (r1 < r0) goto L85
            int r1 = android.os.Process.myUid()
            java.lang.String r0 = r6.getPackageName()
            int r0 = r2.unsafeCheckOpNoThrow(r3, r1, r0)
        L81:
            if (r0 == 0) goto L92
            r2 = -2
            goto L3a
        L85:
            int r1 = android.os.Process.myUid()
            java.lang.String r0 = r6.getPackageName()
            int r0 = r2.checkOpNoThrow(r3, r1, r0)
            goto L81
        L92:
            r2 = 0
            goto L3a
        L94:
            r2 = -3
            goto L1e
        L96:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r7)
            java.lang.String r0 = " -> used cache, status="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1247770iSy.LIZIZ(r4, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1244830iOE.LIZ(android.content.Context, java.lang.String):int");
    }
}
