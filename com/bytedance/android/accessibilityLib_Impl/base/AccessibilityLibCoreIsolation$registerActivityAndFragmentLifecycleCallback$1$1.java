package com.bytedance.android.accessibilityLib_Impl.base;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.processor.TraverseFromType;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Impl.base.AccessibilityLibCoreIsolation$registerActivityAndFragmentLifecycleCallback$1$1", f = "AccessibilityLibCoreIsolation.kt", i = {}, l = {401}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AccessibilityLibCoreIsolation$registerActivityAndFragmentLifecycleCallback$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $this_run;
    public int label;
    public final /* synthetic */ AccessibilityLibCoreIsolation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityLibCoreIsolation$registerActivityAndFragmentLifecycleCallback$1$1(Activity activity, AccessibilityLibCoreIsolation accessibilityLibCoreIsolation, Continuation<? super AccessibilityLibCoreIsolation$registerActivityAndFragmentLifecycleCallback$1$1> continuation) {
        super(2, continuation);
        this.$this_run = activity;
        this.this$0 = accessibilityLibCoreIsolation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccessibilityLibCoreIsolation$registerActivityAndFragmentLifecycleCallback$1$1(this.$this_run, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Window window = this.$this_run.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            AccessibilityLibCoreIsolation accessibilityLibCoreIsolation = this.this$0;
            AccessibilityCommonToolExtKt.LJ("registerActivityAndFragmentLifecycleCallback>>> we monitor mainactivity once");
            accessibilityLibCoreIsolation.LJI(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, TraverseFromType.ActivityPostResumed);
            return Unit.INSTANCE;
        }
        return null;
    }
}
