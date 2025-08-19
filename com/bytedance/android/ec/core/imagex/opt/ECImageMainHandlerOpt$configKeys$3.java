package com.bytedance.android.ec.core.imagex.opt;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes17.dex */
public /* synthetic */ class ECImageMainHandlerOpt$configKeys$3 extends FunctionReferenceImpl implements Function2<List<? extends String>, Continuation<? super Unit>, Object>, SuspendFunction {
    public ECImageMainHandlerOpt$configKeys$3(Object obj) {
        super(2, obj, ECImageMainHandlerOpt.class, "onInitConfig", "onInitConfig(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super Unit> continuation) {
        return invoke2((List<String>) list, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<String> list, Continuation<? super Unit> continuation) {
        return ((ECImageMainHandlerOpt) this.receiver).LIZIZ(list, continuation);
    }
}
