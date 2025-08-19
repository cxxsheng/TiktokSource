package com.bytedance.android.live.revlink.impl.player;

import X.C21039217Et;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public final /* synthetic */ class RevenueLayoutCore$onBizUpdate$broadcastFunc$1 extends FunctionReferenceImpl implements Function3<Matrix, RevSeiFrame, RectF, Unit> {
    public RevenueLayoutCore$onBizUpdate$broadcastFunc$1(Object obj) {
        super(3, obj, C21039217Et.class, "onBizUpdateFeed", "onBizUpdateFeed(Landroid/graphics/Matrix;Lcom/bytedance/android/live/revenue/common/player/vendor/link/RevSeiFrame;Landroid/graphics/RectF;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Matrix matrix, RevSeiFrame revSeiFrame, RectF rectF) {
        invoke2(matrix, revSeiFrame, rectF);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(android.graphics.Matrix r12, com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame r13, android.graphics.RectF r14) {
        /*
            r11 = this;
            java.lang.String r0 = "p0"
            r9 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "p1"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "p2"
            r5 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r3 = r11.receiver
            X.17Et r3 = (X.C21039217Et) r3
            r3.getClass()
            java.lang.Integer r0 = r13.LJIIL()
            if (r0 == 0) goto L57
            int r1 = r0.intValue()
            r0 = 6
            if (r1 != r0) goto L57
            java.lang.Integer r2 = r13.LJIIJJI()
            com.bytedance.android.live.revlink.link.core.UILayoutServerIndex r0 = com.bytedance.android.live.revlink.link.core.UILayoutServerIndex.Full
            int r1 = r0.ordinal()
            if (r2 == 0) goto L37
            int r0 = r2.intValue()
            if (r0 == r1) goto L57
        L37:
            X.17Eu r0 = r3.c
            boolean r0 = r0.i
            if (r0 != 0) goto L57
            r6 = 1
        L3e:
            X.17Eu r0 = r3.c
            kotlin.jvm.functions.Function1<? super X.17Bp, kotlin.Unit> r1 = r0.p
            if (r1 == 0) goto L56
            X.17Bp r4 = new X.17Bp
            java.lang.Integer r7 = r13.LJIIL()
            X.17Eu r0 = r3.c
            boolean r8 = r0.h
            java.lang.String r10 = r13.LIZ
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r1.invoke(r4)
        L56:
            return
        L57:
            r6 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.player.RevenueLayoutCore$onBizUpdate$broadcastFunc$1.invoke2(android.graphics.Matrix, com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame, android.graphics.RectF):void");
    }
}
