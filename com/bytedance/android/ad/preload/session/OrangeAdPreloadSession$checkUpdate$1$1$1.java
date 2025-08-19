package com.bytedance.android.ad.preload.session;

import X.AbstractC542220L8f;
import X.C1561320qch;
import X.C1561400qcp;
import X.C1569840qqR;
import X.InterfaceC1561150qcQ;
import android.graphics.Bitmap;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.gecko.GeckoXNetImpl;
import java.io.File;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ad.preload.session.OrangeAdPreloadSession$checkUpdate$1$1$1", f = "OrangeAdPreloadSession.kt", i = {}, l = {67, 69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class OrangeAdPreloadSession$checkUpdate$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Serializable>, Object> {
    public final /* synthetic */ C1561400qcp $preloadItem;
    public int label;
    public final /* synthetic */ OrangeAdPreloadSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrangeAdPreloadSession$checkUpdate$1$1$1(C1561400qcp c1561400qcp, OrangeAdPreloadSession orangeAdPreloadSession, Continuation<? super OrangeAdPreloadSession$checkUpdate$1$1$1> continuation) {
        super(2, continuation);
        this.$preloadItem = c1561400qcp;
        this.this$0 = orangeAdPreloadSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrangeAdPreloadSession$checkUpdate$1$1$1(this.$preloadItem, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Serializable> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZIZ;
        GeckoXNetImpl geckoXNetImplLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C1561400qcp c1561400qcp = this.$preloadItem;
            if (c1561400qcp == null) {
                strLIZIZ = null;
            } else {
                strLIZIZ = c1561400qcp.LIZIZ();
            }
            if (Intrinsics.areEqual(strLIZIZ, "json")) {
                OrangeAdPreloadSession orangeAdPreloadSession = this.this$0;
                C1561400qcp c1561400qcp2 = this.$preloadItem;
                this.label = 1;
                orangeAdPreloadSession.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                if (c1561400qcp2 != null && c1561400qcp2.LIZJ() != null) {
                    InterfaceC1561150qcQ interfaceC1561150qcQ = orangeAdPreloadSession.c.LJ;
                    if (interfaceC1561150qcQ == null) {
                        geckoXNetImplLIZ = null;
                    } else {
                        geckoXNetImplLIZ = interfaceC1561150qcQ.LIZ();
                    }
                    byte[] bArrLIZ = C1561320qch.LIZ(geckoXNetImplLIZ, c1561400qcp2);
                    if (bArrLIZ != null) {
                        C1569840qqR.LJIIJ(orangeAdPreloadSession.h, null, Boxing.boxBoolean(true), null, null, 13);
                        Result.m1866constructorimpl(bArrLIZ);
                        cancellableContinuationImpl.resumeWith(bArrLIZ);
                    } else {
                        C1569840qqR.LJIIJ(orangeAdPreloadSession.h, null, null, Boxing.boxBoolean(true), null, 11);
                        Result.m1866constructorimpl(null);
                        cancellableContinuationImpl.resumeWith(null);
                    }
                } else {
                    Result.m1866constructorimpl(null);
                    cancellableContinuationImpl.resumeWith(null);
                }
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                OrangeAdPreloadSession orangeAdPreloadSession2 = this.this$0;
                C1561400qcp c1561400qcp3 = this.$preloadItem;
                this.label = 2;
                orangeAdPreloadSession2.getClass();
                final CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                if (c1561400qcp3 != null && c1561400qcp3.LIZJ() != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c1561400qcp3.LIZJ());
                    lightenImageRequestBuilderLoad.callerId("preload");
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.0K4f
                        @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                        public final void onCompleted(File file) {
                            CancellableContinuation<File> cancellableContinuation = cancellableContinuationImpl2;
                            Result.m1866constructorimpl(file);
                            cancellableContinuation.resumeWith(file);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                        public final void onFailed(Throwable th) {
                            CancellableContinuation<File> cancellableContinuation = cancellableContinuationImpl2;
                            Result.m1866constructorimpl(null);
                            cancellableContinuation.resumeWith(null);
                        }
                    });
                } else {
                    Result.m1866constructorimpl(null);
                    cancellableContinuationImpl2.resumeWith(null);
                }
                obj = cancellableContinuationImpl2.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return obj;
    }
}
