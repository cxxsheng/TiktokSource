package com.bytedance.android.anniex.lite.flow.web.task;

import X.C1528010pky;
import X.C1528110pl8;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebModelPreloadTask$work$2", f = "AnnieXWebModelPreloadTask.kt", i = {0, 0, 0, 1, 1, 1, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_8, MotionEventCompat.AXIS_GENERIC_10, MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {"loadStateModel", "preTaskModel", "schemaModelUnion", "loadStateModel", "preTaskModel", "schemaModelUnion", "loadStateModel", "preTaskModel"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes26.dex */
public final class AnnieXWebModelPreloadTask$work$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1528010pky $input;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C1528110pl8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXWebModelPreloadTask$work$2(C1528010pky c1528010pky, C1528110pl8 c1528110pl8, Continuation<? super AnnieXWebModelPreloadTask$work$2> continuation) {
        super(2, continuation);
        this.$input = c1528010pky;
        this.this$0 = c1528110pl8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXWebModelPreloadTask$work$2(this.$input, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebModelPreloadTask$work$2$2", f = "AnnieXWebModelPreloadTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebModelPreloadTask$work$2$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<SchemaModelUnion, Boolean, Continuation<? super SchemaModelUnion>, Object> {
        public /* synthetic */ Object L$0;
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        public final Object invoke(SchemaModelUnion schemaModelUnion, boolean z, Continuation<? super SchemaModelUnion> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = schemaModelUnion;
            anonymousClass2.Z$0 = z;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SchemaModelUnion schemaModelUnion, Boolean bool, Continuation<? super SchemaModelUnion> continuation) {
            return invoke(schemaModelUnion, bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                if (!this.Z$0) {
                    return null;
                }
                return obj2;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dc A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebModelPreloadTask$work$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
