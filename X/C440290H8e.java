package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0H8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440290H8e {
    public static String LIZJ(String str) throws NoSuchAlgorithmException {
        if (str != null && str.length() != 0) {
            StringBuffer stringBuffer = new StringBuffer();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(str.getBytes());
                byte[] bArrDigest = messageDigest.digest();
                for (int i = 0; i < bArrDigest.length; i++) {
                    byte b = bArrDigest[i];
                    if ((b & 255) < 16) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("0");
                        sb.append(Integer.toHexString(bArrDigest[i] & 255));
                        stringBuffer.append(StringBuilderCache.release(sb));
                    } else {
                        stringBuffer.append(Integer.toHexString(b & 255));
                    }
                }
            } catch (NoSuchAlgorithmException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.sta3.sta61", "md", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return stringBuffer.toString();
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r20) {
        /*
            java.lang.String r1 = "activity"
            r0 = r20
            java.lang.Object r7 = r0.getSystemService(r1)
            android.app.ActivityManager r7 = (android.app.ActivityManager) r7
            r2 = 101303(0x18bb7, float:1.41956E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7)
            r11 = 0
            if (r1 != 0) goto L94
            java.lang.Object[] r8 = new java.lang.Object[r11]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7, r8)
            if (r1 != 0) goto L94
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()Ljava/util/List;"
            r10.<init>(r11, r1)
            r1 = -529896881(0xffffffffe06a6a4f, float:-6.75656E19)
            r10.setHashTokenValue(r1)
            r10.psm = r11
            r4 = 101303(0x18bb7, float:1.41956E-40)
            java.lang.String r5 = "android/app/ActivityManager"
            java.lang.String r6 = "getRunningAppProcesses"
            java.lang.String r9 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L7c
            java.lang.String r5 = "android/app/ActivityManager"
            java.lang.String r6 = "getRunningAppProcesses"
            java.lang.Object r9 = r2.getReturnValue()
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r2.getReturnValue()
            java.util.List r1 = (java.util.List) r1
        L54:
            r3 = 1
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r0 = r0.getPackageName()
            r2[r11] = r0
            java.lang.String r0 = "%s:safemode"
            java.lang.String r2 = java.lang.String.format(r0, r2)
            java.util.Iterator r1 = r1.iterator()
        L67:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r0 = r1.next()
            android.app.ActivityManager$RunningAppProcessInfo r0 = (android.app.ActivityManager.RunningAppProcessInfo) r0
            java.lang.String r0 = r0.processName
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L67
            return r3
        L7c:
            java.util.List r1 = r7.getRunningAppProcesses()
            java.lang.String r14 = "android/app/ActivityManager"
            java.lang.String r15 = "getRunningAppProcesses"
            r20 = 1
            r12 = r3
            r13 = r4
            r16 = r7
            r17 = r8
            r18 = r1
            r19 = r10
            r12.postInvoke(r13, r14, r15, r16, r17, r18, r19, r20)
            goto L54
        L94:
            java.util.List r1 = r7.getRunningAppProcesses()
            goto L54
        L99:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C440290H8e.LIZ(android.content.Context):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r19) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C440290H8e.LIZIZ(android.content.Context):boolean");
    }

    public static void LIZLLL(int i, Exception exc) {
        InterfaceC2371021Hkv interfaceC2371021Hkv = C2370781HkX.LJIJI.LIZIZ;
        if (interfaceC2371021Hkv != null) {
            interfaceC2371021Hkv.reportException(i, exc);
        }
        C2370841Hkd.LIZJ(String.format("reportInnerExceptionInStage %d", Integer.valueOf(i)), exc);
    }
}
