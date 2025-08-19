package X;

import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.ies.fluent2.net.RequestType;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180051ADo<Item, Response, RequestParam> {
    public final C2180021ADl<Item, Response, RequestParam> LIZ;
    public final int LIZIZ;
    public final InterfaceC2180411AEy<Item> LIZJ;
    public int LIZLLL;
    public boolean LJ;

    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r11, boolean r12) {
        /*
            r10 = this;
            if (r11 < 0) goto L8
            boolean r0 = r10.LJ
            if (r0 == 0) goto L9
            if (r12 != 0) goto L9
        L8:
            return
        L9:
            r10.LIZLLL = r11
            int r0 = r10.LIZIZ
            int r0 = r11 - r0
            java.lang.String r7 = "prefetch"
            r6 = 0
            r1 = 0
            java.lang.String r5 = "FluentDataSource"
            r4 = 1
            if (r0 >= 0) goto L8d
            X.1ADl<Item, Response, RequestParam> r8 = r10.LIZ
            boolean r0 = r8.LJIILIIL
            if (r0 != 0) goto L46
            com.bytedance.ies.fluent2.net.FluentRepository<Item, Response, RequestParam> r9 = r8.LIZ
            boolean r0 = r9 instanceof X.InterfaceC2179991ADi
            if (r0 == 0) goto L83
            X.1ADi r9 = (X.InterfaceC2179991ADi) r9
            if (r9 == 0) goto L83
            com.bytedance.ies.fluent2.net.RequestType r3 = com.bytedance.ies.fluent2.net.RequestType.PREPEND
            boolean r0 = r9.LIZ()
            if (r0 == 0) goto L83
            com.bytedance.ies.fluent2.builder.LogConfig<Item> r2 = r8.LIZJ
            if (r2 == 0) goto L39
            java.lang.String r0 = "触发向前加载 —— 触发分段刷新"
            r2.LIZ(r5, r0)
        L39:
            r8.LJIILIIL = r4
            Y.ARunnableS95S0300000_46 r2 = new Y.ARunnableS95S0300000_46
            r0 = 1
            r2.<init>(r3, r8, r9, r0)
            java.util.concurrent.Executor r0 = X.C1AE2.LIZJ
            r0.execute(r2)
        L46:
            r8 = 1
        L47:
            X.1AEy<Item> r0 = r10.LIZJ
            int r3 = r0.size()
            int r2 = r11 + 1
            int r0 = r10.LIZIZ
            int r2 = r2 + r0
            if (r3 >= r2) goto L8f
            X.1ADl<Item, Response, RequestParam> r8 = r10.LIZ
            boolean r0 = r8.LJIIL
            if (r0 != 0) goto L8
            com.bytedance.ies.fluent2.net.FluentRepository<Item, Response, RequestParam> r3 = r8.LIZ
            boolean r0 = r3 instanceof X.InterfaceC2179991ADi
            if (r0 == 0) goto L95
            X.1ADi r3 = (X.InterfaceC2179991ADi) r3
            if (r3 == 0) goto L95
            com.bytedance.ies.fluent2.net.RequestType r2 = com.bytedance.ies.fluent2.net.RequestType.APPEND
            boolean r0 = r3.LIZ()
            if (r0 == 0) goto L95
            com.bytedance.ies.fluent2.builder.LogConfig<Item> r1 = r8.LIZJ
            if (r1 == 0) goto L75
            java.lang.String r0 = "触发向后加载 —— 触发分段刷新"
            r1.LIZ(r5, r0)
        L75:
            r8.LJIIL = r4
            Y.ARunnableS95S0300000_46 r1 = new Y.ARunnableS95S0300000_46
            r0 = 1
            r1.<init>(r2, r8, r3, r0)
            java.util.concurrent.Executor r0 = X.C1AE2.LIZJ
            r0.execute(r1)
            return
        L83:
            com.bytedance.ies.fluent2.net.RequestType r0 = com.bytedance.ies.fluent2.net.RequestType.PREPEND
            X.1ADa r0 = r8.LIZLLL(r0)
            r0.LIZLLL(r1, r7, r6)
            goto L46
        L8d:
            r8 = 0
            goto L47
        L8f:
            if (r8 != 0) goto L8
            r0 = -1
            r10.LIZLLL = r0
            return
        L95:
            com.bytedance.ies.fluent2.net.RequestType r0 = com.bytedance.ies.fluent2.net.RequestType.APPEND
            X.1ADa r0 = r8.LIZLLL(r0)
            r0.LIZLLL(r1, r7, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2180051ADo.LIZ(int, boolean):void");
    }

    public C2180051ADo(int i, ListCache listCache, C2180021ADl dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(listCache, "listCache");
        this.LIZ = dataSource;
        this.LIZIZ = i;
        this.LIZJ = listCache;
        listCache.LJIIJ(AFLambdaS405S0000000_46.get$arr$(7)).LJI(new C1AFQ() { // from class: X.1ADr
            @Override // X.C1AFQ
            public final void update(Object obj) {
                C2180051ADo this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                int i2 = this$0.LIZLLL;
                if (i2 > 0) {
                    this$0.LIZ(i2, false);
                }
            }
        });
        RequestType requestType = RequestType.REFRESH;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        C2180031ADm<Item, Response, RequestParam> c2180031ADm = dataSource.LJFF;
        c2180031ADm.getClass();
        C1AFJ<Response> c1afj = c2180031ADm.LJ.get(requestType);
        Intrinsics.checkNotNull(c1afj);
        c1afj.LJI(new C1AFQ() { // from class: X.1ADs
            @Override // X.C1AFQ
            public final void update(Object obj) {
                int i2;
                C2180051ADo this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (obj != null && (i2 = this$0.LIZLLL) > 0) {
                    this$0.LIZ(i2, false);
                }
            }
        });
        RequestType requestType2 = RequestType.PREPEND;
        Intrinsics.checkNotNullParameter(requestType2, "requestType");
        C2180031ADm<Item, Response, RequestParam> c2180031ADm2 = dataSource.LJFF;
        c2180031ADm2.getClass();
        C1AFJ<Response> c1afj2 = c2180031ADm2.LJ.get(requestType2);
        Intrinsics.checkNotNull(c1afj2);
        c1afj2.LJI(new C1AFQ() { // from class: X.1ADs
            @Override // X.C1AFQ
            public final void update(Object obj) {
                int i2;
                C2180051ADo this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (obj != null && (i2 = this$0.LIZLLL) > 0) {
                    this$0.LIZ(i2, false);
                }
            }
        });
        RequestType requestType3 = RequestType.APPEND;
        Intrinsics.checkNotNullParameter(requestType3, "requestType");
        C2180031ADm<Item, Response, RequestParam> c2180031ADm3 = dataSource.LJFF;
        c2180031ADm3.getClass();
        C1AFJ<Response> c1afj3 = c2180031ADm3.LJ.get(requestType3);
        Intrinsics.checkNotNull(c1afj3);
        c1afj3.LJI(new C1AFQ() { // from class: X.1ADs
            @Override // X.C1AFQ
            public final void update(Object obj) {
                int i2;
                C2180051ADo this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (obj != null && (i2 = this$0.LIZLLL) > 0) {
                    this$0.LIZ(i2, false);
                }
            }
        });
    }
}
