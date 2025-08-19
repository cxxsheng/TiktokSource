package com.alibaba.a.a;

import com.alibaba.a.b.d.s;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes41.dex */
public class k implements Runnable {
    public static boolean a;
    public static Map<Integer, k> e;
    public CallbackRunnable _d_p;
    public int b;
    public int c;
    public long d = System.currentTimeMillis();

    public k(int i, int i2) {
        this.c = i;
        this.b = i2;
    }

    public static int a(int i) {
        if (i == 65133) {
            return 11;
        }
        switch (i) {
            case 65501:
                return 6;
            case 65502:
                return 9;
            case 65503:
                return 10;
            default:
                return 0;
        }
    }

    public static void a() {
        if (a) {
            return;
        }
        com.alibaba.a.b.d.i.a("CommitTask", "init StatisticsAlarmEvent");
        e = new ConcurrentHashMap();
        for (com.alibaba.a.a.a.f fVar : com.alibaba.a.a.a.f.values()) {
            if (fVar.b()) {
                int iA = fVar.a();
                k kVar = new k(iA, fVar.e() * 1000);
                e.put(Integer.valueOf(iA), kVar);
                s.a().a(a(iA), kVar, kVar.b);
            }
        }
        a = true;
    }

    public static void a(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setStatisticsInterval] eventId");
        sb.append(i);
        sb.append(" statisticsInterval:");
        sb.append(i2);
        com.alibaba.a.b.d.i.a("CommitTask", StringBuilderCache.release(sb));
        synchronized (e) {
            k kVar = e.get(Integer.valueOf(i));
            if (kVar == null) {
                if (i2 > 0) {
                    k kVar2 = new k(i, i2 * 1000);
                    e.put(Integer.valueOf(i), kVar2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("post next eventId");
                    sb2.append(i);
                    sb2.append(": uploadTask.interval ");
                    sb2.append(kVar2.b);
                    com.alibaba.a.b.d.i.a("CommitTask", StringBuilderCache.release(sb2));
                    s.a().a(a(i), kVar2, kVar2.b);
                }
            } else if (i2 > 0) {
                int i3 = i2 * 1000;
                if (kVar.b != i3) {
                    s.a().a(a(i));
                    kVar.b = i3;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = kVar.b - (jCurrentTimeMillis - kVar.d);
                    if (j < 0) {
                        j = 0;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(kVar);
                    sb3.append("post next eventId");
                    sb3.append(i);
                    sb3.append(" next:");
                    sb3.append(j);
                    sb3.append("  uploadTask.interval: ");
                    sb3.append(kVar.b);
                    com.alibaba.a.b.d.i.a("CommitTask", StringBuilderCache.release(sb3));
                    s.a().a(a(i), kVar, j);
                    kVar.d = jCurrentTimeMillis;
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("uploadTasks.size:");
                sb4.append(e.size());
                com.alibaba.a.b.d.i.a("CommitTask", StringBuilderCache.release(sb4));
                e.remove(Integer.valueOf(i));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("uploadTasks.size:");
                sb5.append(e.size());
                com.alibaba.a.b.d.i.a("CommitTask", StringBuilderCache.release(sb5));
            }
        }
    }

    public static void b() {
        for (com.alibaba.a.a.a.f fVar : com.alibaba.a.a.a.f.values()) {
            s.a().a(a(fVar.a()));
        }
        a = false;
        e = null;
    }

    public static void c() {
        for (com.alibaba.a.a.a.f fVar : com.alibaba.a.a.a.f.values()) {
            com.alibaba.a.a.a.e.a().b(fVar.a());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        com.alibaba.a.b.d.i.a("CommitTask", "check&commit event:", Integer.valueOf(this.c));
        com.alibaba.a.a.a.e.a().b(this.c);
        if (e.containsValue(this)) {
            this.d = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("next:");
            sb.append(this.c);
            com.alibaba.a.b.d.i.a("CommitTask", StringBuilderCache.release(sb));
            s.a().a(a(this.c), this, this.b);
        }
    }
}
