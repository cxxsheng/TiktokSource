package com.bytedance.android.ad.preload.session;

import X.AbstractC542220L8f;
import X.C1561320qch;
import X.C1561400qcp;
import X.C1569840qqR;
import X.InterfaceC1561150qcQ;
import android.graphics.Bitmap;
import com.bytedance.android.ad.preload.session.AdPreloadSession;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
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

@DebugMetadata(c = "com.bytedance.android.ad.preload.session.AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$downloadImageDeferList$2$1", f = "AdPreloadSession.kt", i = {}, l = {110, 112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$downloadImageDeferList$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Serializable>, Object> {
    public final /* synthetic */ C1561400qcp $preloadItem;
    public int label;
    public final /* synthetic */ AdPreloadSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$downloadImageDeferList$2$1(C1561400qcp c1561400qcp, AdPreloadSession adPreloadSession, Continuation<? super AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$downloadImageDeferList$2$1> continuation) {
        super(2, continuation);
        this.$preloadItem = c1561400qcp;
        this.this$0 = adPreloadSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$downloadImageDeferList$2$1(this.$preloadItem, this.this$0, continuation);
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
                AdPreloadSession adPreloadSession = this.this$0;
                C1561400qcp c1561400qcp2 = this.$preloadItem;
                this.label = 1;
                adPreloadSession.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                if (c1561400qcp2 != null && c1561400qcp2.LIZJ() != null) {
                    InterfaceC1561150qcQ interfaceC1561150qcQLIZIZ = adPreloadSession.LIZIZ();
                    if (interfaceC1561150qcQLIZIZ == null) {
                        geckoXNetImplLIZ = null;
                    } else {
                        geckoXNetImplLIZ = interfaceC1561150qcQLIZIZ.LIZ();
                    }
                    byte[] bArrLIZ = C1561320qch.LIZ(geckoXNetImplLIZ, c1561400qcp2);
                    if (bArrLIZ != null) {
                        C1569840qqR.LJIIJ(adPreloadSession.h, null, Boxing.boxBoolean(true), null, null, 13);
                        Result.m1866constructorimpl(bArrLIZ);
                        cancellableContinuationImpl.resumeWith(bArrLIZ);
                    } else {
                        C1569840qqR.LJIIJ(adPreloadSession.h, null, null, Boxing.boxBoolean(true), null, 11);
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
                final AdPreloadSession adPreloadSession2 = this.this$0;
                final C1561400qcp c1561400qcp3 = this.$preloadItem;
                this.label = 2;
                adPreloadSession2.getClass();
                final CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                if (c1561400qcp3 != null && c1561400qcp3.LIZJ() != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c1561400qcp3.LIZJ());
                    lightenImageRequestBuilderLoad.callerId("preload");
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.0qqQ
                        @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                        public final void onFailed(Throwable th) {
                            C1569840qqR.LJIIJ(adPreloadSession2.h, null, null, Boolean.TRUE, null, 11);
                            CancellableContinuation<File> cancellableContinuation = cancellableContinuationImpl2;
                            Result.m1866constructorimpl(null);
                            cancellableContinuation.resumeWith(null);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                        public final void onCompleted(File file) {
                            String absolutePath;
                            AdPreloadSession adPreloadSession3 = adPreloadSession2;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("downloadImage(");
                            sb.append(c1561400qcp3.LIZJ());
                            sb.append(").onComplete(");
                            if (file == null) {
                                absolutePath = null;
                            } else {
                                absolutePath = file.getAbsolutePath();
                            }
                            sb.append((Object) absolutePath);
                            sb.append(')');
                            adPreloadSession3.LIZJ(StringBuilderCache.release(sb));
                            C1569840qqR.LJIIJ(adPreloadSession2.h, null, Boolean.TRUE, null, null, 13);
                            CancellableContinuation<File> cancellableContinuation = cancellableContinuationImpl2;
                            Result.m1866constructorimpl(file);
                            cancellableContinuation.resumeWith(file);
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
