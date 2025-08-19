package com.bytedance.android.live.broadcastgame.channel.receiver.helper;

import X.InterfaceC785790UlK;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImAlignHelper {
    public final Function1<InterfaceC785790UlK, Unit> LIZ;
    public final TransmitHandler LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public ImAlignHelper(Function1<? super InterfaceC785790UlK, Unit> dispatch) {
        Intrinsics.checkNotNullParameter(dispatch, "dispatch");
        this.LIZ = dispatch;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImAlignHelper_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(75));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(76));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C785740UlF r12) {
        /*
            r11 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            int r1 = r12.LIZIZ()
            com.bytedance.android.live.broadcastgame.api.channel.DelayType r0 = com.bytedance.android.live.broadcastgame.api.channel.DelayType.NO_DELAY
            int r0 = r0.getValue()
            if (r1 == r0) goto L6a
            long r1 = r12.LIZIZ
            r9 = 0
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 == 0) goto L6a
            X.0UlG r6 = new X.0UlG
            kotlin.jvm.internal.ALambdaS903S0100000_19 r1 = new kotlin.jvm.internal.ALambdaS903S0100000_19
            r0 = 24
            r1.<init>(r11, r0)
            r6.<init>(r12, r1)
            kotlin.Lazy r0 = r11.LIZJ
            java.lang.Object r7 = r0.getValue()
            X.0Ul1 r7 = (X.C785600Ul1) r7
            long r4 = r12.LIZIZ
            int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r0 <= 0) goto L67
            long r2 = r7.LIZJ
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 <= 0) goto L67
            long r0 = r7.LIZIZ
            int r8 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r8 <= 0) goto L67
            long r4 = r4 - r2
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r7.LIZIZ
            long r2 = r2 - r0
            long r4 = r4 - r2
            long r2 = X.C785600Ul1.LJ
            long r0 = X.C785600Ul1.LIZLLL
            long r0 = java.lang.Math.min(r0, r4)
            long r1 = java.lang.Math.max(r2, r0)
            r7.LIZ = r1
        L56:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r11.LIZIZ
            r0.postDelayed(r6, r1)
            kotlin.Lazy r0 = r11.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.util.PriorityQueue r0 = (java.util.PriorityQueue) r0
            r0.offer(r6)
            return
        L67:
            long r1 = r7.LIZ
            goto L56
        L6a:
            kotlin.jvm.functions.Function1<X.0UlK, kotlin.Unit> r0 = r11.LIZ
            r0.invoke(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.channel.receiver.helper.ImAlignHelper.LIZ(X.0UlF):void");
    }
}
