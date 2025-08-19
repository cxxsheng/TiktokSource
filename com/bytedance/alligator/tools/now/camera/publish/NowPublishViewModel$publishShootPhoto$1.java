package com.bytedance.alligator.tools.now.camera.publish;

import X.C1772090w6e;
import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel$publishShootPhoto$1", f = "NowPublishViewModel.kt", i = {}, l = {291, 296}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NowPublishViewModel$publishShootPhoto$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ NowPublishFileSaveHandler $fileHandler;
    public final /* synthetic */ Function0<Unit> $onInterceptExchangePublish;
    public final /* synthetic */ C1772090w6e $shootResult;
    public int label;
    public final /* synthetic */ NowPublishViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowPublishViewModel$publishShootPhoto$1(NowPublishFileSaveHandler nowPublishFileSaveHandler, NowPublishViewModel nowPublishViewModel, C1772090w6e c1772090w6e, FragmentActivity fragmentActivity, Function0<Unit> function0, Continuation<? super NowPublishViewModel$publishShootPhoto$1> continuation) {
        super(2, continuation);
        this.$fileHandler = nowPublishFileSaveHandler;
        this.this$0 = nowPublishViewModel;
        this.$shootResult = c1772090w6e;
        this.$activity = fragmentActivity;
        this.$onInterceptExchangePublish = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowPublishViewModel$publishShootPhoto$1(this.$fileHandler, this.this$0, this.$shootResult, this.$activity, this.$onInterceptExchangePublish, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinishSecondary$$inlined$filterIsInstance$1] */
    /* JADX WARN: Type inference failed for: r4v45, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v11, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel$publishShootPhoto$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
