package com.alibaba.a.a.a;

import com.alibaba.a.a.g.i;
import com.alibaba.a.a.g.j;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class c extends d {
    public static final Long a = Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
    public i b;
    public com.alibaba.a.a.g.h c;
    public com.alibaba.a.a.g.d d;
    public Map<String, com.alibaba.a.a.g.g> i;
    public Long j;

    public void a(com.alibaba.a.a.g.d dVar) {
        com.alibaba.a.a.g.d dVar2 = this.d;
        if (dVar2 == null) {
            this.d = dVar;
        } else {
            dVar2.a(dVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.i.isEmpty()) {
            this.j = Long.valueOf(jCurrentTimeMillis);
        }
        this.i.put(str, com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.g.g.class, Double.valueOf(jCurrentTimeMillis), Double.valueOf(jCurrentTimeMillis - this.j.longValue())));
    }

    @Override // com.alibaba.a.a.a.d, com.alibaba.a.a.c.b
    public void a(Object... objArr) {
        super.a(objArr);
        if (this.i == null) {
            this.i = new HashMap();
        }
        i iVarA = j.a().a(this.e, this.f);
        this.b = iVarA;
        if (iVarA.f() != null) {
            this.d = (com.alibaba.a.a.g.d) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.g.d.class, new Object[0]);
            this.b.f().b(this.d);
        }
        this.c = (com.alibaba.a.a.g.h) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.g.h.class, new Object[0]);
    }

    public boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<com.alibaba.a.a.g.e> listB = this.b.g().b();
        if (listB != null) {
            int size = listB.size();
            for (int i = 0; i < size; i++) {
                com.alibaba.a.a.g.e eVar = listB.get(i);
                if (eVar != null) {
                    double dDoubleValue = eVar.a() != null ? eVar.a().doubleValue() : a.longValue();
                    com.alibaba.a.a.g.g gVar = this.i.get(eVar.b());
                    if (gVar != null && !gVar.c() && jCurrentTimeMillis - gVar.e() > dDoubleValue) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public com.alibaba.a.a.g.h b() {
        return this.c;
    }

    public boolean b(String str) {
        com.alibaba.a.a.g.g gVar = this.i.get(str);
        if (gVar != null) {
            double dCurrentTimeMillis = System.currentTimeMillis();
            com.alibaba.a.b.d.i.a("DurationEvent", "statEvent consumeTime. module:", this.e, " monitorPoint:", this.f, " measureName:", str, " time:", Double.valueOf(dCurrentTimeMillis - gVar.e()));
            gVar.b(dCurrentTimeMillis - gVar.e());
            gVar.a(true);
            this.c.a(str, gVar);
            if (this.b.g().a(this.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.a.a.a.d, com.alibaba.a.a.c.b
    public void d() {
        super.d();
        this.b = null;
        this.j = null;
        Iterator<com.alibaba.a.a.g.g> it = this.i.values().iterator();
        while (it.hasNext()) {
            com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) it.next());
        }
        this.i.clear();
        if (this.c != null) {
            com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) this.c);
            this.c = null;
        }
        if (this.d != null) {
            com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) this.d);
            this.d = null;
        }
    }

    public com.alibaba.a.a.g.d e() {
        return this.d;
    }
}
