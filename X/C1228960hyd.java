package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.HashMap;

/* renamed from: X.0hyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228960hyd {
    public static boolean LIZ;
    public static final boolean LIZIZ = new SSettingKey<Boolean>() { // from class: X.0Onz
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue().booleanValue();

    public static void LIZIZ(InterfaceC1126704Mc interfaceC1126704Mc, boolean z) {
        if (!LIZ && interfaceC1126704Mc != null) {
            interfaceC1126704Mc.LIZ(z);
            LIZ = true;
        }
    }

    public static void LIZJ(long j, String str) {
        if (!LIZIZ) {
            return;
        }
        HashMap map = new HashMap();
        map.put("success", str);
        map.put("duration", String.valueOf(System.currentTimeMillis() - j));
        C2359291HGy.LIZLLL().sendLog("ttlive_window_utils_error_alog_upload", map, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.app.Activity r14, boolean r15, final X.InterfaceC1126704Mc r16) {
        /*
            java.lang.String r10 = "1"
            java.lang.String r7 = "con1ttra10"
            java.lang.String r6 = "c.b.a.li.ch.ut.win4"
            r3 = 0
            X.C1228960hyd.LIZ = r3
            r9 = r14
            boolean r1 = com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager.LIZJ(r9)
            boolean r0 = r9.isTaskRoot()
            r8 = r16
            if (r0 != 0) goto L18
            if (r15 == 0) goto L1e
        L18:
            if (r1 != 0) goto L1e
            LIZIZ(r8, r3)
            return
        L1e:
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.Class[] r13 = r0.getDeclaredClasses()     // Catch: java.lang.Throwable -> L90
            int r12 = r13.length     // Catch: java.lang.Throwable -> L90
            r11 = 0
            r16 = 0
        L2c:
            if (r11 >= r12) goto L41
            r2 = r13[r11]     // Catch: java.lang.Throwable -> L90
            java.lang.String r1 = r2.getSimpleName()     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = "TranslucentConversionListener"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L3e
            r16 = r2
        L3e:
            int r11 = r11 + 1
            goto L2c
        L41:
            r13 = 1
            if (r16 == 0) goto L56
            X.0hye r2 = new X.0hye     // Catch: java.lang.Throwable -> L90
            r2.<init>()     // Catch: java.lang.Throwable -> L90
            java.lang.ClassLoader r1 = r16.getClassLoader()     // Catch: java.lang.Throwable -> L90
            java.lang.Class[] r0 = new java.lang.Class[r13]     // Catch: java.lang.Throwable -> L90
            r0[r3] = r16     // Catch: java.lang.Throwable -> L90
            java.lang.Object r15 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(r1, r0, r2)     // Catch: java.lang.Throwable -> L90
            goto L57
        L56:
            r15 = 0
        L57:
            java.lang.Class<android.app.Activity> r2 = android.app.Activity.class
            java.lang.String r1 = "getActivityOptions"
            java.lang.Class[] r0 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L93
            java.lang.reflect.Method r1 = r2.getDeclaredMethod(r1, r0)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L93
            r1.setAccessible(r13)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L93
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L93
            java.lang.Object r14 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r9, r0)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> L93
            goto L72
        L6b:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r10)     // Catch: java.lang.Throwable -> L93
            r14 = 0
        L72:
            java.lang.Class<android.app.Activity> r12 = android.app.Activity.class
            java.lang.String r11 = "convertToTranslucent"
            r2 = 2
            java.lang.Class[] r1 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L93
            r1[r3] = r16     // Catch: java.lang.Throwable -> L93
            java.lang.Class<android.app.ActivityOptions> r0 = android.app.ActivityOptions.class
            r1[r13] = r0     // Catch: java.lang.Throwable -> L93
            java.lang.reflect.Method r1 = r12.getDeclaredMethod(r11, r1)     // Catch: java.lang.Throwable -> L93
            r1.setAccessible(r13)     // Catch: java.lang.Throwable -> L93
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L93
            r0[r3] = r15     // Catch: java.lang.Throwable -> L93
            r0[r13] = r14     // Catch: java.lang.Throwable -> L93
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r9, r0)     // Catch: java.lang.Throwable -> L93
            goto L9c
        L90:
            r1 = move-exception
            r15 = 0
            goto L94
        L93:
            r1 = move-exception
        L94:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r10)
            LIZIZ(r8, r3)
        L9c:
            if (r15 != 0) goto Laa
            LIZIZ(r8, r3)
        La1:
            android.view.Window r1 = r9.getWindow()
            r0 = 0
            r1.setBackgroundDrawable(r0)
            return
        Laa:
            boolean r0 = X.C1228960hyd.LIZ
            if (r0 != 0) goto La1
            X.04UT r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Long>() { // from class: X.04UT
                static {
                    /*
                        X.04UT r0 = new X.04UT
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.04UT) X.04UT.LIZ X.04UT
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C04UT.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        r0 = 500(0x1f4, double:2.47E-321)
                        java.lang.Long r2 = java.lang.Long.valueOf(r0)
                        java.lang.String r1 = "live_window_utils_opt"
                        java.lang.String r0 = "直播windowUtils接口优化"
                        r3.<init>(r1, r0, r2, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C04UT.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            long r2 = r0.longValue()
            r6 = 0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 <= 0) goto La1
            android.os.Handler r1 = com.ss.android.videoshop.utils.GlobalHandler.getMainHandler()
            X.0hyf r0 = new X.0hyf
            r0.<init>()
            r1.postDelayed(r0, r2)
            goto La1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1228960hyd.LIZ(android.app.Activity, boolean, X.04Mc):void");
    }
}
