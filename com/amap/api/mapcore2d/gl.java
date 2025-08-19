package com.amap.api.mapcore2d;

import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.util.HashMap;

/* loaded from: classes41.dex */
public final class gl {
    public HashMap<Long, gm> a = new HashMap<>();
    public long b = 0;

    public static long a(int i, int i2) {
        return (i2 & EnvExperiment.INTERVAL_MASK) | ((i & EnvExperiment.INTERVAL_MASK) << 32);
    }

    public final long a(gm gmVar) {
        int iA;
        int iB;
        long jA;
        if (gmVar == null || !gmVar.p) {
            return 0L;
        }
        HashMap<Long, gm> map = this.a;
        int i = gmVar.k;
        if (i == 1) {
            iA = gmVar.a();
            iB = gmVar.b();
            jA = a(iA, iB);
        } else if (i != 2) {
            if (i != 3 && i != 4) {
                jA = 0;
            }
            iA = gmVar.a();
            iB = gmVar.b();
            jA = a(iA, iB);
        } else {
            iA = gmVar.c();
            iB = gmVar.d();
            jA = a(iA, iB);
        }
        gm gmVar2 = map.get(Long.valueOf(jA));
        if (gmVar2 == null) {
            gmVar.f5195m = gy.b();
            map.put(Long.valueOf(jA), gmVar);
            return 0L;
        }
        if (gmVar2.e() != gmVar.e()) {
            gmVar.f5195m = gy.b();
            map.put(Long.valueOf(jA), gmVar);
            return 0L;
        }
        gmVar.f5195m = gmVar2.f5195m;
        map.put(Long.valueOf(jA), gmVar);
        return (gy.b() - gmVar2.f5195m) / 1000;
    }

    public final void a() {
        this.a.clear();
        this.b = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r0 != 4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if (r0 != 4) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0058 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.util.ArrayList<? extends com.amap.api.mapcore2d.gm> r18) {
        /*
            r17 = this;
            r12 = r18
            if (r12 == 0) goto Lab
            long r3 = com.amap.api.mapcore2d.gy.b()
            r13 = r17
            long r1 = r13.b
            r15 = 0
            int r0 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r0 <= 0) goto L1c
            long r5 = r3 - r1
            r1 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1c
            return
        L1c:
            java.util.HashMap<java.lang.Long, com.amap.api.mapcore2d.gm> r11 = r13.a
            int r14 = r12.size()
            r10 = 0
            r5 = 0
        L24:
            r9 = 4
            r8 = 3
            r7 = 2
            r6 = 1
            if (r5 >= r14) goto L6c
            java.lang.Object r2 = r12.get(r5)
            com.amap.api.mapcore2d.gm r2 = (com.amap.api.mapcore2d.gm) r2
            boolean r0 = r2.p
            if (r0 == 0) goto L58
            int r0 = r2.k
            if (r0 == r6) goto L5e
            if (r0 == r7) goto L63
            if (r0 == r8) goto L5e
            if (r0 == r9) goto L5e
        L3e:
            java.lang.Long r0 = java.lang.Long.valueOf(r15)
            java.lang.Object r6 = r11.get(r0)
            com.amap.api.mapcore2d.gm r6 = (com.amap.api.mapcore2d.gm) r6
            if (r6 == 0) goto L58
            int r1 = r6.e()
            int r0 = r2.e()
            if (r1 != r0) goto L5b
            long r0 = r6.f5195m
            r2.f5195m = r0
        L58:
            int r5 = r5 + 1
            goto L24
        L5b:
            r2.f5195m = r3
            goto L58
        L5e:
            int r1 = r2.c
            int r0 = r2.d
            goto L67
        L63:
            int r1 = r2.h
            int r0 = r2.i
        L67:
            long r15 = a(r1, r0)
            goto L3e
        L6c:
            r11.clear()
            int r5 = r12.size()
        L73:
            if (r10 >= r5) goto La9
            java.lang.Object r2 = r12.get(r10)
            com.amap.api.mapcore2d.gm r2 = (com.amap.api.mapcore2d.gm) r2
            boolean r0 = r2.p
            if (r0 == 0) goto L90
            int r0 = r2.k
            if (r0 == r6) goto L93
            if (r0 == r7) goto L9c
            if (r0 == r8) goto L93
            if (r0 == r9) goto L93
        L89:
            java.lang.Long r0 = java.lang.Long.valueOf(r15)
            r11.put(r0, r2)
        L90:
            int r10 = r10 + 1
            goto L73
        L93:
            int r1 = r2.a()
            int r0 = r2.b()
            goto La4
        L9c:
            int r1 = r2.c()
            int r0 = r2.d()
        La4:
            long r15 = a(r1, r0)
            goto L89
        La9:
            r13.b = r3
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.gl.a(java.util.ArrayList):void");
    }
}
