package com.bytedance.android.accessibilityLib_Impl.base;

import X.C563620Lwr;
import android.content.Context;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.android.accessibilityLib_Impl.base.AccessibilityLibCoreIsolation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Impl.base.AccessibilityLibCoreIsolation$reStartEngineAfterSpecialCondition$1$1", f = "AccessibilityLibCoreIsolation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AccessibilityLibCoreIsolation$reStartEngineAfterSpecialCondition$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AccessibilityLibCoreIsolation.ReStartAccessibilityEngineCondition $condition;
    public int label;
    public final /* synthetic */ AccessibilityLibCoreIsolation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityLibCoreIsolation$reStartEngineAfterSpecialCondition$1$1(AccessibilityLibCoreIsolation.ReStartAccessibilityEngineCondition reStartAccessibilityEngineCondition, AccessibilityLibCoreIsolation accessibilityLibCoreIsolation, Continuation<? super AccessibilityLibCoreIsolation$reStartEngineAfterSpecialCondition$1$1> continuation) {
        super(2, continuation);
        this.$condition = reStartAccessibilityEngineCondition;
        this.this$0 = accessibilityLibCoreIsolation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccessibilityLibCoreIsolation$reStartEngineAfterSpecialCondition$1$1(this.$condition, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reStartEngineAfterSpecialCondition ");
            sb.append(this.$condition);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            AccessibilityLibCoreIsolation accessibilityLibCoreIsolation = this.this$0;
            Context contextLIZ = C563620Lwr.LIZ();
            accessibilityLibCoreIsolation.getClass();
            boolean zLJIIIIZZ = AccessibilityLibCoreIsolation.LJIIIIZZ(contextLIZ);
            boolean zLJFF = this.this$0.LJFF();
            AccessibilityLibCoreIsolation accessibilityLibCoreIsolation2 = this.this$0;
            accessibilityLibCoreIsolation2.LIZIZ = zLJIIIIZZ;
            if (!zLJFF && zLJIIIIZZ) {
                accessibilityLibCoreIsolation2.LIZLLL(true, false);
                this.this$0.LIZ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
