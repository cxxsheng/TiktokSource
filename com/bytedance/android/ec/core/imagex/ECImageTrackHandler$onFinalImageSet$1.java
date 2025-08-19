package com.bytedance.android.ec.core.imagex;

import X.C1886280z4p;
import X.C1886900z5p;
import X.C616090NzI;
import X.C621980OKz;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS19S0000100_14;
import kotlin.jvm.internal.ALambdaS29S0001000_14;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.android.ec.core.imagex.ECImageTrackHandler$onFinalImageSet$1", f = "ECImageTrackHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ECImageTrackHandler$onFinalImageSet$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $finalImageSetTime;
    public final /* synthetic */ Object $image;
    public final /* synthetic */ Object $imageCallerContext;
    public final /* synthetic */ ImageRequest $imageRequest;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECImageTrackHandler$onFinalImageSet$1(Object obj, Object obj2, ImageRequest imageRequest, long j, Continuation<? super ECImageTrackHandler$onFinalImageSet$1> continuation) {
        super(1, continuation);
        this.$imageCallerContext = obj;
        this.$image = obj2;
        this.$imageRequest = imageRequest;
        this.$finalImageSetTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ECImageTrackHandler$onFinalImageSet$1(this.$imageCallerContext, this.$image, this.$imageRequest, this.$finalImageSetTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1886280z4p c1886280z4pLIZIZ;
        int iLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.$imageCallerContext;
            if (obj2 instanceof C1886280z4p) {
                c1886280z4pLIZIZ = (C1886280z4p) obj2;
            } else {
                c1886280z4pLIZIZ = C621980OKz.LIZ.LIZIZ(this.$imageCallerContext);
            }
            if (c1886280z4pLIZIZ != null) {
                Object obj3 = this.$image;
                if (obj3 instanceof CloseableImage) {
                    ECImageTrackHandlerKt.LIZ(c1886280z4pLIZIZ, this.$imageRequest, new ALambdaS29S0001000_14(C1886900z5p.LIZ((CloseableImage) obj3), 0));
                }
                if (ECAppInfoService.INSTANCE.isLegou()) {
                    Object obj4 = this.$image;
                    if (obj4 instanceof CloseableImage) {
                        iLIZ = C1886900z5p.LIZ((CloseableImage) obj4);
                    } else {
                        iLIZ = -1;
                    }
                    AtomicBoolean atomicBoolean = C616090NzI.LIZ;
                    ImageRequest imageRequest = this.$imageRequest;
                    if (C616090NzI.LJIIJ && !C616090NzI.LIZJ.get()) {
                        ReentrantReadWriteLock reentrantReadWriteLock = C616090NzI.LJI;
                        reentrantReadWriteLock.readLock().lock();
                        if (imageRequest != null) {
                            try {
                                String string = imageRequest.getSourceUri().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                String str = c1886280z4pLIZIZ.LIZIZ;
                                if (str == null) {
                                    str = "";
                                }
                                if (!C616090NzI.LJIIIZ.contains(str)) {
                                    str = "ec_na_mall_other";
                                }
                                C616090NzI.LIZ(iLIZ, string, str);
                            } catch (Throwable th) {
                                C616090NzI.LJI.readLock().unlock();
                                throw th;
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                    }
                }
                ECImageTrackHandlerKt.LIZ(c1886280z4pLIZIZ, this.$imageRequest, new ALambdaS19S0000100_14(this.$finalImageSetTime, 0));
                C621980OKz c621980OKz = C621980OKz.LIZ;
                ImageRequest imageRequest2 = this.$imageRequest;
                c621980OKz.getClass();
                if (C621980OKz.LIZ(c1886280z4pLIZIZ, imageRequest2)) {
                    C621980OKz.LIZLLL(c1886280z4pLIZIZ, this.$imageRequest);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
