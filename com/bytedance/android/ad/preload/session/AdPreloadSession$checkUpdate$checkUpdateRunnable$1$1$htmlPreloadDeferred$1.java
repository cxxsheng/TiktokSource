package com.bytedance.android.ad.preload.session;

import X.C1555400qT9;
import X.C1561240qcZ;
import X.InterfaceC1561150qcQ;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.net.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.gecko.GeckoXNetImpl;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ad.preload.session.AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$htmlPreloadDeferred$1", f = "AdPreloadSession.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$htmlPreloadDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UpdatePackage>, Object> {
    public int label;
    public final /* synthetic */ AdPreloadSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$htmlPreloadDeferred$1(AdPreloadSession adPreloadSession, Continuation<? super AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$htmlPreloadDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = adPreloadSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$htmlPreloadDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UpdatePackage> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GeckoXNetImpl geckoXNetImplLIZ;
        boolean z;
        Uri uri;
        String lastPathSegment;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z2 = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            AdPreloadSession adPreloadSession = this.this$0;
            String str = adPreloadSession.b.LIZ.LJIIJJI;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            InterfaceC1561150qcQ interfaceC1561150qcQLIZIZ = adPreloadSession.LIZIZ();
            if (interfaceC1561150qcQLIZIZ == null) {
                geckoXNetImplLIZ = null;
            } else {
                geckoXNetImplLIZ = interfaceC1561150qcQLIZIZ.LIZ();
            }
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && (lastPathSegment = (uri = Uri.parse(str)).getLastPathSegment()) != null) {
                String host = uri.getHost();
                if (host == null || !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "chengzijianzhan", false, 2, (Object) null)) {
                    z2 = false;
                }
                if (z2 && geckoXNetImplLIZ != null) {
                    try {
                        Response responseDoGet = geckoXNetImplLIZ.doGet(str);
                        if (responseDoGet.code == 200) {
                            String str2 = responseDoGet.body;
                            Intrinsics.checkNotNullExpressionValue(str2, "response.body");
                            C1555400qT9.LIZJ.put(lastPathSegment, str2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.pre1.ses.AdPreloadSession$Companion", "preloadHtml", "java/lang/Exception", ProfileManager.VERSION);
                        C1561240qcZ.LIZ("Gecko", Intrinsics.stringPlus("preloadHtml getHtml error:", e.getMessage()));
                    }
                }
            }
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
