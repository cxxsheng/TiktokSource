package com.bytedance.alligator.tools.now.camera.recorder;

import X.C1762200vqh;
import X.C1771850w6G;
import X.C777830UWk;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VERecorder;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder$takePhoto$takePhotoActual$1", f = "NowCameraRecorder.kt", i = {}, l = {573}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NowCameraRecorder$takePhoto$takePhotoActual$1 extends SuspendLambda implements Function1<Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ C777830UWk $shootConfig;
    public int label;
    public final /* synthetic */ NowCameraRecorder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraRecorder$takePhoto$takePhotoActual$1(C777830UWk c777830UWk, NowCameraRecorder nowCameraRecorder, Continuation<? super NowCameraRecorder$takePhoto$takePhotoActual$1> continuation) {
        super(1, continuation);
        this.$shootConfig = c777830UWk;
        this.this$0 = nowCameraRecorder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new NowCameraRecorder$takePhoto$takePhotoActual$1(this.$shootConfig, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("takePhoto shotScreen config=");
                sb.append(this.$shootConfig);
                C1771850w6G.LJI("NowCameraRecorder", StringBuilderCache.release(sb));
                VERecorder vERecorder = this.this$0.LJFF;
                if (vERecorder == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veRecorder");
                    vERecorder = null;
                }
                C777830UWk c777830UWk = this.$shootConfig;
                this.label = 1;
                obj = C1762200vqh.LIZ(vERecorder, c777830UWk, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (Bitmap) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.rec1.NowCameraRecorder$takePhoto$takePhotoActual$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            if (!(e instanceof CancellationException)) {
                C1771850w6G.LIZLLL("NowCameraRecorder", "takePhoto error", e);
                return null;
            }
            throw e;
        }
    }
}
