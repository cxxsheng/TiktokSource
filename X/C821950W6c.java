package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0W6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C821950W6c {
    public static final byte[] LIZ = new byte[0];
    public static final ConcurrentHashMap<String, byte[]> LIZIZ = new ConcurrentHashMap<>();
    public static final C0HNR LIZJ = new C0HNR(null);

    /* JADX WARN: Removed duplicated region for block: B:14:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Process LIZ(java.lang.Runtime r10, java.lang.String r11) throws java.io.IOException {
        /*
            java.util.concurrent.ConcurrentHashMap<java.lang.String, byte[]> r0 = X.C821950W6c.LIZIZ
            java.lang.Object r3 = r0.get(r11)
            byte[] r3 = (byte[]) r3
            java.lang.String r2 = "ProcessCacheManage"
            if (r3 != 0) goto L8d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getCacheableProcess ReReadProcess "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.alog.Log.i(r2, r0)
            r2 = 102900(0x191f4, float:1.44194E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L88
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            r1 = 0
            r7[r1] = r11
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L88
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)Ljava/lang/Process;"
            r9.<init>(r1, r0)
            r0 = -1418989444(0xffffffffab6bf07c, float:-8.382251E-13)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102900(0x191f4, float:1.44194E-40)
            java.lang.String r4 = "java/lang/Runtime"
            java.lang.String r5 = "exec"
            java.lang.String r8 = "java.lang.Process"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7b
            java.lang.String r4 = "java/lang/Runtime"
            java.lang.String r5 = "exec"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
            java.lang.Process r8 = (java.lang.Process) r8
        L6e:
            X.0WMs r1 = new X.0WMs
            r1.<init>(r8)
            X.0W6d r0 = new X.0W6d
            r0.<init>(r1, r11)
            r1.LIZIZ = r0
            return r1
        L7b:
            java.lang.Process r8 = r6.exec(r11)
            java.lang.String r4 = "java/lang/Runtime"
            java.lang.String r5 = "exec"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L6e
        L88:
            java.lang.Process r8 = r6.exec(r11)
            goto L6e
        L8d:
            byte[] r0 = X.C821950W6c.LIZ
            if (r0 != r3) goto La7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getCacheableProcess INVALID_RESULT "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.alog.Log.i(r2, r0)
            X.0HNR r0 = X.C821950W6c.LIZJ
            return r0
        La7:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getCacheableProcess ContentInputStreamProcess "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.alog.Log.i(r2, r0)
            X.0HNR r0 = new X.0HNR
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C821950W6c.LIZ(java.lang.Runtime, java.lang.String):java.lang.Process");
    }
}
