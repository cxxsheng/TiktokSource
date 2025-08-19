package com.bytedance.alligator.tools.now.camera.recorder;

import X.C1762200vqh;
import X.C1765930vwi;
import X.C1771850w6G;
import X.C777830UWk;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder$shotScreen$1", f = "NowCameraRecorder.kt", i = {}, l = {601}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NowCameraRecorder$shotScreen$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C1765930vwi, Unit> $onFinish;
    public final /* synthetic */ C777830UWk $shootConfig;
    public int label;
    public final /* synthetic */ NowCameraRecorder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NowCameraRecorder$shotScreen$1(NowCameraRecorder nowCameraRecorder, C777830UWk c777830UWk, Function1<? super C1765930vwi, Unit> function1, Continuation<? super NowCameraRecorder$shotScreen$1> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraRecorder;
        this.$shootConfig = c777830UWk;
        this.$onFinish = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraRecorder$shotScreen$1(this.this$0, this.$shootConfig, this.$onFinish, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Bitmap bitmap = null;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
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
            bitmap = (Bitmap) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.rec1.NowCameraRecorder$shotScreen$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            if (!(e instanceof CancellationException)) {
                C1771850w6G.LIZLLL("NowCameraRecorder", "shootScreen error", e);
            } else {
                throw e;
            }
        }
        Function1<C1765930vwi, Unit> function1 = this.$onFinish;
        if (function1 != null) {
            function1.invoke(new C1765930vwi(bitmap));
        }
        return Unit.INSTANCE;
    }
}
