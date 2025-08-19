package com.bytedance.android.ec.yata.store.core;

import X.C0E7G;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes48.dex */
public final class YataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1$dispatch$dispatchBlock$1 extends Lambda implements Function0<C0E7G> {
    public final /* synthetic */ C0E7G $action;
    public final /* synthetic */ boolean $isMain;
    public final /* synthetic */ YataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1$dispatch$dispatchBlock$1(YataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1 yataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1, boolean z, C0E7G c0e7g) {
        super(0);
        this.this$0 = yataMiddlewareKt$createMainDispatcherMiddleWare$middleware$1$createDispatcherEnhancer$1$enhance$1;
        this.$isMain = z;
        this.$action = c0e7g;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ C0E7G invoke() {
        YaTaLog.INSTANCE.d("YataState_YataMiddleware", new ALambdaS882S0100000_51(this, 16));
        return this.this$0.LIZIZ.LIZ(this.$action);
    }
}
