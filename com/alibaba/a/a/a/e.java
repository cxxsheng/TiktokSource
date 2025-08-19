package com.alibaba.a.a.a;

import com.alibaba.a.a.g.i;
import com.alibaba.a.a.g.j;
import com.alibaba.a.a.g.k;
import com.alibaba.a.a.g.l;
import com.alibaba.a.b.d.s;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes41.dex */
public class e {
    public static e c;
    public AtomicInteger d = new AtomicInteger(0);
    public AtomicInteger e = new AtomicInteger(0);
    public AtomicInteger f = new AtomicInteger(0);
    public Map<l, k> b = new ConcurrentHashMap();
    public Map<String, c> a = new ConcurrentHashMap();

    private d a(l lVar, String str, String str2, String str3, Class<? extends d> cls) {
        Integer numC;
        k kVar;
        if (!com.alibaba.a.a.f.b.a(str) || !com.alibaba.a.a.f.b.a(str2) || (numC = lVar.c()) == null) {
            return null;
        }
        synchronized (this.b) {
            kVar = this.b.get(lVar);
            if (kVar == null) {
                kVar = (k) com.alibaba.a.a.c.a.a().a(k.class, new Object[0]);
                this.b.put(lVar, kVar);
            }
        }
        return kVar.a(numC, str, str2, str3, cls);
    }

    public static synchronized e a() {
        if (c == null) {
            c = new e();
        }
        return c;
    }

    private l a(int i, Map<String, String> map) {
        l lVar = (l) com.alibaba.a.a.c.a.a().a(l.class, new Object[0]);
        if (map != null) {
            lVar.a(map);
        }
        lVar.a(com.alibaba.a.b.e.a.ACCESS.toString(), com.alibaba.a.b.a.e());
        lVar.a(com.alibaba.a.b.e.a.ACCESS_SUBTYPE.toString(), com.alibaba.a.b.a.f());
        lVar.a(com.alibaba.a.b.e.a.USERID.toString(), com.alibaba.a.b.a.g());
        lVar.a(com.alibaba.a.b.e.a.USERNICK.toString(), com.alibaba.a.b.a.h());
        lVar.a(com.alibaba.a.b.e.a.EVENTID.toString(), String.valueOf(i));
        return lVar;
    }

    private String a(String str, String str2) {
        i iVarA = j.a().a(str, str2);
        if (iVarA != null) {
            return iVarA.a();
        }
        return null;
    }

    private void a(f fVar, AtomicInteger atomicInteger) {
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        com.alibaba.a.b.d.i.a("EventRepo", fVar.toString(), " EVENT size:", String.valueOf(iIncrementAndGet));
        if (iIncrementAndGet >= fVar.c()) {
            com.alibaba.a.b.d.i.a("EventRepo", fVar.toString(), " event size exceed trigger count.");
            atomicInteger.set(0);
            b(fVar.a());
        }
    }

    private void b(String str, String str2) {
        i iVarA = j.a().a(str, str2);
        if (iVarA != null) {
            iVarA.b();
        }
    }

    public Map<l, List<d>> a(int i) {
        HashMap map = new HashMap();
        synchronized (this.b) {
            ArrayList arrayList = new ArrayList(this.b.keySet());
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                l lVar = (l) arrayList.get(i2);
                if (lVar != null && lVar.c().intValue() == i) {
                    map.put(lVar, this.b.get(lVar).a());
                    this.b.remove(lVar);
                }
            }
        }
        return map;
    }

    public void a(int i, String str, String str2, com.alibaba.a.a.g.h hVar, com.alibaba.a.a.g.d dVar, Map<String, String> map) {
        i iVarA = j.a().a(str, str2);
        if (iVarA == null) {
            com.alibaba.a.b.d.i.a("EventRepo", "metric is null");
            return;
        }
        if (iVarA.f() != null) {
            iVarA.f().b(dVar);
        }
        if (iVarA.g() != null) {
            iVarA.g().b(hVar);
        }
        l lVarA = a(i, map);
        ((g) a(lVarA, str, str2, (String) null, g.class)).a(dVar, hVar);
        if (com.alibaba.a.b.a.a.b()) {
            g gVar = (g) com.alibaba.a.a.c.a.a().a(g.class, Integer.valueOf(i), str, str2);
            gVar.a(dVar, hVar);
            com.alibaba.a.a.f.c.a(lVarA, gVar);
        }
        a(f.b(i), this.f);
    }

    public void a(int i, String str, String str2, String str3, double d, Map<String, String> map) {
        l lVarA = a(i, map);
        ((b) a(lVarA, str, str2, str3, b.class)).a(d);
        if (com.alibaba.a.b.a.a.b()) {
            b bVar = (b) com.alibaba.a.a.c.a.a().a(b.class, Integer.valueOf(i), str, str2, str3);
            bVar.a(d);
            com.alibaba.a.a.f.c.a(lVarA, bVar);
        }
        a(f.b(i), this.e);
    }

    public void a(int i, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        l lVarA = a(i, map);
        a aVar = (a) a(lVarA, str, str2, str3, a.class);
        aVar.b();
        aVar.a(str4, str5);
        if (com.alibaba.a.b.a.a.b()) {
            a aVar2 = (a) com.alibaba.a.a.c.a.a().a(a.class, Integer.valueOf(i), str, str2, str3);
            aVar2.b();
            aVar2.a(str4, str5);
            com.alibaba.a.a.f.c.a(lVarA, aVar2);
        }
        a(f.b(i), this.d);
    }

    public void a(int i, String str, String str2, String str3, Map<String, String> map) {
        l lVarA = a(i, map);
        ((a) a(lVarA, str, str2, str3, a.class)).a();
        if (com.alibaba.a.b.a.a.b()) {
            a aVar = (a) com.alibaba.a.a.c.a.a().a(a.class, Integer.valueOf(i), str, str2, str3);
            aVar.a();
            com.alibaba.a.a.f.c.a(lVarA, aVar);
        }
        a(f.b(i), this.d);
    }

    public void a(Integer num, String str, String str2, String str3) {
        String strA = a(str, str2);
        if (strA != null) {
            a(strA, num, str, str2, str3);
        }
    }

    public void a(String str, Integer num, String str2, String str3, com.alibaba.a.a.g.d dVar) {
        c cVar;
        synchronized (c.class) {
            cVar = this.a.get(str);
            if (cVar == null) {
                cVar = (c) com.alibaba.a.a.c.a.a().a(c.class, num, str2, str3);
                this.a.put(str, cVar);
            }
        }
        cVar.a(dVar);
    }

    public void a(String str, Integer num, String str2, String str3, String str4) {
        c cVar;
        i iVarA = j.a().a(str2, str3);
        if (iVarA == null || iVarA.g() == null || iVarA.g().a(str4) == null) {
            return;
        }
        synchronized (c.class) {
            cVar = this.a.get(str);
            if (cVar == null) {
                cVar = (c) com.alibaba.a.a.c.a.a().a(c.class, num, str2, str3);
                this.a.put(str, cVar);
            }
        }
        cVar.a(str4);
    }

    public void a(String str, String str2, String str3) {
        String strA = a(str, str2);
        if (strA != null) {
            a(strA, str3, true, (Map<String, String>) null);
        }
    }

    public void a(String str, String str2, boolean z, Map<String, String> map) {
        c cVar = this.a.get(str);
        if (cVar == null || !cVar.b(str2)) {
            return;
        }
        this.a.remove(str);
        if (z) {
            b(cVar.e, cVar.f);
        }
        a(cVar.h, cVar.e, cVar.f, cVar.b(), cVar.e(), map);
        com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) cVar);
    }

    public void b() {
        ArrayList arrayList = new ArrayList(this.a.keySet());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            c cVar = this.a.get(obj);
            if (cVar != null && cVar.a()) {
                this.a.remove(obj);
            }
        }
    }

    public void b(int i) {
        final Map<l, List<d>> mapA = a(i);
        s.a().a(new Runnable() { // from class: com.alibaba.a.a.a.e.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                com.alibaba.a.a.f.c.a((Map<l, List<d>>) mapA);
            }
        });
    }
}
