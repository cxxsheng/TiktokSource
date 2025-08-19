package com.amap.api.col.s;

import com.GlobalProxyLancet;
import com.amap.api.col.s.ae;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes41.dex */
public class af {
    public long d;
    public boolean a = true;
    public long b = 86400;
    public int c = 10;
    public final LinkedHashMap<ae.b, Object> e = new LinkedHashMap<>();
    public final Object f = new Object();
    public final LinkedHashMap<ae.b, Object> g = new LinkedHashMap<>();
    public final Object h = new Object();
    public ArrayList<String> i = new ArrayList<>();

    private void a() {
        ae.b next;
        int size = this.e.size();
        if (size > 0 && size >= this.c) {
            Iterator<ae.b> it = this.e.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c(this.e, next);
        }
    }

    private void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - this.d) / 1000 > this.b) {
            this.e.clear();
            this.d = jCurrentTimeMillis;
        }
    }

    public void a(ae.a aVar) {
        if (aVar != null) {
            this.a = aVar.a();
            this.b = aVar.b();
            this.c = aVar.c();
        }
    }

    public af(String... strArr) {
        a(strArr);
    }

    public final boolean b(ae.b bVar) {
        if (bVar != null && bVar.a != null) {
            Iterator<String> it = this.i.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next != null && bVar.a.contains(next)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final ae.c a(ae.b bVar) {
        if (!this.a || bVar == null || !b(bVar)) {
            return null;
        }
        b();
        synchronized (this.f) {
            if (a(this.e, bVar)) {
                return new ae.c(b(this.e, bVar), true);
            }
            synchronized (this.h) {
                if (!a(this.g, bVar)) {
                    this.g.put(bVar, null);
                } else {
                    while (!a(this.e, bVar) && a(this.g, bVar)) {
                        try {
                            this.h.wait(1000L);
                        } catch (InterruptedException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
            return new ae.c(b(this.e, bVar), false);
        }
    }

    private void a(String... strArr) {
        this.d = System.currentTimeMillis();
        this.e.clear();
        this.i.clear();
        for (String str : strArr) {
            if (str != null) {
                this.i.add(str);
            }
        }
    }

    public boolean a(LinkedHashMap<ae.b, Object> linkedHashMap, ae.b bVar) {
        if (linkedHashMap != null && bVar != null) {
            return linkedHashMap.containsKey(bVar);
        }
        return false;
    }

    public Object b(LinkedHashMap<ae.b, Object> linkedHashMap, ae.b bVar) {
        if (linkedHashMap != null && bVar != null) {
            return linkedHashMap.get(bVar);
        }
        return null;
    }

    public Object c(LinkedHashMap<ae.b, Object> linkedHashMap, ae.b bVar) {
        if (linkedHashMap != null && bVar != null) {
            return linkedHashMap.remove(bVar);
        }
        return null;
    }

    private void b(ae.b bVar, Object obj) {
        synchronized (this.f) {
            a();
            b();
            this.e.put(bVar, obj);
        }
    }

    public final void a(ae.b bVar, Object obj) {
        if (!this.a || bVar == null || !b(bVar)) {
            return;
        }
        b(bVar, obj);
        synchronized (this.h) {
            c(this.g, bVar);
            this.h.notify();
        }
    }
}
