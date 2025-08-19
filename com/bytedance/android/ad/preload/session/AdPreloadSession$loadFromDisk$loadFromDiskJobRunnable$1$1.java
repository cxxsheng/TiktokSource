package com.bytedance.android.ad.preload.session;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ad.preload.session.AdPreloadSession$loadFromDisk$loadFromDiskJobRunnable$1$1", f = "AdPreloadSession.kt", i = {1, 1, 2, 3, 3, 4, 5}, l = {CameraPositionSearchWaitTime.DEFAULT, 215, 234, 263, 267, 281}, m = "invokeSuspend", n = {"configService", "checker", "configService", "configService", "preloadManifest", "preloadManifest", "preloadManifest"}, s = {"L$0", "L$2", "L$0", "L$0", "L$1", "L$0", "L$0"})
/* loaded from: classes26.dex */
public final class AdPreloadSession$loadFromDisk$loadFromDiskJobRunnable$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ AdPreloadSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPreloadSession$loadFromDisk$loadFromDiskJobRunnable$1$1(AdPreloadSession adPreloadSession, Continuation<? super AdPreloadSession$loadFromDisk$loadFromDiskJobRunnable$1$1> continuation) {
        super(2, continuation);
        this.this$0 = adPreloadSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdPreloadSession$loadFromDisk$loadFromDiskJobRunnable$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021d A[PHI: r6 r8 r9
      0x021d: PHI (r6v5 java.lang.String) = (r6v11 java.lang.String), (r6v16 java.lang.String) binds: [B:73:0x01df, B:55:0x018d] A[DONT_GENERATE, DONT_INLINE]
      0x021d: PHI (r8v2 com.bytedance.android.ad.preload.session.AdPreloadSession) = 
      (r8v3 com.bytedance.android.ad.preload.session.AdPreloadSession)
      (r8v4 com.bytedance.android.ad.preload.session.AdPreloadSession)
     binds: [B:73:0x01df, B:55:0x018d] A[DONT_GENERATE, DONT_INLINE]
      0x021d: PHI (r9v6 X.0qcQ) = (r9v7 X.0qcQ), (r9v11 X.0qcQ) binds: [B:73:0x01df, B:55:0x018d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ff -> B:27:0x00a4). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1078
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.preload.session.AdPreloadSession$loadFromDisk$loadFromDiskJobRunnable$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
