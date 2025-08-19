package X;

import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.repository.PadMLVideoChannelFeedRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.Job;

/* renamed from: X.1B0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202111B0k implements InterfaceC934050aIy<C1701930uHU, InterfaceC2202121B0l> {
    public final MLVideoChannelOutFlowRepository LIZ;
    public Job LIZIZ;

    @Override // X.InterfaceC934050aIy
    public final Class<InterfaceC2202121B0l> LIZ() {
        return InterfaceC2202121B0l.class;
    }

    public C2202111B0k(MLVideoChannelType mLVideoChannelType) {
        MLVideoChannelOutFlowRepository padMLVideoChannelOutFlowRepository;
        if (mLVideoChannelType == MLVideoChannelType.PAD_LONG_VIDEO_FEED_DRAWER_PAGE) {
            padMLVideoChannelOutFlowRepository = new PadMLVideoChannelFeedRepository(mLVideoChannelType);
        } else {
            padMLVideoChannelOutFlowRepository = new PadMLVideoChannelOutFlowRepository(mLVideoChannelType);
        }
        this.LIZ = padMLVideoChannelOutFlowRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C0M4N r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$1
            if (r0 == 0) goto L74
            r4 = r10
            com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$1 r4 = (com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r7 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 2
            r6 = 1
            r2 = 0
            if (r0 == 0) goto L35
            if (r0 == r6) goto L29
            if (r0 != r5) goto L7a
            kotlin.ResultKt.throwOnFailure(r7)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r9 = r4.L$1
            X.0M4N r9 = (X.C0M4N) r9
            java.lang.Object r1 = r4.L$0
            X.1B0k r1 = (X.C2202111B0k) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L62
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            X.1B3l r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshOptSetting.LIZ()
            java.lang.Boolean r1 = r0.LIZ()
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L61
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$2 r0 = new com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$2
            r0.<init>(r8, r2)
            r4.L$0 = r8
            r4.L$1 = r9
            r4.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r4)
            if (r0 != r3) goto L61
            return r3
        L61:
            r1 = r8
        L62:
            com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3 r0 = new com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$3
            r0.<init>(r1, r9, r2)
            r4.L$0 = r2
            r4.L$1 = r2
            r4.label = r5
            java.lang.Object r0 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r4)
            if (r0 != r3) goto L26
            return r3
        L74:
            com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$1 r4 = new com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$1
            r4.<init>(r8, r10)
            goto L12
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2202111B0k.LIZJ(X.0M4N, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC934050aIy
    public final Object LIZIZ(C0M4N c0m4n, Object obj, InterfaceC23656098p interfaceC23656098p, Continuation continuation) {
        if (interfaceC23656098p instanceof C1B38) {
            Object objLIZJ = LIZJ(c0m4n, continuation);
            if (objLIZJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            return objLIZJ;
        }
        return Unit.INSTANCE;
    }
}
