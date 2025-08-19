package X;

import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* renamed from: X.02QC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02QC {
    public Method LIZ;
    public Method LIZIZ;
    public Method LIZJ;
    public Method LIZLLL;
    public Method LJ;
    public Method LJFF;
    public Field LJI;
    public Field LJII;

    public final Field LIZJ() {
        if (this.LJII == null) {
            try {
                this.LJII = LIZIZ(Reflect.on(Choreographer.getInstance()).field("mDisplayEventReceiver", new Class[0]).get().getClass(), Boolean.class, "mHavePendingVsync");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fw.DoubleReflectHelper", "getDoubleReflectHavePendingVsync", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.LJII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AccessibleObject LIZ(AccessibleObject accessibleObject) throws SecurityException {
        if (accessibleObject == 0) {
            return null;
        }
        if (accessibleObject instanceof Member) {
            Member member = (Member) accessibleObject;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return accessibleObject;
            }
        }
        if (!accessibleObject.isAccessible()) {
            accessibleObject.setAccessible(true);
        }
        return accessibleObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.fw.DoubleReflectHelper", "getClassReflectFields", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.reflect.Field LIZIZ(java.lang.Class r12, java.lang.Class r13, java.lang.String r14) {
        /*
            r11 = this;
            java.lang.String r6 = "c.b.fw.DoubleReflectHelper"
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            r7 = 1
            r8 = 0
            java.lang.reflect.Method r0 = r11.LIZJ     // Catch: java.lang.Exception -> L1d
            if (r0 != 0) goto L26
            java.lang.Class<java.lang.Class> r3 = java.lang.Class.class
            java.lang.String r2 = "getDeclaredField"
            java.lang.Class[] r1 = new java.lang.Class[r7]     // Catch: java.lang.Exception -> L1d
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r8] = r0     // Catch: java.lang.Exception -> L1d
            java.lang.reflect.Method r0 = r3.getDeclaredMethod(r2, r1)     // Catch: java.lang.Exception -> L1d
            r11.LIZJ = r0     // Catch: java.lang.Exception -> L1d
            goto L26
        L1d:
            r1 = move-exception
            java.lang.String r0 = "getClassReflectField"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r0, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L26:
            java.lang.reflect.Method r2 = r11.LIZJ
            r10 = 0
            if (r2 != 0) goto L2c
            return r10
        L2c:
            r1 = r12
        L2d:
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> L3e
            r0[r8] = r14     // Catch: java.lang.Exception -> L3e
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r1, r0)     // Catch: java.lang.Exception -> L3e
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0     // Catch: java.lang.Exception -> L3e
            java.lang.reflect.AccessibleObject r0 = LIZ(r0)     // Catch: java.lang.Exception -> L3e
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0     // Catch: java.lang.Exception -> L3e
            return r0
        L3e:
            r0 = move-exception
            java.lang.String r3 = "getDoubleReflectField"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            java.lang.Class r1 = r1.getSuperclass()
            if (r1 != 0) goto L2d
            java.lang.reflect.Method r0 = r11.LIZLLL     // Catch: java.lang.Exception -> L5e
            if (r0 != 0) goto L67
            java.lang.Class<java.lang.Class> r2 = java.lang.Class.class
            java.lang.String r1 = "getDeclaredFields"
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> L5e
            java.lang.reflect.Method r0 = r2.getDeclaredMethod(r1, r0)     // Catch: java.lang.Exception -> L5e
            r11.LIZLLL = r0     // Catch: java.lang.Exception -> L5e
            goto L67
        L5e:
            r1 = move-exception
            java.lang.String r0 = "getClassReflectFields"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r0, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L67:
            java.lang.reflect.Method r1 = r11.LIZLLL
            if (r1 != 0) goto L6c
            return r10
        L6c:
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L9f
            java.lang.Object r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r12, r0)     // Catch: java.lang.Exception -> L9f
            java.lang.reflect.Field[] r9 = (java.lang.reflect.Field[]) r9     // Catch: java.lang.Exception -> L9f
            int r7 = r9.length     // Catch: java.lang.Exception -> L9f
        L75:
            if (r8 >= r7) goto La6
            r2 = r9[r8]     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = r2.getName()     // Catch: java.lang.Exception -> L9f
            boolean r0 = r0.equals(r14)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L9c
            java.lang.Class r0 = r2.getType()     // Catch: java.lang.Exception -> L9f
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = r13.getName()     // Catch: java.lang.Exception -> L9f
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L9c
            java.lang.reflect.AccessibleObject r0 = LIZ(r2)     // Catch: java.lang.Exception -> L9f
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0     // Catch: java.lang.Exception -> L9f
            return r0
        L9c:
            int r8 = r8 + 1
            goto L75
        L9f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        La6:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02QC.LIZIZ(java.lang.Class, java.lang.Class, java.lang.String):java.lang.reflect.Field");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.fw.DoubleReflectHelper", "getClassReflectMethods", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.reflect.Method LIZLLL(java.lang.Class<?> r12, java.lang.String r13, java.lang.Class<?>... r14) {
        /*
            r11 = this;
            java.lang.String r6 = "c.b.fw.DoubleReflectHelper"
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            r7 = 2
            r9 = 1
            r8 = 0
            java.lang.reflect.Method r0 = r11.LIZ     // Catch: java.lang.Exception -> L22
            if (r0 != 0) goto L2b
            java.lang.Class<java.lang.Class> r3 = java.lang.Class.class
            java.lang.String r2 = "getDeclaredMethod"
            java.lang.Class[] r1 = new java.lang.Class[r7]     // Catch: java.lang.Exception -> L22
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r8] = r0     // Catch: java.lang.Exception -> L22
            java.lang.Class<java.lang.Class[]> r0 = java.lang.Class[].class
            r1[r9] = r0     // Catch: java.lang.Exception -> L22
            java.lang.reflect.Method r0 = r3.getDeclaredMethod(r2, r1)     // Catch: java.lang.Exception -> L22
            r11.LIZ = r0     // Catch: java.lang.Exception -> L22
            goto L2b
        L22:
            r1 = move-exception
            java.lang.String r0 = "getClassReflectMethod"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r0, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L2b:
            java.lang.reflect.Method r2 = r11.LIZ
            r10 = 0
            if (r2 != 0) goto L31
            return r10
        L31:
            r1 = r12
        L32:
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> L45
            r0[r8] = r13     // Catch: java.lang.Exception -> L45
            r0[r9] = r14     // Catch: java.lang.Exception -> L45
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r1, r0)     // Catch: java.lang.Exception -> L45
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch: java.lang.Exception -> L45
            java.lang.reflect.AccessibleObject r0 = LIZ(r0)     // Catch: java.lang.Exception -> L45
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch: java.lang.Exception -> L45
            return r0
        L45:
            r0 = move-exception
            java.lang.String r3 = "getDoubleReflectMethod"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            java.lang.Class r1 = r1.getSuperclass()
            if (r1 != 0) goto L32
            java.lang.reflect.Method r0 = r11.LIZIZ     // Catch: java.lang.Exception -> L65
            if (r0 != 0) goto L6e
            java.lang.Class<java.lang.Class> r2 = java.lang.Class.class
            java.lang.String r1 = "getDeclaredMethods"
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> L65
            java.lang.reflect.Method r0 = r2.getDeclaredMethod(r1, r0)     // Catch: java.lang.Exception -> L65
            r11.LIZIZ = r0     // Catch: java.lang.Exception -> L65
            goto L6e
        L65:
            r1 = move-exception
            java.lang.String r0 = "getClassReflectMethods"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r0, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L6e:
            java.lang.reflect.Method r1 = r11.LIZIZ
            if (r1 != 0) goto L73
            return r10
        L73:
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L9e
            java.lang.Object r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r12, r0)     // Catch: java.lang.Exception -> L9e
            java.lang.reflect.Method[] r9 = (java.lang.reflect.Method[]) r9     // Catch: java.lang.Exception -> L9e
            int r7 = r9.length     // Catch: java.lang.Exception -> L9e
        L7c:
            if (r8 >= r7) goto La5
            r2 = r9[r8]     // Catch: java.lang.Exception -> L9e
            java.lang.String r0 = r2.getName()     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.equals(r13)     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L9b
            java.lang.Class[] r0 = r2.getParameterTypes()     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L9b
            int r1 = r0.length     // Catch: java.lang.Exception -> L9e
            int r0 = r14.length     // Catch: java.lang.Exception -> L9e
            if (r1 != r0) goto L9b
            java.lang.reflect.AccessibleObject r0 = LIZ(r2)     // Catch: java.lang.Exception -> L9e
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch: java.lang.Exception -> L9e
            return r0
        L9b:
            int r8 = r8 + 1
            goto L7c
        L9e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        La5:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02QC.LIZLLL(java.lang.Class, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }
}
