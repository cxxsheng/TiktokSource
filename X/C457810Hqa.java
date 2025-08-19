package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Hqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457810Hqa {
    public static final ConcurrentHashMap<C457870Hqg, Object> LIZ = new ConcurrentHashMap<>();
    public static final Object LIZIZ = new Object();
    public static final Object LIZJ = new Object();
    public static boolean LIZLLL = false;

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZIZ(long r11, int r13, android.content.Intent r14) {
        /*
            android.content.ComponentName r6 = r14.getComponent()
            if (r6 != 0) goto L9
            java.lang.Object r0 = X.C457810Hqa.LIZIZ
            return r0
        L9:
            r2 = 101322(0x18bca, float:1.41982E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L6b
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L6b
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r9.<init>(r1, r0)
            r0 = 1521076548(0x5aa9c944, float:2.38952825E16)
            r9.setHashTokenValue(r0)
            r0 = 1
            r9.psm = r0
            r3 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r4 = "android/content/ComponentName"
            java.lang.String r5 = "getPackageName"
            java.lang.String r8 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5e
            java.lang.String r4 = "android/content/ComponentName"
            java.lang.String r5 = "getPackageName"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
            java.lang.String r8 = (java.lang.String) r8
        L55:
            java.lang.String r0 = r6.getClassName()
            java.lang.Object r0 = LIZ(r13, r11, r8, r0)
            return r0
        L5e:
            java.lang.String r8 = r6.getPackageName()
            java.lang.String r4 = "android/content/ComponentName"
            java.lang.String r5 = "getPackageName"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L55
        L6b:
            java.lang.String r8 = r6.getPackageName()
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C457810Hqa.LIZIZ(long, int, android.content.Intent):java.lang.Object");
    }

    public static Object LIZ(int i, long j, String str, String str2) {
        if (!C709802j7.LIZ().equals(str)) {
            return LIZIZ;
        }
        return LIZ.get(new C457870Hqg(i, str, str2, j));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(int r13, android.content.Intent r14, long r15, java.lang.Object r17) {
        /*
            android.content.ComponentName r6 = r14.getComponent()
            r2 = 101322(0x18bca, float:1.41982E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L69
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L69
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r9.<init>(r1, r0)
            r0 = 1684129719(0x6461c7b7, float:1.6659634E22)
            r9.setHashTokenValue(r0)
            r0 = 1
            r9.psm = r0
            r3 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r4 = "android/content/ComponentName"
            java.lang.String r5 = "getPackageName"
            java.lang.String r8 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5c
            java.lang.String r4 = "android/content/ComponentName"
            java.lang.String r5 = "getPackageName"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
            java.lang.String r8 = (java.lang.String) r8
        L50:
            java.lang.String r14 = r6.getClassName()
            r11 = r17
            r9 = r15
            r12 = r8
            LIZJ(r9, r11, r12, r13, r14)
            return
        L5c:
            java.lang.String r8 = r6.getPackageName()
            java.lang.String r4 = "android/content/ComponentName"
            java.lang.String r5 = "getPackageName"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L50
        L69:
            java.lang.String r8 = r6.getPackageName()
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C457810Hqa.LIZLLL(int, android.content.Intent, long, java.lang.Object):void");
    }

    public static void LIZJ(long j, Object obj, String str, int i, String str2) {
        C457870Hqg c457870Hqg = new C457870Hqg(i, str, str2, j);
        if (obj == null) {
            obj = LIZJ;
        }
        LIZ.put(c457870Hqg, obj);
    }
}
