package com.bytedance.android.anniex.detect;

import X.C1222890hoq;
import X.C547700LTh;
import X.InterfaceC547680LTf;
import android.graphics.Bitmap;
import com.bytedance.android.anniex.ability.service.AnnieXPitayaProvider;
import com.bytedance.android.anniex.base.service.AnnieXServiceCenter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.AnnieXBlankDetectorManager$getBlankDetections$1", f = "AnnieXBlankDetectorManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AnnieXBlankDetectorManager$getBlankDetections$1 extends SuspendLambda implements Function3<Bitmap, InterfaceC547680LTf, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public AnnieXBlankDetectorManager$getBlankDetections$1(Continuation<? super AnnieXBlankDetectorManager$getBlankDetections$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Bitmap bitmap, InterfaceC547680LTf interfaceC547680LTf, Continuation<? super Unit> continuation) {
        AnnieXBlankDetectorManager$getBlankDetections$1 annieXBlankDetectorManager$getBlankDetections$1 = new AnnieXBlankDetectorManager$getBlankDetections$1(continuation);
        annieXBlankDetectorManager$getBlankDetections$1.L$0 = bitmap;
        annieXBlankDetectorManager$getBlankDetections$1.L$1 = interfaceC547680LTf;
        return annieXBlankDetectorManager$getBlankDetections$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = (Bitmap) this.L$0;
            InterfaceC547680LTf interfaceC547680LTf = (InterfaceC547680LTf) this.L$1;
            AnnieXServiceCenter.LIZ.getClass();
            AnnieXPitayaProvider annieXPitayaProvider = (AnnieXPitayaProvider) AnnieXServiceCenter.LIZLLL(AnnieXPitayaProvider.class, "default_bid");
            if (annieXPitayaProvider != null) {
                annieXPitayaProvider.LIZIZ(bitmap, new C1222890hoq(), new JSONObject(), new C547700LTh(interfaceC547680LTf));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
