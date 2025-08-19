package com.alibaba.a.b.f;

import com.GlobalProxyLancet;
import com.alibaba.a.b.d.i;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes41.dex */
public class c implements b {
    public String a;
    public String b;
    public Object c;
    public Object d;
    public Class e;
    public Field f;
    public Field g;
    public Field h;
    public Method i;
    public int j = 1;
    public boolean k;

    public c(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0078 A[Catch: all -> 0x00c3, TRY_ENTER, TryCatch #0 {all -> 0x00c3, blocks: (B:16:0x004a, B:19:0x0078, B:30:0x00a7, B:26:0x0099, B:23:0x008a, B:24:0x0091, B:17:0x006e), top: B:39:0x004a, outer: #5, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void b() {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.k     // Catch: java.lang.Throwable -> Lcf
            if (r0 == 0) goto L7
            monitor-exit(r7)
            return
        L7:
            r6 = 0
            r4 = 1
            r5 = 0
            java.lang.String r0 = "com.alibaba.wireless.security.open.SecurityGuardManager"
            java.lang.Class r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = "getInstance"
            java.lang.Class[] r1 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L3d
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r1[r5] = r0     // Catch: java.lang.Throwable -> L3d
            java.lang.reflect.Method r3 = r2.getMethod(r3, r1)     // Catch: java.lang.Throwable -> L3d
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L3d
            android.content.Context r0 = com.alibaba.a.b.a.c()     // Catch: java.lang.Throwable -> L3d
            r1[r5] = r0     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r3, r6, r1)     // Catch: java.lang.Throwable -> L3d
            r7.c = r0     // Catch: java.lang.Throwable -> L3d
            java.lang.String r1 = "getSecureSignatureComp"
            java.lang.Class[] r0 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L3d
            java.lang.reflect.Method r3 = r2.getMethod(r1, r0)     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r1 = r7.c     // Catch: java.lang.Throwable -> L3d
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r3, r1, r0)     // Catch: java.lang.Throwable -> L3d
            r7.d = r0     // Catch: java.lang.Throwable -> L3d
            goto L4a
        L3d:
            r3 = move-exception
            goto L41
        L3f:
            r3 = move-exception
            r2 = r6
        L41:
            java.lang.String r1 = "SecurityRequestAuth"
            java.lang.String r0 = "initSecurityCheck"
            com.alibaba.a.b.d.i.a(r1, r0, r3)     // Catch: java.lang.Throwable -> Lcf
            if (r2 == 0) goto Lcb
        L4a:
            java.lang.String r0 = "com.alibaba.wireless.security.open.SecurityGuardParamContext"
            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lc3
            r7.e = r1     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = "appKey"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> Lc3
            r7.f = r0     // Catch: java.lang.Throwable -> Lc3
            java.lang.Class r1 = r7.e     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = "paramMap"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> Lc3
            r7.g = r0     // Catch: java.lang.Throwable -> Lc3
            java.lang.Class r1 = r7.e     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = "requestType"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> Lc3
            r7.h = r0     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = "isOpen"
            java.lang.Class[] r0 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L89
            java.lang.reflect.Method r2 = r2.getMethod(r1, r0)     // Catch: java.lang.Throwable -> L89
            if (r2 == 0) goto L91
            java.lang.Object r1 = r7.c     // Catch: java.lang.Throwable -> Lc3
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lc3
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r1, r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> Lc3
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto La5
            goto La3
        L89:
            r2 = move-exception
            java.lang.String r1 = "SecurityRequestAuth"
            java.lang.String r0 = "initSecurityCheck"
            com.alibaba.a.b.d.i.a(r1, r0, r2)     // Catch: java.lang.Throwable -> Lc3
        L91:
            java.lang.String r0 = "com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent"
            java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L98
            goto La1
        L98:
            r2 = move-exception
            java.lang.String r1 = "SecurityRequestAuth"
            java.lang.String r0 = "initSecurityCheck"
            com.alibaba.a.b.d.i.a(r1, r0, r2)     // Catch: java.lang.Throwable -> Lc3
            goto La3
        La1:
            if (r0 != 0) goto La5
        La3:
            r0 = 1
            goto La7
        La5:
            r0 = 12
        La7:
            r7.j = r0     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = "com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r2 = "signRequest"
            r0 = 2
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> Lc3
            java.lang.Class r0 = r7.e     // Catch: java.lang.Throwable -> Lc3
            r1[r5] = r0     // Catch: java.lang.Throwable -> Lc3
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r4] = r0     // Catch: java.lang.Throwable -> Lc3
            java.lang.reflect.Method r0 = r3.getMethod(r2, r1)     // Catch: java.lang.Throwable -> Lc3
            r7.i = r0     // Catch: java.lang.Throwable -> Lc3
            goto Lcb
        Lc3:
            r2 = move-exception
            java.lang.String r1 = "SecurityRequestAuth"
            java.lang.String r0 = "initSecurityCheck"
            com.alibaba.a.b.d.i.a(r1, r0, r2)     // Catch: java.lang.Throwable -> Lcf
        Lcb:
            r7.k = r4     // Catch: java.lang.Throwable -> Lcf
            monitor-exit(r7)
            return
        Lcf:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.a.b.f.c.b():void");
    }

    @Override // com.alibaba.a.b.f.b
    public String a() {
        return this.a;
    }

    @Override // com.alibaba.a.b.f.b
    public String a(String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException {
        Class cls;
        if (!this.k) {
            b();
        }
        if (this.a == null) {
            i.a("SecurityRequestAuth", "There is no appkey,please check it!");
            return null;
        }
        if (str != null && this.c != null && (cls = this.e) != null && this.f != null && this.g != null && this.h != null && this.i != null && this.d != null) {
            try {
                Object objNewInstance = cls.newInstance();
                this.f.set(objNewInstance, this.a);
                ((Map) this.g.get(objNewInstance)).put("INPUT", str);
                this.h.set(objNewInstance, Integer.valueOf(this.j));
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.i, this.d, new Object[]{objNewInstance, this.b});
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }
}
