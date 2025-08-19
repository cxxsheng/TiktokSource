package com.alibaba.a.a.a;

import com.alibaba.a.a.g.i;
import com.alibaba.a.a.g.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class g extends d {
    public i a;
    public Map<com.alibaba.a.a.g.d, a> b;

    public class a {
        public int b;
        public int c;
        public List<com.alibaba.a.a.g.h> d = new ArrayList();

        public a() {
        }

        private com.alibaba.a.a.g.h b(com.alibaba.a.a.g.h hVar) {
            List<com.alibaba.a.a.g.e> listB;
            com.alibaba.a.a.g.h hVar2 = (com.alibaba.a.a.g.h) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.g.h.class, new Object[0]);
            if (g.this.a != null && g.this.a.g() != null && (listB = g.this.a.g().b()) != null) {
                int size = listB.size();
                for (int i = 0; i < size; i++) {
                    com.alibaba.a.a.g.e eVar = listB.get(i);
                    if (eVar != null) {
                        com.alibaba.a.a.g.g gVar = (com.alibaba.a.a.g.g) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.g.g.class, new Object[0]);
                        com.alibaba.a.a.g.g gVarA = hVar.a(eVar.b());
                        if (gVarA.b() != null) {
                            gVar.a(gVarA.b().doubleValue());
                        }
                        gVar.b(gVarA.e());
                        hVar2.a(eVar.b(), gVar);
                    }
                }
            }
            return hVar2;
        }

        public List<Map<String, Map<String, Double>>> a() {
            Map<String, com.alibaba.a.a.g.g> mapB;
            List<com.alibaba.a.a.g.h> list = this.d;
            if (list == null || list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                com.alibaba.a.a.g.h hVar = this.d.get(i);
                if (hVar != null && (mapB = hVar.b()) != null && !mapB.isEmpty()) {
                    HashMap map = new HashMap();
                    for (Map.Entry<String, com.alibaba.a.a.g.g> entry : mapB.entrySet()) {
                        HashMap map2 = new HashMap();
                        String key = entry.getKey();
                        com.alibaba.a.a.g.g value = entry.getValue();
                        map2.put("value", Double.valueOf(value.e()));
                        if (value.b() != null) {
                            map2.put("offset", value.b());
                        }
                        map.put(key, map2);
                    }
                    arrayList.add(map);
                }
            }
            return arrayList;
        }

        public void a(com.alibaba.a.a.g.h hVar) {
            if (hVar != null) {
                if ((g.this.a == null || !g.this.a.h()) && !this.d.isEmpty()) {
                    this.d.get(0).a(hVar);
                } else {
                    this.d.add(b(hVar));
                }
            }
        }

        public void b() {
            this.b++;
        }

        public void c() {
            this.c++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f A[Catch: all -> 0x0089, TryCatch #0 {, blocks: (B:5:0x0004, B:6:0x0016, B:8:0x001e, B:9:0x0026, B:11:0x002a, B:18:0x005a, B:19:0x005d, B:20:0x0060, B:15:0x004e, B:12:0x002f), top: B:26:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e A[Catch: all -> 0x0089, TryCatch #0 {, blocks: (B:5:0x0004, B:6:0x0016, B:8:0x001e, B:9:0x0026, B:11:0x002a, B:18:0x005a, B:19:0x005d, B:20:0x0060, B:15:0x004e, B:12:0x002f), top: B:26:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e A[Catch: all -> 0x0089, TryCatch #0 {, blocks: (B:5:0x0004, B:6:0x0016, B:8:0x001e, B:9:0x0026, B:11:0x002a, B:18:0x005a, B:19:0x005d, B:20:0x0060, B:15:0x004e, B:12:0x002f), top: B:26:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(com.alibaba.a.a.g.d r7, com.alibaba.a.a.g.h r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            r5 = 0
            if (r7 != 0) goto L16
            com.alibaba.a.a.c.a r2 = com.alibaba.a.a.c.a.a()     // Catch: java.lang.Throwable -> L89
            java.lang.Class<com.alibaba.a.a.g.d> r1 = com.alibaba.a.a.g.d.class
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L89
            com.alibaba.a.a.c.b r0 = r2.a(r1, r0)     // Catch: java.lang.Throwable -> L89
            com.alibaba.a.a.g.d r0 = (com.alibaba.a.a.g.d) r0     // Catch: java.lang.Throwable -> L89
            r0.a(r7)     // Catch: java.lang.Throwable -> L89
            r7 = r0
        L16:
            java.util.Map<com.alibaba.a.a.g.d, com.alibaba.a.a.a.g$a> r0 = r6.b     // Catch: java.lang.Throwable -> L89
            boolean r0 = r0.containsKey(r7)     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L2f
            java.util.Map<com.alibaba.a.a.g.d, com.alibaba.a.a.a.g$a> r0 = r6.b     // Catch: java.lang.Throwable -> L89
            java.lang.Object r4 = r0.get(r7)     // Catch: java.lang.Throwable -> L89
            com.alibaba.a.a.a.g$a r4 = (com.alibaba.a.a.a.g.a) r4     // Catch: java.lang.Throwable -> L89
        L26:
            com.alibaba.a.a.g.i r0 = r6.a     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L4e
            boolean r0 = r0.a(r7, r8)     // Catch: java.lang.Throwable -> L89
            goto L4b
        L2f:
            com.alibaba.a.a.c.a r2 = com.alibaba.a.a.c.a.a()     // Catch: java.lang.Throwable -> L89
            java.lang.Class<com.alibaba.a.a.g.d> r1 = com.alibaba.a.a.g.d.class
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L89
            com.alibaba.a.a.c.b r1 = r2.a(r1, r0)     // Catch: java.lang.Throwable -> L89
            com.alibaba.a.a.g.d r1 = (com.alibaba.a.a.g.d) r1     // Catch: java.lang.Throwable -> L89
            r1.a(r7)     // Catch: java.lang.Throwable -> L89
            com.alibaba.a.a.a.g$a r4 = new com.alibaba.a.a.a.g$a     // Catch: java.lang.Throwable -> L89
            r4.<init>()     // Catch: java.lang.Throwable -> L89
            java.util.Map<com.alibaba.a.a.g.d, com.alibaba.a.a.a.g$a> r0 = r6.b     // Catch: java.lang.Throwable -> L89
            r0.put(r1, r4)     // Catch: java.lang.Throwable -> L89
            goto L26
        L4b:
            if (r0 == 0) goto L4e
            goto L5a
        L4e:
            r4.c()     // Catch: java.lang.Throwable -> L89
            com.alibaba.a.a.g.i r0 = r6.a     // Catch: java.lang.Throwable -> L89
            boolean r0 = r0.h()     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L60
            goto L5d
        L5a:
            r4.b()     // Catch: java.lang.Throwable -> L89
        L5d:
            r4.a(r8)     // Catch: java.lang.Throwable -> L89
        L60:
            java.lang.String r3 = "StatEvent"
            r0 = 4
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = "entity  count:"
            r2[r5] = r0     // Catch: java.lang.Throwable -> L89
            int r0 = com.alibaba.a.a.a.g.a.a(r4)     // Catch: java.lang.Throwable -> L89
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L89
            r0 = 1
            r2[r0] = r1     // Catch: java.lang.Throwable -> L89
            java.lang.String r1 = " noise:"
            r0 = 2
            r2[r0] = r1     // Catch: java.lang.Throwable -> L89
            int r0 = com.alibaba.a.a.a.g.a.b(r4)     // Catch: java.lang.Throwable -> L89
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L89
            r0 = 3
            r2[r0] = r1     // Catch: java.lang.Throwable -> L89
            com.alibaba.a.b.d.i.a(r3, r2)     // Catch: java.lang.Throwable -> L89
            monitor-exit(r6)
            return
        L89:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.a.a.a.g.a(com.alibaba.a.a.g.d, com.alibaba.a.a.g.h):void");
    }

    @Override // com.alibaba.a.a.a.d, com.alibaba.a.a.c.b
    public void a(Object... objArr) {
        super.a(objArr);
        if (this.b == null) {
            this.b = new HashMap();
        }
        this.a = j.a().a(this.e, this.f);
    }

    @Override // com.alibaba.a.a.a.d
    public synchronized JSONObject c() {
        JSONObject jSONObjectC;
        Set<String> setKeySet;
        jSONObjectC = super.c();
        try {
            i iVar = this.a;
            if (iVar != null) {
                jSONObjectC.put("isCommitDetail", String.valueOf(iVar.h()));
            }
            JSONArray jSONArray = (JSONArray) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.c.d.class, new Object[0]);
            Map<com.alibaba.a.a.g.d, a> map = this.b;
            if (map != null) {
                for (Map.Entry<com.alibaba.a.a.g.d, a> entry : map.entrySet()) {
                    JSONObject jSONObject = (JSONObject) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.c.e.class, new Object[0]);
                    com.alibaba.a.a.g.d key = entry.getKey();
                    a value = entry.getValue();
                    Object objValueOf = Integer.valueOf(value.b);
                    Object objValueOf2 = Integer.valueOf(value.c);
                    jSONObject.put("count", objValueOf);
                    jSONObject.put("noise", objValueOf2);
                    jSONObject.put("dimensions", key != null ? new JSONObject(key.b()) : "");
                    List<Map<String, Map<String, Double>>> listA = value.a();
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < listA.size(); i++) {
                        JSONObject jSONObject2 = new JSONObject();
                        Map<String, Map<String, Double>> map2 = listA.get(i);
                        if (map2 != null && (setKeySet = map2.keySet()) != null) {
                            for (String str : setKeySet) {
                                jSONObject2.put(str, map2.get(str) != null ? new JSONObject(map2.get(str)) : "");
                            }
                        }
                        jSONArray2.put(jSONObject2);
                    }
                    jSONObject.put("measures", jSONArray2);
                    jSONArray.put(jSONObject);
                }
            }
            jSONObjectC.put("values", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObjectC;
    }

    @Override // com.alibaba.a.a.a.d, com.alibaba.a.a.c.b
    public synchronized void d() {
        super.d();
        this.a = null;
        Iterator<com.alibaba.a.a.g.d> it = this.b.keySet().iterator();
        while (it.hasNext()) {
            com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) it.next());
        }
        this.b.clear();
    }
}
