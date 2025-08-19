package com.bytedance.android.live.broadcastgame.effectgame.base;

import X.InterfaceC1438860nRB;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS120S0201000_30;
import kotlin.jvm.internal.ALambdaS67S0301000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class SafeThreadEffectFetchCallBackDelegate implements InterfaceC1438860nRB {
    public final InterfaceC1438860nRB LIZ;
    public final Lazy LIZIZ;

    public SafeThreadEffectFetchCallBackDelegate(InterfaceC1438860nRB callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = callBack;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((SafeThreadEffectFetchCallBackDelegate$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.broadcastgame.effectgame.base.SafeThreadEffectFetchCallBackDelegate$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SafeThreadEffectFetchCallBackDelegate$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(final Function0<Unit> function0) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ((Handler) this.LIZIZ.getValue()).post(new Runnable() { // from class: X.0JZc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1438860nRB
    public final void LIZ(int i, Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        LJ(new ALambdaS120S0201000_30(this, i, sticker, 0));
    }

    @Override // X.InterfaceC1438860nRB
    public final void LIZLLL(int i, Sticker sticker, ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        LJ(new ALambdaS67S0301000_30(this, i, sticker, exceptionResult, 1));
    }

    @Override // X.InterfaceC1438860nRB
    public final void LIZIZ(final int i, final boolean z, final int i2, final Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        LJ(new Function0<Unit>() { // from class: com.bytedance.android.live.broadcastgame.effectgame.base.SafeThreadEffectFetchCallBackDelegate$onSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZ.LIZIZ(i, z, i2, sticker);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1438860nRB
    public final void LIZJ(final int i, final int i2, final long j, final Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        LJ(new Function0<Unit>() { // from class: com.bytedance.android.live.broadcastgame.effectgame.base.SafeThreadEffectFetchCallBackDelegate$onProgress$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZ.LIZJ(i, i2, j, sticker);
                return Unit.INSTANCE;
            }
        });
    }
}
