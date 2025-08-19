package com.bytedance.android.ec.core.imagex;

import X.C1886280z4p;
import X.C280700Asb;
import X.C621970OKy;
import X.C621980OKz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ec.core.imagex.ECImageTrackHandler$onReport$1", f = "ECImageTrackHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ECImageTrackHandler$onReport$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $finalSetImageTime;
    public final /* synthetic */ C621970OKy $frescoTraceData;
    public final /* synthetic */ C1886280z4p $imageCallerContext;
    public final /* synthetic */ int $imageFrom;
    public final /* synthetic */ ImageRequest $imageRequest;
    public final /* synthetic */ long $requestEndTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECImageTrackHandler$onReport$1(C621970OKy c621970OKy, int i, long j, long j2, ImageRequest imageRequest, C1886280z4p c1886280z4p, Continuation<? super ECImageTrackHandler$onReport$1> continuation) {
        super(1, continuation);
        this.$frescoTraceData = c621970OKy;
        this.$imageFrom = i;
        this.$requestEndTime = j;
        this.$finalSetImageTime = j2;
        this.$imageRequest = imageRequest;
        this.$imageCallerContext = c1886280z4p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ECImageTrackHandler$onReport$1(this.$frescoTraceData, this.$imageFrom, this.$requestEndTime, this.$finalSetImageTime, this.$imageRequest, this.$imageCallerContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        long jMax;
        double d;
        double dOptDouble;
        JSONObject jSONObjectLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            JSONObject jSONObject = this.$frescoTraceData.LIZ;
            if (jSONObject != null) {
                jSONObject.put("image_from", this.$imageFrom);
            }
            C621980OKz c621980OKz = C621980OKz.LIZ;
            C621970OKy c621970OKy = this.$frescoTraceData;
            long j = this.$requestEndTime;
            long j2 = this.$finalSetImageTime;
            ALambdaS487S0200000_14 aLambdaS487S0200000_14 = new ALambdaS487S0200000_14(this.$imageRequest, this.$imageCallerContext, 0);
            c621980OKz.getClass();
            long jOptLong = -1;
            if (j2 < 0 || j < 0) {
                jMax = -1;
            } else {
                try {
                    jMax = Math.max(-1L, j2 - j);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.eci6", "trrimsedu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            JSONObject jSONObject2 = c621970OKy.LIZIZ;
            if (jSONObject2 != null) {
                jOptLong = jSONObject2.optLong("ec_biz_duration", -1L);
            }
            if (jMax >= 0) {
                d = jMax;
            } else {
                d = -1.0d;
            }
            if (jOptLong >= 0) {
                dOptDouble = jOptLong;
            } else {
                JSONObject jSONObject3 = c621970OKy.LIZIZ;
                dOptDouble = 0.0d;
                if (jSONObject3 != null) {
                    dOptDouble = jSONObject3.optDouble("ec_local_duration", 0.0d);
                }
            }
            double d2 = d + dOptDouble;
            JSONObject jSONObject4 = c621970OKy.LIZIZ;
            if (jSONObject4 != null) {
                jSONObjectLIZ = C280700Asb.LIZ(jSONObject4);
                jSONObjectLIZ.put("ec_image_set_duration", jMax);
                jSONObjectLIZ.put("ec_biz_image_set_duration", d2);
            } else {
                jSONObjectLIZ = null;
            }
            aLambdaS487S0200000_14.invoke(new C621970OKy(c621970OKy.LIZ, jSONObjectLIZ, c621970OKy.LIZJ));
            Result.m1866constructorimpl(Unit.INSTANCE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
