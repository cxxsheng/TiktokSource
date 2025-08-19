package com.bytedance.alligator.tools.now.camera.publish;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel$publishShootPhoto$1$fileResult$1", f = "NowPublishViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class NowPublishViewModel$publishShootPhoto$1$fileResult$1 extends SuspendLambda implements Function3<String, String, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public NowPublishViewModel$publishShootPhoto$1$fileResult$1(Continuation<? super NowPublishViewModel$publishShootPhoto$1$fileResult$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(String str, String str2, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
        return invoke2(str, str2, (Continuation<? super Pair<String, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(String str, String str2, Continuation<? super Pair<String, String>> continuation) {
        NowPublishViewModel$publishShootPhoto$1$fileResult$1 nowPublishViewModel$publishShootPhoto$1$fileResult$1 = new NowPublishViewModel$publishShootPhoto$1$fileResult$1(continuation);
        nowPublishViewModel$publishShootPhoto$1$fileResult$1.L$0 = str;
        nowPublishViewModel$publishShootPhoto$1$fileResult$1.L$1 = str2;
        return nowPublishViewModel$publishShootPhoto$1$fileResult$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return TuplesKt.to(this.L$0, this.L$1);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
