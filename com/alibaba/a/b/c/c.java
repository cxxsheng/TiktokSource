package com.alibaba.a.b.c;

import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.s;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes41.dex */
public class c {
    public static c a;
    public static int d;
    public static final Object e = new Object();
    public List<com.alibaba.a.b.e.b> c = new CopyOnWriteArrayList();
    public Runnable f = new Runnable() { // from class: com.alibaba.a.b.c.c.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            c.this.b();
        }
    };
    public com.alibaba.a.b.c.a b = new com.alibaba.a.b.c.b(com.alibaba.a.b.a.c());

    public class a implements Runnable {
        public CallbackRunnable _d_p;

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.d();
            int iA = c.this.b.a();
            if (iA > 9000) {
                c.this.a(iA);
            }
        }
    }

    public class b implements Runnable {
        public CallbackRunnable _d_p;

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.a("LogStoreMgr", "CleanLogTask");
            int iA = c.this.b.a();
            if (iA > 9000) {
                c.this.a(iA);
            }
        }
    }

    public c() {
        com.alibaba.a.b.g.a.a().b();
        s.a().a(new a());
    }

    public static synchronized c a() {
        if (a == null) {
            a = new c();
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (i > 9000) {
            this.b.a((i - 9000) + 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -3);
        this.b.a("time", String.valueOf(calendar.getTimeInMillis()));
    }

    public int a(List<com.alibaba.a.b.e.b> list) {
        i.a("LogStoreMgr", list);
        return this.b.b(list);
    }

    public List<com.alibaba.a.b.e.b> a(String str, int i) {
        List<com.alibaba.a.b.e.b> listA = this.b.a(str, i);
        i.a("LogStoreMgr", "[get]", listA);
        return listA;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.alibaba.a.b.e.b r7) {
        /*
            r6 = this;
            java.lang.String r2 = "LogStoreMgr"
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "[add] :"
            r5 = 0
            r1[r5] = r0
            java.lang.String r0 = r7.e
            r4 = 1
            r1[r4] = r0
            com.alibaba.a.b.d.i.a(r2, r1)
            java.lang.String r0 = r7.b
            com.alibaba.a.b.b.a.b(r0)
            java.util.List<com.alibaba.a.b.e.b> r0 = r6.c
            r0.add(r7)
            java.util.List<com.alibaba.a.b.e.b> r0 = r6.c
            int r1 = r0.size()
            r0 = 100
            if (r1 < r0) goto L3c
            com.alibaba.a.b.d.s r0 = com.alibaba.a.b.d.s.a()
            r0.a(r4)
            com.alibaba.a.b.d.s r3 = com.alibaba.a.b.d.s.a()
            java.lang.Runnable r2 = r6.f
            r0 = 0
        L35:
            r3.a(r4, r2, r0)
        L38:
            java.lang.Object r2 = com.alibaba.a.b.c.c.e
            monitor-enter(r2)
            goto L4f
        L3c:
            com.alibaba.a.b.d.s r0 = com.alibaba.a.b.d.s.a()
            boolean r0 = r0.b(r4)
            if (r0 != 0) goto L38
            com.alibaba.a.b.d.s r3 = com.alibaba.a.b.d.s.a()
            java.lang.Runnable r2 = r6.f
            r0 = 5000(0x1388, double:2.4703E-320)
            goto L35
        L4f:
            int r0 = com.alibaba.a.b.c.c.d     // Catch: java.lang.Throwable -> L69
            int r1 = r0 + 1
            com.alibaba.a.b.c.c.d = r1     // Catch: java.lang.Throwable -> L69
            r0 = 5000(0x1388, float:7.006E-42)
            if (r1 <= r0) goto L67
            com.alibaba.a.b.c.c.d = r5     // Catch: java.lang.Throwable -> L69
            com.alibaba.a.b.d.s r1 = com.alibaba.a.b.d.s.a()     // Catch: java.lang.Throwable -> L69
            com.alibaba.a.b.c.c$b r0 = new com.alibaba.a.b.c.c$b     // Catch: java.lang.Throwable -> L69
            r0.<init>()     // Catch: java.lang.Throwable -> L69
            r1.a(r0)     // Catch: java.lang.Throwable -> L69
        L67:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L69
            return
        L69:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L69
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.a.b.c.c.a(com.alibaba.a.b.e.b):void");
    }

    public synchronized void b() {
        ArrayList arrayList;
        i.a("LogStoreMgr", "[store]");
        try {
            synchronized (this.c) {
                if (this.c.size() > 0) {
                    arrayList = new ArrayList(this.c);
                    this.c.clear();
                } else {
                    arrayList = null;
                }
            }
            if (arrayList != null && arrayList.size() > 0) {
                this.b.a(arrayList);
            }
        } catch (Throwable unused) {
        }
    }

    public void c() {
        i.a("LogStoreMgr", "[clear]");
        this.b.b();
        this.c.clear();
    }
}
