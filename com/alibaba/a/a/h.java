package com.alibaba.a.a;

/* loaded from: classes41.dex */
public class h {
    public static void a(g gVar) {
        if (gVar == null || gVar.d == null) {
            return;
        }
        com.alibaba.a.a.a.e eVarA = com.alibaba.a.a.a.e.a();
        String str = gVar.e;
        Integer num = gVar.a;
        String str2 = gVar.b;
        String str3 = gVar.c;
        com.alibaba.a.a.g.d dVarA = com.alibaba.a.a.g.d.a();
        dVarA.a(gVar.d);
        eVarA.a(str, num, str2, str3, dVarA);
    }

    public static void a(g gVar, String str) {
        try {
            if (b.b && gVar != null) {
                com.alibaba.a.b.d.i.a("TransactionDelegate", "statEvent begin. module: ", gVar.b, " monitorPoint: ", gVar.c, " measureName: ", str);
                com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.STAT;
                if (!fVar.b() || (!b.a && !com.alibaba.a.a.d.j.a(fVar, gVar.b, gVar.c))) {
                    com.alibaba.a.b.d.i.a("TransactionDelegate", "log discard", gVar.b, " monitorPoint: ", gVar.c, " measureName: ", str);
                } else {
                    com.alibaba.a.a.a.e.a().a(gVar.e, gVar.a, gVar.b, gVar.c, str);
                    a(gVar);
                }
            }
        } catch (Throwable th) {
            com.alibaba.a.a.b.b.a(th);
        }
    }

    public static void b(g gVar, String str) {
        try {
            if (b.b && gVar != null) {
                com.alibaba.a.b.d.i.a("TransactionDelegate", "statEvent end. module: ", gVar.b, " monitorPoint: ", gVar.c, " measureName: ", str);
                com.alibaba.a.a.a.f fVar = com.alibaba.a.a.a.f.STAT;
                if (!fVar.b() || (!b.a && !com.alibaba.a.a.d.j.a(fVar, gVar.b, gVar.c))) {
                    com.alibaba.a.b.d.i.a("TransactionDelegate", "log discard", gVar.b, " monitorPoint: ", gVar.c, " measureName: ", str);
                } else {
                    a(gVar);
                    com.alibaba.a.a.a.e.a().a(gVar.e, str, false, gVar.f);
                }
            }
        } catch (Throwable th) {
            com.alibaba.a.a.b.b.a(th);
        }
    }
}
