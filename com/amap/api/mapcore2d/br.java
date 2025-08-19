package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public class br extends bo<bs> {
    /* JADX WARN: Removed duplicated region for block: B:34:0x0043 A[EDGE_INSN: B:34:0x0043->B:22:0x0043 BREAK  A[LOOP:0: B:11:0x0016->B:24:0x0045], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0045 A[SYNTHETIC] */
    @Override // com.amap.api.mapcore2d.bo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<com.amap.api.mapcore2d.bs> b(int r8, boolean r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            java.util.LinkedList<T> r0 = r7.a     // Catch: java.lang.Throwable -> L4a
            r6 = 0
            if (r0 != 0) goto L8
            monitor-exit(r7)
            return r6
        L8:
            int r5 = r0.size()     // Catch: java.lang.Throwable -> L48
            if (r8 <= r5) goto Lf
            r8 = r5
        Lf:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L48
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L48
            r3 = 0
            r2 = 0
        L16:
            if (r3 >= r5) goto L43
            java.util.LinkedList<T> r0 = r7.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r1 = r0.get(r3)     // Catch: java.lang.Throwable -> L48
            com.amap.api.mapcore2d.bs r1 = (com.amap.api.mapcore2d.bs) r1     // Catch: java.lang.Throwable -> L48
            if (r1 == 0) goto L45
            int r0 = r1.a     // Catch: java.lang.Throwable -> L48
            if (r9 == 0) goto L31
            if (r0 != 0) goto L41
            r4.add(r1)     // Catch: java.lang.Throwable -> L48
            java.util.LinkedList<T> r0 = r7.a     // Catch: java.lang.Throwable -> L48
            r0.remove(r3)     // Catch: java.lang.Throwable -> L48
            goto L3b
        L31:
            if (r0 >= 0) goto L41
            r4.add(r1)     // Catch: java.lang.Throwable -> L48
            java.util.LinkedList<T> r0 = r7.a     // Catch: java.lang.Throwable -> L48
            r0.remove(r3)     // Catch: java.lang.Throwable -> L48
        L3b:
            int r5 = r5 + (-1)
            int r3 = r3 + (-1)
            int r2 = r2 + 1
        L41:
            if (r2 < r8) goto L45
        L43:
            monitor-exit(r7)
            return r4
        L45:
            int r3 = r3 + 1
            goto L16
        L48:
            monitor-exit(r7)
            return r6
        L4a:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.br.b(int, boolean):java.util.ArrayList");
    }
}
