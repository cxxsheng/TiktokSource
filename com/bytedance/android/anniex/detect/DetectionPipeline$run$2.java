package com.bytedance.android.anniex.detect;

import X.C0IUD;
import X.C0IUE;
import X.C0LTV;
import X.C0LTX;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.DetectionPipeline$run$2", f = "DetectorConfig.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DetectionPipeline$run$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0IUD>, Object> {
    public final /* synthetic */ C0LTX $context;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DetectionPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectionPipeline$run$2(DetectionPipeline detectionPipeline, C0LTX c0ltx, Continuation<? super DetectionPipeline$run$2> continuation) {
        super(2, continuation);
        this.this$0 = detectionPipeline;
        this.$context = c0ltx;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DetectionPipeline$run$2 detectionPipeline$run$2 = new DetectionPipeline$run$2(this.this$0, this.$context, continuation);
        detectionPipeline$run$2.L$0 = obj;
        return detectionPipeline$run$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0IUD> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object second;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<C0LTV> list = this.this$0.LIZ;
            C0LTX c0ltx = this.$context;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new DetectionPipeline$run$2$results$1$1((C0LTV) it.next(), c0ltx, null), 3, null));
            }
            this.label = 1;
            obj = AwaitKt.awaitAll(arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        DetectionPipeline detectionPipeline = this.this$0;
        Iterator it2 = ((List) obj).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((Boolean) detectionPipeline.LIZJ.invoke(((Pair) next).getSecond())).booleanValue()) {
                obj2 = next;
                break;
            }
        }
        Pair pair = (Pair) obj2;
        if (pair == null || (second = pair.getSecond()) == null) {
            return new C0IUE();
        }
        return second;
    }
}
