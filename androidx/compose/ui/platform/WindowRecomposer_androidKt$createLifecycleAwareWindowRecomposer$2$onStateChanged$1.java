package androidx.compose.ui.platform;

import X.C373300EdZ;
import android.view.View;
import androidx.compose.runtime.Recomposer;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", i = {0}, l = {394}, m = "invokeSuspend", n = {"durationScaleJob"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Recomposer $recomposer;
    public final /* synthetic */ WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 $self;
    public final /* synthetic */ LifecycleOwner $source;
    public final /* synthetic */ Ref.ObjectRef<C373300EdZ> $systemDurationScaleSettingConsumer;
    public final /* synthetic */ View $this_createLifecycleAwareWindowRecomposer;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(Ref.ObjectRef<C373300EdZ> objectRef, Recomposer recomposer, LifecycleOwner lifecycleOwner, WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2, View view, Continuation<? super WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1> continuation) {
        super(2, continuation);
        this.$systemDurationScaleSettingConsumer = objectRef;
        this.$recomposer = recomposer;
        this.$source = lifecycleOwner;
        this.$self = windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;
        this.$this_createLifecycleAwareWindowRecomposer = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 = new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.$systemDurationScaleSettingConsumer, this.$recomposer, this.$source, this.$self, this.$this_createLifecycleAwareWindowRecomposer, continuation);
        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1.L$0 = obj;
        return windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r3 = 1
            r7 = 0
            if (r0 == 0) goto L1e
            if (r0 != r3) goto L16
            java.lang.Object r1 = r12.L$0
            kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L14
            goto L65
        L14:
            r2 = move-exception
            goto L7c
        L16:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L1e:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r6 = r12.L$0
            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
            kotlin.jvm.internal.Ref$ObjectRef<X.0EdZ> r0 = r12.$systemDurationScaleSettingConsumer     // Catch: java.lang.Throwable -> L78
            T r5 = r0.element     // Catch: java.lang.Throwable -> L78
            X.0EdZ r5 = (X.C373300EdZ) r5     // Catch: java.lang.Throwable -> L78
            if (r5 == 0) goto L57
            android.view.View r0 = r12.$this_createLifecycleAwareWindowRecomposer     // Catch: java.lang.Throwable -> L78
            android.content.Context r0 = r0.getContext()     // Catch: java.lang.Throwable -> L78
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L78
            kotlinx.coroutines.flow.StateFlow r2 = androidx.compose.ui.platform.WindowRecomposer_androidKt.LIZ(r0)     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L78
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L78
            float r1 = r0.floatValue()     // Catch: java.lang.Throwable -> L78
            androidx.compose.runtime.ParcelableSnapshotMutableFloatState r0 = r5.a     // Catch: java.lang.Throwable -> L78
            r0.LJII(r1)     // Catch: java.lang.Throwable -> L78
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1 r9 = new androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1     // Catch: java.lang.Throwable -> L78
            r9.<init>(r2, r5, r7)     // Catch: java.lang.Throwable -> L78
            r10 = 3
            r8 = r7
            r11 = r7
            kotlinx.coroutines.Job r1 = kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L78
            goto L58
        L57:
            r1 = r7
        L58:
            androidx.compose.runtime.Recomposer r0 = r12.$recomposer     // Catch: java.lang.Throwable -> L7b
            r12.L$0 = r1     // Catch: java.lang.Throwable -> L7b
            r12.label = r3     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r0 = r0.LJJIL(r12)     // Catch: java.lang.Throwable -> L7b
            if (r0 != r4) goto L65
            return r4
        L65:
            if (r1 == 0) goto L6a
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r1, r7, r3, r7)
        L6a:
            androidx.lifecycle.LifecycleOwner r0 = r12.$source
            androidx.lifecycle.Lifecycle r1 = r0.getLifecycle()
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 r0 = r12.$self
            r1.removeObserver(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L78:
            r2 = move-exception
            r1 = r7
            goto L7c
        L7b:
            r2 = move-exception
        L7c:
            if (r1 == 0) goto L81
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r1, r7, r3, r7)
        L81:
            androidx.lifecycle.LifecycleOwner r0 = r12.$source
            androidx.lifecycle.Lifecycle r1 = r0.getLifecycle()
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 r0 = r12.$self
            r1.removeObserver(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
