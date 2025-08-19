package com.bytedance.android.livesdk.arch.task;

import X.AbstractC1622330sD6;
import X.AbstractC1622700sDh;
import X.C1622200sCt;
import X.InterfaceC1622870sDy;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CheckShowTask extends AbstractC1622700sDh {
    public Disposable LJ;
    public Disposable LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;

    public CheckShowTask() {
        super(TaskId.CheckShow);
        this.LJI = Integer.MIN_VALUE;
        this.LJIIIZ = C1622200sCt.LIZ.LIZ();
    }

    @Override // X.AbstractC1622700sDh
    public final boolean LJI(InterfaceC1622870sDy interfaceC1622870sDy) {
        Disposable disposable;
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL;
        if (interfaceC1622870sDy != null) {
            AbstractC1622330sD6 abstractC1622330sD6LJ = interfaceC1622870sDy.LJ();
            if (abstractC1622330sD6LJ != null && (toolbarMatchInterfaceLIZLLL = abstractC1622330sD6LJ.LIZLLL()) != null && !toolbarMatchInterfaceLIZLLL.LIZLLL()) {
                interfaceC1622870sDy.LIZLLL(false);
            } else {
                interfaceC1622870sDy.LIZLLL(true);
            }
        }
        Disposable disposable2 = this.LJFF;
        if ((disposable2 == null || !Intrinsics.areEqual(disposable2, this.LJ)) && (disposable = this.LJ) != null) {
            disposable.dispose();
        }
        return super.LJI(interfaceC1622870sDy);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
    @Override // X.AbstractC1622700sDh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.InterfaceC1622870sDy r9) {
        /*
            r8 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0sD6 r7 = r9.LJ()
            java.util.List<X.0sDq> r2 = r7.LIZIZ
            r3 = 0
            if (r2 == 0) goto Leb
            int r1 = r8.LJI
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r0) goto L20
            r0 = r2
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            int r0 = r8.LJIIIZ
            int r1 = r1 + r0
            r8.LJI = r1
        L20:
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L26:
            boolean r0 = r2.hasNext()
            r6 = 1
            r4 = 0
            if (r0 == 0) goto Le8
            java.lang.Object r5 = r2.next()
            r1 = r5
            X.0sDq r1 = (X.InterfaceC1622790sDq) r1
            boolean r0 = r1.LIZIZ(r7)
            if (r0 == 0) goto L26
            com.bytedance.android.livesdk.arch.intercept.InterceptType r1 = r1.getIdentity()
            com.bytedance.android.livesdk.arch.intercept.InterceptType r0 = com.bytedance.android.livesdk.arch.intercept.InterceptType.BizCheck
            if (r1 != r0) goto L49
            boolean r0 = r8.LJIIIIZZ
            r0 = r0 ^ 1
            if (r0 == 0) goto L26
        L49:
            X.0sDq r5 = (X.InterfaceC1622790sDq) r5
            if (r5 == 0) goto Leb
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface r0 = r7.LIZLLL()
            if (r0 == 0) goto Le5
            java.lang.String r0 = r0.LIZIZ()
        L5a:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "comp"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r3] = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.android.livesdk.arch.intercept.InterceptType r0 = r5.getIdentity()
            java.lang.String r0 = r0.name()
            r1.append(r0)
            r0 = 45
            r1.append(r0)
            com.bytedance.android.livesdk.arch.intercept.InterceptType r0 = r5.getIdentity()
            java.lang.String r0 = r0.getDesc()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "interceptor"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r6] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r0 = "展示被拦截"
            X.AbstractC1622700sDh.LJII(r0, r1)
            r5.onIntercept()
            io.reactivex.Observable r6 = r5.LIZ()
            if (r6 == 0) goto Lde
            java.lang.String r0 = "监听业务条件是否满足"
            X.AbstractC1622700sDh.LJII(r0, r4)
            kotlin.jvm.internal.ALambdaS255S0300000_32 r1 = new kotlin.jvm.internal.ALambdaS255S0300000_32
            r0 = 9
            r1.<init>(r8, r5, r9, r0)
            Y.AConsumerS119S0100000_32 r3 = new Y.AConsumerS119S0100000_32
            r0 = 104(0x68, float:1.46E-43)
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS916S0100000_32 r1 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 145(0x91, float:2.03E-43)
            r1.<init>(r8, r0)
            Y.AConsumerS119S0100000_32 r2 = new Y.AConsumerS119S0100000_32
            r0 = 104(0x68, float:1.46E-43)
            r2.<init>(r1, r0)
            Y.AActionS415S0200000_32 r1 = new Y.AActionS415S0200000_32
            r0 = 5
            r1.<init>(r8, r5, r0)
            io.reactivex.disposables.Disposable r2 = r6.subscribe(r3, r2, r1)
            if (r2 == 0) goto Lde
            com.bytedance.android.livesdk.arch.intercept.InterceptType r1 = r5.getIdentity()
            com.bytedance.android.livesdk.arch.intercept.InterceptType r0 = com.bytedance.android.livesdk.arch.intercept.InterceptType.BizCheck
            if (r1 != r0) goto Lda
            r8.LJFF = r2
        Lda:
            r4 = r2
        Ldb:
            r8.LJ = r4
            return
        Lde:
            java.lang.String r1 = "业务不继续监听条件是否满足，直接中断展示"
            r0 = 0
            r8.LIZIZ(r1, r0, r0)
            goto Ldb
        Le5:
            r0 = r4
            goto L5a
        Le8:
            r5 = r4
            goto L49
        Leb:
            r8.LJIIIIZZ = r3
            X.AbstractC1622700sDh.LIZLLL(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.arch.task.CheckShowTask.LJFF(X.0sDy):void");
    }
}
