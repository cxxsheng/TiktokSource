package com.bytedance.android.livesdk.ktvimpl.base;

import X.C312290C5w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class KtvControlWidget$onCreate$4$1 extends FunctionReferenceImpl implements Function1<C312290C5w, Unit> {
    public KtvControlWidget$onCreate$4$1(Object obj) {
        super(1, obj, KtvControlWidget.class, "handleVoiceSceneChange", "handleVoiceSceneChange(Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C312290C5w c312290C5w) {
        invoke2(c312290C5w);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd A[PHI: r2
      0x00cd: PHI (r2v1 boolean) = (r2v0 boolean), (r2v7 boolean) binds: [B:28:0x00c9, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(X.C312290C5w r7) {
        /*
            r6 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r3 = r6.receiver
            com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget r3 = (com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget) r3
            r3.getClass()
            int r1 = r7.LIZ
            r5 = 1
            r4 = 9
            if (r1 != r4) goto Lc8
            int r0 = r7.LIZIZ
            if (r0 != 0) goto Lc8
            r2 = 1
        L18:
            int r1 = r7.LIZIZ
            r0 = 61
            if (r1 != r0) goto Lcd
            r0 = 1
        L1f:
            com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LJIIL(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "event:"
            r1.append(r0)
            int r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = X.C269880Ab9.LIZIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = ", invoke class :"
            r1.append(r0)
            java.lang.Class<com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget> r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            java.lang.String r2 = r3.e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleVoiceSceneChange:$"
            r1.append(r0)
            int r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            int r0 = r7.LIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto Lb1
            int r2 = r1.intValue()
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            java.lang.Boolean r0 = r0.P0
            if (r0 != 0) goto Lbf
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r1 = X.C0PWP.LJI()
            int r0 = r7.LIZ
            if (r0 == r4) goto L91
            r5 = 0
        L91:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r1.P0 = r0
        L97:
            java.lang.Integer r0 = r3.s
            if (r0 == 0) goto La9
            if (r2 == r4) goto La9
            if (r2 == r4) goto La9
            java.lang.String r0 = "switch_function_type"
            com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJJZ(r0)
            java.lang.String r0 = "mode_switch"
            com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJJLZIJ(r0)
        La9:
            int r0 = r7.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.s = r0
        Lb1:
            int r2 = r7.LIZ
            kotlin.Lazy r0 = com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper.LIZ
            kotlin.jvm.internal.ALambdaS160S0101000_15 r1 = new kotlin.jvm.internal.ALambdaS160S0101000_15
            r0 = 2
            r1.<init>(r2, r3, r0)
            r3.Jg()
            return
        Lbf:
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r1 = X.C0PWP.LJI()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.P0 = r0
            goto L97
        Lc8:
            r2 = 0
            if (r1 != r4) goto Lcd
            goto L18
        Lcd:
            r0 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget$onCreate$4$1.invoke2(X.0C5w):void");
    }
}
