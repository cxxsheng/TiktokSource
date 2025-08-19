package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19940412tL {
    public final SmartServiceConfig LIZ;
    public final LinkedList<C19936312sg> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;

    public final void LIZ() {
        int i;
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        this.LJII = C199926134f.LIZIZ(this.LIZLLL, -1);
        int iLIZIZ = C199926134f.LIZIZ(this.LJ, -1);
        this.LJI = iLIZIZ;
        if (this.LJII < 0) {
            this.LJII = iLIZIZ;
        }
        if (iLIZIZ >= 0 && (i = this.LJII) >= 0 && i < iLIZIZ && i <= iLIZIZ) {
            while (true) {
                C19936312sg c19936312sg = new C19936312sg(iLIZIZ, this.LIZJ);
                if (c19936312sg.LIZ()) {
                    synchronized (this.LIZIZ) {
                        this.LIZIZ.addLast(c19936312sg);
                    }
                }
                if (iLIZIZ == i) {
                    break;
                } else {
                    iLIZIZ--;
                }
            }
        }
        int i2 = this.LJII;
        if (i2 >= 12) {
            for (int i3 = i2 - 12; i3 < i2; i3++) {
                new C19936312sg(i3, this.LIZJ).LIZIZ();
            }
        }
    }

    public C19940412tL(SmartServiceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new LinkedList<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("combine_");
        sb.append(config.a);
        String strRelease = StringBuilderCache.release(sb);
        this.LIZJ = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("_beginIndex");
        this.LIZLLL = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("_endIndex");
        this.LJ = StringBuilderCache.release(sb3);
        this.LJI = -1;
        this.LJII = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    public final ArrayList<C19936312sg> LIZIZ(int i, boolean z) {
        C19936312sg c19936312sg;
        ArrayList<C19936312sg> arrayList = new ArrayList<>(i);
        synchronized (this.LIZIZ) {
            int size = this.LIZIZ.size();
            int i2 = i + z;
            while (z < i2) {
                if (z >= size) {
                    c19936312sg = null;
                } else {
                    c19936312sg = this.LIZIZ.get(z);
                }
                arrayList.add(c19936312sg);
                z++;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[Catch: all -> 0x00c7, TryCatch #0 {, blocks: (B:6:0x0010, B:8:0x0018, B:9:0x0021, B:11:0x002b, B:13:0x003b, B:14:0x004f, B:18:0x005d, B:19:0x005f, B:21:0x0063, B:22:0x0067), top: B:49:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig r10, com.ss.ugc.clientai.core.api.SmartInputData r11, boolean r12) {
        /*
            r9 = this;
            java.lang.String r0 = "combineTypeConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r9.LIZ()
            java.util.LinkedList<X.12sg> r7 = r9.LIZIZ
            monitor-enter(r7)
            r4 = 0
            r8 = 1
            r6 = 0
            if (r12 != 0) goto L21
            java.util.LinkedList<X.12sg> r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> Lc7
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lc7
            if (r0 != 0) goto L21
            java.util.LinkedList<X.12sg> r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r5 = r0.getFirst()     // Catch: java.lang.Throwable -> Lc7
            r3 = r6
            r2 = r6
            goto L77
        L21:
            java.util.LinkedList<X.12sg> r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> Lc7
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lc7
            r0 = r0 ^ 1
            if (r0 == 0) goto L58
            java.util.LinkedList<X.12sg> r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r3 = r0.getFirst()     // Catch: java.lang.Throwable -> Lc7
            java.util.LinkedList<X.12sg> r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> Lc7
            int r1 = r0.size()     // Catch: java.lang.Throwable -> Lc7
            r0 = 16
            if (r1 < r0) goto L56
            java.util.LinkedList<X.12sg> r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r2 = r0.removeLast()     // Catch: java.lang.Throwable -> Lc7
            java.util.LinkedList<X.12sg> r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r0 = r0.getLast()     // Catch: java.lang.Throwable -> Lc7
            X.12sg r0 = (X.C19936312sg) r0     // Catch: java.lang.Throwable -> Lc7
            int r0 = r0.LIZ     // Catch: java.lang.Throwable -> Lc7
            r9.LJII = r0     // Catch: java.lang.Throwable -> Lc7
            r9.LJIIIIZZ = r8     // Catch: java.lang.Throwable -> Lc7
        L4f:
            int r0 = r9.LJI     // Catch: java.lang.Throwable -> Lc7
            int r0 = r0 + 1
            r9.LJI = r0     // Catch: java.lang.Throwable -> Lc7
            goto L5b
        L56:
            r2 = r6
            goto L4f
        L58:
            r3 = r6
            r2 = r6
            goto L4f
        L5b:
            if (r0 >= 0) goto L5f
            r9.LJI = r4     // Catch: java.lang.Throwable -> Lc7
        L5f:
            int r0 = r9.LJII     // Catch: java.lang.Throwable -> Lc7
            if (r0 >= 0) goto L67
            int r0 = r9.LJI     // Catch: java.lang.Throwable -> Lc7
            r9.LJII = r0     // Catch: java.lang.Throwable -> Lc7
        L67:
            r9.LJIIIIZZ = r8     // Catch: java.lang.Throwable -> Lc7
            X.12sg r5 = new X.12sg     // Catch: java.lang.Throwable -> Lc7
            int r1 = r9.LJI     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r0 = r9.LIZJ     // Catch: java.lang.Throwable -> Lc7
            r5.<init>(r1, r0)     // Catch: java.lang.Throwable -> Lc7
            java.util.LinkedList<X.12sg> r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> Lc7
            r0.addFirst(r5)     // Catch: java.lang.Throwable -> Lc7
        L77:
            monitor-exit(r7)
            X.12sg r5 = (X.C19936312sg) r5
            if (r5 == 0) goto Lb4
            if (r11 != 0) goto L83
            com.ss.ugc.clientai.core.api.SmartInputData r11 = new com.ss.ugc.clientai.core.api.SmartInputData
            r11.<init>(r4, r8, r6)
        L83:
            monitor-enter(r5)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> L99
            r11.LIZLLL = r0     // Catch: java.lang.Throwable -> L99
            com.ss.ugc.clientai.core.api.SmartServiceConfig r0 = r9.LIZ     // Catch: java.lang.Throwable -> L99
            com.ss.ugc.clientai.core.api.SmartServiceConfig r1 = X.C19950212uv.LIZ(r0)     // Catch: java.lang.Throwable -> L99
            X.12tY r0 = com.ss.android.ugc.aweme.feature.api.MLDataCenterService.Companion     // Catch: java.lang.Throwable -> L99
            r0.getClass()     // Catch: java.lang.Throwable -> L99
            com.ss.android.ugc.aweme.feature.api.IMLDataCenterService r0 = X.C19940212tJ.LIZ     // Catch: java.lang.Throwable -> L99
            r0.fillFeatures(r1, r11)     // Catch: java.lang.Throwable -> L99
            goto L9c
        L99:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L9c:
            monitor-exit(r5)
            r5.LIZJ()
            boolean r0 = r9.LJIIIIZZ
            if (r0 == 0) goto Lb4
            r9.LJIIIIZZ = r4
            java.lang.String r1 = r9.LIZLLL
            int r0 = r9.LJII
            X.C199926134f.LJIIJJI(r1, r0)
            java.lang.String r1 = r9.LJ
            int r0 = r9.LJI
            X.C199926134f.LJIIJJI(r1, r0)
        Lb4:
            X.12sg r3 = (X.C19936312sg) r3
            if (r3 == 0) goto Lbf
            boolean r0 = r3.LIZJ
            if (r0 != 0) goto Lbf
            r3.LIZJ()
        Lbf:
            X.12sg r2 = (X.C19936312sg) r2
            if (r2 == 0) goto Lc6
            r2.LIZIZ()
        Lc6:
            return
        Lc7:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19940412tL.LIZJ(com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig, com.ss.ugc.clientai.core.api.SmartInputData, boolean):void");
    }
}
