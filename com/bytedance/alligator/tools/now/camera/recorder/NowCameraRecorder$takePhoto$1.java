package com.bytedance.alligator.tools.now.camera.recorder;

import X.C1765930vwi;
import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder$takePhoto$1", f = "NowCameraRecorder.kt", i = {}, l = {586, 587, 591}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NowCameraRecorder$takePhoto$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C1765930vwi, Unit> $onFinish;
    public final /* synthetic */ Function1<Continuation<? super Bitmap>, Object> $takePhotoActual;
    public int label;
    public final /* synthetic */ NowCameraRecorder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NowCameraRecorder$takePhoto$1(NowCameraRecorder nowCameraRecorder, Function1<? super Continuation<? super Bitmap>, ? extends Object> function1, Function1<? super C1765930vwi, Unit> function12, Continuation<? super NowCameraRecorder$takePhoto$1> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraRecorder;
        this.$takePhotoActual = function1;
        this.$onFinish = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraRecorder$takePhoto$1(this.this$0, this.$takePhotoActual, this.$onFinish, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0070 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            java.lang.String r2 = "NowCameraRecorder"
            r6 = 3
            r5 = 1
            r4 = 2
            if (r0 == 0) goto L27
            if (r0 == r5) goto L63
            if (r0 == r4) goto L71
            if (r0 != r6) goto L96
            kotlin.ResultKt.throwOnFailure(r8)
        L16:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
        L18:
            kotlin.jvm.functions.Function1<X.0vwi, kotlin.Unit> r1 = r7.$onFinish
            if (r1 == 0) goto L24
            X.0vwi r0 = new X.0vwi
            r0.<init>(r8)
            r1.invoke(r0)
        L24:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder r0 = r7.this$0
            com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing r1 = r0.LJIIIZ()
            com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing r0 = com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing.Rear
            if (r1 != r0) goto L8b
            com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder r0 = r7.this$0
            com.bytedance.alligator.tools.now.camera.recorder.NowCameraFlashMode r1 = r0.LJIIJ()
            com.bytedance.alligator.tools.now.camera.recorder.NowCameraFlashMode r0 = com.bytedance.alligator.tools.now.camera.recorder.NowCameraFlashMode.On
            if (r1 != r0) goto L8b
            java.lang.String r0 = "switchFlashMode on"
            X.C1771850w6G.LJI(r2, r0)
            com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder r0 = r7.this$0
            com.bytedance.creativex.litecam.camera.LiteCamVECameraController r0 = r0.LJIIL()
            r0.LJIJJLI(r4)
            com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder r0 = r7.this$0
            X.0w3O r0 = r0.LJIIL
            if (r0 != 0) goto L58
            java.lang.String r0 = "initConfig"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L58:
            long r0 = r0.LJI
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
            if (r0 != r3) goto L66
            return r3
        L63:
            kotlin.ResultKt.throwOnFailure(r8)
        L66:
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super android.graphics.Bitmap>, java.lang.Object> r0 = r7.$takePhotoActual
            r7.label = r4
            java.lang.Object r8 = r0.invoke(r7)
            if (r8 != r3) goto L74
            return r3
        L71:
            kotlin.ResultKt.throwOnFailure(r8)
        L74:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            java.lang.String r0 = "switchFlashMode off"
            X.C1771850w6G.LJI(r2, r0)
            com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder r0 = r7.this$0
            com.bytedance.creativex.litecam.camera.LiteCamVECameraController r1 = r0.LJIIL()
            com.bytedance.alligator.tools.now.camera.recorder.NowCameraFlashMode r0 = com.bytedance.alligator.tools.now.camera.recorder.NowCameraFlashMode.On
            int r0 = X.C1769660w2j.LIZIZ(r0)
            r1.LJIJJLI(r0)
            goto L18
        L8b:
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super android.graphics.Bitmap>, java.lang.Object> r0 = r7.$takePhotoActual
            r7.label = r6
            java.lang.Object r8 = r0.invoke(r7)
            if (r8 != r3) goto L16
            return r3
        L96:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder$takePhoto$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
