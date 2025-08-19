package com.alibaba.a.a;

import android.app.Application;
import android.text.TextUtils;
import com.alibaba.a.b.d.l;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public final class b {
    public static boolean a;
    public static volatile boolean b;
    public static Application c;

    public static class a {
        public static void a(int i) {
            com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.ALARM;
            fVar.c(i);
            b.a(fVar, i);
        }

        public static void a(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    com.alibaba.a.b.d.i.a("AppMonitorDelegate", "module & monitorPoint must not null");
                    return;
                }
                com.alibaba.a.b.b.a.i();
                HashMap map2 = new HashMap();
                map2.put("_status", "0");
                if (b.b && com.alibaba.a.b.a.a.c()) {
                    com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.ALARM;
                    if (fVar.b() && (b.a || com.alibaba.a.a.d.j.a(str, str2, Boolean.FALSE, map2))) {
                        com.alibaba.a.b.d.i.a("AppMonitorDelegate", "commitFail module:", str, " monitorPoint:", str2, " errorCode:", str4, "errorMsg:", str5);
                        com.alibaba.a.b.b.a.j();
                        com.alibaba.a.a.a.e.a().a(fVar.a(), str, str2, str3, str4, str5, map);
                        return;
                    }
                }
                com.alibaba.a.b.d.i.a("log discard !", "");
            } catch (Throwable th) {
                com.alibaba.a.a.b.b.a(th);
            }
        }

        public static void a(String str, String str2, String str3, String str4, Map<String, String> map) {
            a(str, str2, null, str3, str4, map);
        }

        public static void a(String str, String str2, String str3, Map<String, String> map) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    com.alibaba.a.b.d.i.a("AppMonitorDelegate", "module & monitorPoint must not null");
                    return;
                }
                com.alibaba.a.b.b.a.i();
                if (b.b && com.alibaba.a.b.a.a.c()) {
                    com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.ALARM;
                    if (fVar.b() && (b.a || com.alibaba.a.a.d.j.a(str, str2, Boolean.TRUE, (Map<String, String>) null))) {
                        com.alibaba.a.b.d.i.a("AppMonitorDelegate", "commitSuccess module:", str, " monitorPoint:", str2);
                        com.alibaba.a.b.b.a.j();
                        com.alibaba.a.a.a.e.a().a(fVar.a(), str, str2, str3, map);
                        return;
                    }
                }
                com.alibaba.a.b.d.i.a("log discard !", "");
            } catch (Throwable th) {
                com.alibaba.a.a.b.b.a(th);
            }
        }

        public static void a(String str, String str2, Map<String, String> map) {
            a(str, str2, null, map);
        }

        public static boolean a(String str, String str2) {
            return com.alibaba.a.a.d.j.a(com.alibaba.a.a.a.f.ALARM, str, str2);
        }

        public static void b(int i) {
            com.alibaba.a.a.d.j.a().a(com.alibaba.a.a.a.f.ALARM, i);
        }
    }

    /* renamed from: com.alibaba.a.a.b$b, reason: collision with other inner class name */
    public static class C0011b {
        public static void a(int i) {
            com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.COUNTER;
            fVar.c(i);
            b.a(fVar, i);
        }

        public static void a(String str, String str2, double d, Map<String, String> map) {
            a(str, str2, null, d, map);
        }

        public static void a(String str, String str2, String str3, double d, Map<String, String> map) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    com.alibaba.a.b.d.i.a("AppMonitorDelegate", "module & monitorPoint must not null");
                    return;
                }
                com.alibaba.a.b.b.a.g();
                if (b.b && com.alibaba.a.b.a.a.c()) {
                    com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.COUNTER;
                    if (fVar.b()) {
                        if (b.a || com.alibaba.a.a.d.j.a(fVar, str, str2)) {
                            com.alibaba.a.b.d.i.a("AppMonitorDelegate", "commitCount module: ", str, " monitorPoint: ", str2, " value: ", Double.valueOf(d));
                            com.alibaba.a.b.b.a.h();
                            com.alibaba.a.a.a.e.a().a(fVar.a(), str, str2, str3, d, map);
                        }
                    }
                }
            } catch (Throwable th) {
                com.alibaba.a.a.b.b.a(th);
            }
        }

        public static boolean a(String str, String str2) {
            return com.alibaba.a.a.d.j.a(com.alibaba.a.a.a.f.COUNTER, str, str2);
        }

        public static void b(int i) {
            com.alibaba.a.a.d.j.a().a(com.alibaba.a.a.a.f.COUNTER, i);
        }
    }

    public static class c {
        public static void a(int i) {
            com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.OFFLINE_COUNTER;
            fVar.c(i);
            b.a(fVar, i);
        }

        public static void a(String str, String str2, double d) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    com.alibaba.a.b.d.i.a("AppMonitorDelegate", "module & monitorPoint must not null");
                    return;
                }
                com.alibaba.a.b.b.a.e();
                if (b.b && com.alibaba.a.b.a.a.c()) {
                    com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.OFFLINE_COUNTER;
                    if (fVar.b()) {
                        if (b.a || com.alibaba.a.a.d.j.a(fVar, str, str2)) {
                            com.alibaba.a.b.d.i.a("AppMonitorDelegate", "commitOffLineCount module: ", str, " monitorPoint: ", str2, " value: ", Double.valueOf(d));
                            com.alibaba.a.b.b.a.f();
                            com.alibaba.a.a.a.e.a().a(fVar.a(), str, str2, (String) null, d, (Map<String, String>) null);
                        }
                    }
                }
            } catch (Throwable th) {
                com.alibaba.a.a.b.b.a(th);
            }
        }

        public static boolean a(String str, String str2) {
            return com.alibaba.a.a.d.j.a(com.alibaba.a.a.a.f.OFFLINE_COUNTER, str, str2);
        }

        public static void b(int i) {
            com.alibaba.a.a.d.j.a().a(com.alibaba.a.a.a.f.OFFLINE_COUNTER, i);
        }
    }

    public static class d {
        public static void a(int i) {
            com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.STAT;
            fVar.c(i);
            b.a(fVar, i);
        }

        public static void a(String str, String str2, double d, Map<String, String> map) {
            a(str, str2, (com.alibaba.a.a.g.d) null, d, map);
        }

        public static void a(String str, String str2, com.alibaba.a.a.g.d dVar, double d, Map<String, String> map) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    com.alibaba.a.b.d.i.a("AppMonitorDelegate", "module & monitorPoint must not null");
                    return;
                }
                com.alibaba.a.b.b.a.c();
                if (b.b && com.alibaba.a.b.a.a.c()) {
                    com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.STAT;
                    if (fVar.b()) {
                        if (b.a || com.alibaba.a.a.d.j.a(fVar, str, str2)) {
                            com.alibaba.a.b.d.i.a("AppMonitorDelegate", "statEvent commit. module: ", str, " monitorPoint: ", str2);
                            com.alibaba.a.a.g.i iVarA = com.alibaba.a.a.g.j.a().a(str, str2);
                            com.alibaba.a.b.b.a.d();
                            if (iVarA != null) {
                                List<com.alibaba.a.a.g.e> listB = iVarA.g().b();
                                if (listB.size() == 1) {
                                    String strB = listB.get(0).b();
                                    com.alibaba.a.a.g.h hVar = (com.alibaba.a.a.g.h) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.g.h.class, new Object[0]);
                                    hVar.a(strB, d);
                                    a(str, str2, dVar, hVar, map);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                com.alibaba.a.a.b.b.a(th);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
        
            if (com.alibaba.a.a.d.j.a(r3, r11, r12, r13 != null ? r13.b() : null) != false) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void a(java.lang.String r11, java.lang.String r12, com.alibaba.a.a.g.d r13, com.alibaba.a.a.g.h r14, java.util.Map<java.lang.String, java.lang.String> r15) {
            /*
                r9 = r11
                boolean r0 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Throwable -> L7a
                if (r0 != 0) goto L72
                r10 = r12
                boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> L7a
                if (r0 != 0) goto L72
                com.alibaba.a.b.b.a.c()     // Catch: java.lang.Throwable -> L7a
                boolean r0 = com.alibaba.a.a.b.b     // Catch: java.lang.Throwable -> L7a
                r8 = 3
                java.lang.String r7 = " monitorPoint: "
                r6 = 2
                r5 = 1
                r4 = 0
                r1 = 4
                if (r0 == 0) goto L60
                boolean r0 = com.alibaba.a.b.a.a.c()     // Catch: java.lang.Throwable -> L7a
                if (r0 == 0) goto L60
                com.alibaba.a.a.a.f r3 = com.alibaba.a.a.a.f.STAT     // Catch: java.lang.Throwable -> L7a
                boolean r0 = r3.b()     // Catch: java.lang.Throwable -> L7a
                if (r0 == 0) goto L60
                boolean r0 = com.alibaba.a.a.b.a     // Catch: java.lang.Throwable -> L7a
                r12 = r13
                if (r0 != 0) goto L3e
                if (r12 == 0) goto L32
                goto L34
            L32:
                r0 = 0
                goto L38
            L34:
                java.util.Map r0 = r12.b()     // Catch: java.lang.Throwable -> L7a
            L38:
                boolean r0 = com.alibaba.a.a.d.j.a(r3, r9, r10, r0)     // Catch: java.lang.Throwable -> L7a
                if (r0 == 0) goto L60
            L3e:
                java.lang.String r2 = "statEvent commit success"
                java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L7a
                java.lang.String r0 = "statEvent commit. module: "
                r1[r4] = r0     // Catch: java.lang.Throwable -> L7a
                r1[r5] = r9     // Catch: java.lang.Throwable -> L7a
                r1[r6] = r7     // Catch: java.lang.Throwable -> L7a
                r1[r8] = r10     // Catch: java.lang.Throwable -> L7a
                com.alibaba.a.b.d.i.a(r2, r1)     // Catch: java.lang.Throwable -> L7a
                com.alibaba.a.b.b.a.d()     // Catch: java.lang.Throwable -> L7a
                com.alibaba.a.a.a.e r7 = com.alibaba.a.a.a.e.a()     // Catch: java.lang.Throwable -> L7a
                int r8 = r3.a()     // Catch: java.lang.Throwable -> L7a
                r13 = r15
                r11 = r14
                r7.a(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L7a
                return
            L60:
                java.lang.String r2 = "statEvent commit failed,log discard"
                java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L7a
                java.lang.String r0 = " ,. module: "
                r1[r4] = r0     // Catch: java.lang.Throwable -> L7a
                r1[r5] = r9     // Catch: java.lang.Throwable -> L7a
                r1[r6] = r7     // Catch: java.lang.Throwable -> L7a
                r1[r8] = r10     // Catch: java.lang.Throwable -> L7a
                com.alibaba.a.b.d.i.a(r2, r1)     // Catch: java.lang.Throwable -> L7a
                return
            L72:
                java.lang.String r1 = "AppMonitorDelegate"
                java.lang.String r0 = "module & monitorPoint must not null"
                com.alibaba.a.b.d.i.a(r1, r0)     // Catch: java.lang.Throwable -> L7a
                return
            L7a:
                r0 = move-exception
                com.alibaba.a.a.b.b.a(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.a.a.b.d.a(java.lang.String, java.lang.String, com.alibaba.a.a.g.d, com.alibaba.a.a.g.h, java.util.Map):void");
        }

        public static void a(String str, String str2, String str3) {
            try {
                if (b.b && com.alibaba.a.b.a.a.c()) {
                    com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.STAT;
                    if (fVar.b()) {
                        if (b.a || com.alibaba.a.a.d.j.a(fVar, str, str2)) {
                            com.alibaba.a.b.d.i.a("AppMonitorDelegate", "statEvent begin. module: ", str, " monitorPoint: ", str2, " measureName: ", str3);
                            com.alibaba.a.a.a.e.a().a(Integer.valueOf(fVar.a()), str, str2, str3);
                        }
                    }
                }
            } catch (Throwable th) {
                com.alibaba.a.a.b.b.a(th);
            }
        }

        public static boolean a(String str, String str2) {
            return com.alibaba.a.a.d.j.a(com.alibaba.a.a.a.f.STAT, str, str2);
        }

        public static void b(int i) {
            com.alibaba.a.a.d.j.a().a(com.alibaba.a.a.a.f.STAT, i);
        }

        public static void b(String str, String str2, String str3) {
            try {
                if (b.b && com.alibaba.a.b.a.a.c()) {
                    com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.STAT;
                    if (fVar.b()) {
                        if (b.a || com.alibaba.a.a.d.j.a(fVar, str, str2)) {
                            com.alibaba.a.b.d.i.a("AppMonitorDelegate", "statEvent end. module: ", str, " monitorPoint: ", str2, " measureName: ", str3);
                            com.alibaba.a.a.a.e.a().a(str, str2, str3);
                        }
                    }
                }
            } catch (Throwable th) {
                com.alibaba.a.a.b.b.a(th);
            }
        }
    }

    public static synchronized void a() {
        try {
            com.alibaba.a.b.d.i.a("AppMonitorDelegate", "start destory");
            if (b) {
                k.c();
                k.b();
                j.b();
                Application application = c;
                if (application != null) {
                    l.c(application.getApplicationContext());
                }
                b = false;
            }
        } finally {
        }
    }

    public static void a(int i) {
        for (com.alibaba.a.a.a.f fVar : com.alibaba.a.a.a.f.values()) {
            fVar.c(i);
            a(fVar, i);
        }
    }

    public static synchronized void a(Application application) {
        com.alibaba.a.b.d.i.a("AppMonitorDelegate", "start init");
        try {
            if (!b) {
                c = application;
                com.alibaba.a.b.a.a(application.getApplicationContext());
                j.a();
                k.a();
                i.a(application);
                l.b(application.getApplicationContext());
                b = true;
            }
        } catch (Throwable unused) {
            a();
        }
    }

    public static void a(com.alibaba.a.a.a.f fVar, int i) {
        try {
            if (!b || fVar == null) {
                return;
            }
            k.a(fVar.a(), i);
            if (i > 0) {
                fVar.a(true);
            } else {
                fVar.a(false);
            }
        } catch (Throwable th) {
            com.alibaba.a.a.b.b.a(th);
        }
    }

    public static void a(String str) {
        com.alibaba.a.b.a.a(str);
    }

    public static void a(String str, String str2, com.alibaba.a.a.g.f fVar) {
        a(str, str2, fVar, (com.alibaba.a.a.g.c) null);
    }

    public static void a(String str, String str2, com.alibaba.a.a.g.f fVar, com.alibaba.a.a.g.c cVar) {
        a(str, str2, fVar, cVar, false);
    }

    public static void a(String str, String str2, com.alibaba.a.a.g.f fVar, com.alibaba.a.a.g.c cVar, boolean z) {
        try {
            if (b) {
                if (!com.alibaba.a.a.f.b.b(str) && !com.alibaba.a.a.f.b.b(str2)) {
                    com.alibaba.a.a.g.j.a().a(new com.alibaba.a.a.g.i(str, str2, fVar, cVar, z));
                    return;
                }
                com.alibaba.a.b.d.i.a("AppMonitorDelegate", "register stat event. module: ", str, " monitorPoint: ", str2);
                if (a) {
                    throw new com.alibaba.a.a.b.a("register error. module and monitorPoint can't be null");
                }
            }
        } catch (Throwable th) {
            com.alibaba.a.a.b.b.a(th);
        }
    }

    public static void a(String str, String str2, com.alibaba.a.a.g.f fVar, boolean z) {
        a(str, str2, fVar, null, z);
    }

    public static void a(Map<String, String> map) {
        com.alibaba.a.b.a.a.a(map);
    }

    public static void a(boolean z) {
        com.alibaba.a.b.d.i.a("AppMonitorDelegate", "[enableLog]");
        com.alibaba.a.b.d.i.a(z);
    }

    public static void a(boolean z, String str, String str2, String str3) {
        com.alibaba.a.b.a.a(z ? new com.alibaba.a.b.f.c(str, str3) : new com.alibaba.a.b.f.a(str, str2, ProfileManager.VERSION.equalsIgnoreCase(str3)));
        com.alibaba.a.b.a.a.a(c);
    }

    public static synchronized void b() {
        try {
            com.alibaba.a.b.d.i.a("AppMonitorDelegate", "triggerUpload");
            if (b && com.alibaba.a.b.a.a.c()) {
                k.c();
            }
        } finally {
        }
    }

    public static void b(int i) {
        com.alibaba.a.b.d.i.a("AppMonitorDelegate", "[setSampling]");
        for (com.alibaba.a.a.a.f fVar : com.alibaba.a.a.a.f.values()) {
            fVar.d(i);
            com.alibaba.a.a.d.j.a().a(fVar, i);
        }
    }

    public static void c() {
        com.alibaba.a.b.d.i.a("AppMonitorDelegate", "[turnOffRealTimeDebug]");
    }
}
