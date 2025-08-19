package Y;

import X.C1529640pnb;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.lynx.resource.DefaultLynxGenericResourceProvider;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestTemplateResourceProvider;
import com.bytedance.ies.bullet.service.base.PreDownloadConfig;
import com.bytedance.ies.bullet.service.base.PreLoadResult;
import com.bytedance.ies.bullet.service.base.PreloadConfig;
import com.bytedance.ies.bullet.service.base.PreloadResourceInfo;
import com.bytedance.ies.bullet.service.base.PreloadSourceType;
import com.bytedance.ies.bullet.service.base.PreloadStrategy;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.preload.PreLoadService;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class ACallableS30S0400000_31 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS30S0400000_31 aCallableS30S0400000_31) {
        boolean zDownloadCDN;
        Unit unit;
        PreLoadResult preLoadResult;
        PreLoadService preLoadService = (PreLoadService) aCallableS30S0400000_31.l0;
        Object obj = preLoadService.mLock;
        PreDownloadConfig preDownloadConfig = (PreDownloadConfig) aCallableS30S0400000_31.l1;
        List<PreloadResourceInfo> list = (List) aCallableS30S0400000_31.l2;
        Function2 function2 = (Function2) aCallableS30S0400000_31.l3;
        synchronized (obj) {
            if (preDownloadConfig.getLoaderType() == PreloadSourceType.GECKO) {
                zDownloadCDN = preLoadService.downloadGecko(preDownloadConfig, list);
            } else {
                zDownloadCDN = preLoadService.downloadCDN(preDownloadConfig, list);
            }
            if (function2 != null) {
                Boolean boolValueOf = Boolean.valueOf(zDownloadCDN);
                if (zDownloadCDN) {
                    preLoadResult = PreLoadResult.SUCCESS;
                } else {
                    preLoadResult = PreLoadResult.ERR_MISS_CONFIG;
                }
                function2.invoke(boolValueOf, preLoadResult);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
        }
        return unit;
    }

    public static final Object call$3(ACallableS30S0400000_31 aCallableS30S0400000_31) {
        Unit unit;
        PreLoadService preLoadService = (PreLoadService) aCallableS30S0400000_31.l0;
        Object obj = preLoadService.mLock;
        PreloadConfig preloadConfig = (PreloadConfig) aCallableS30S0400000_31.l1;
        PreloadStrategy preloadStrategy = (PreloadStrategy) aCallableS30S0400000_31.l2;
        Function2 function2 = (Function2) aCallableS30S0400000_31.l3;
        synchronized (obj) {
            preLoadService.preloadWithConfig(preloadConfig, preloadStrategy);
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, PreLoadResult.SUCCESS);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
        }
        return unit;
    }

    public static final Object call$0(ACallableS30S0400000_31 aCallableS30S0400000_31) {
        byte[] bArrProvideByteArray = ((ResourceInfo) aCallableS30S0400000_31.l0).provideByteArray();
        boolean z = false;
        if (bArrProvideByteArray != null && bArrProvideByteArray.length != 0) {
            z = true;
        }
        String strName = null;
        if (z) {
            LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aCallableS30S0400000_31.l1;
            if (lynxResourceCallback != null) {
                lynxResourceCallback.onResponse(LynxResourceResponse.onSuccess(bArrProvideByteArray));
            }
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            String str = ((DefaultLynxGenericResourceProvider) aCallableS30S0400000_31.l2).b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get ");
            LynxResourceRequest.LynxResourceType lynxResourceType = (LynxResourceRequest.LynxResourceType) aCallableS30S0400000_31.l3;
            if (lynxResourceType != null) {
                strName = lynxResourceType.name();
            }
            sb.append(strName);
            sb.append(" resource success");
            hybridLogger.i(str, StringBuilderCache.release(sb), null, null);
        } else {
            LynxResourceCallback lynxResourceCallback2 = (LynxResourceCallback) aCallableS30S0400000_31.l1;
            if (lynxResourceCallback2 != null) {
                LynxResourceResponse lynxResourceResponseOnFailed = LynxResourceResponse.onFailed(new Error("InputStream is null"));
                Intrinsics.checkNotNull(lynxResourceResponseOnFailed, "null cannot be cast to non-null type com.lynx.tasm.resourceprovider.LynxResourceResponse<kotlin.ByteArray>");
                lynxResourceCallback2.onResponse(lynxResourceResponseOnFailed);
            }
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            String str2 = ((DefaultLynxGenericResourceProvider) aCallableS30S0400000_31.l2).b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get ");
            LynxResourceRequest.LynxResourceType lynxResourceType2 = (LynxResourceRequest.LynxResourceType) aCallableS30S0400000_31.l3;
            if (lynxResourceType2 != null) {
                strName = lynxResourceType2.name();
            }
            sb2.append(strName);
            sb2.append(" resource failed: InputStream is null");
            hybridLogger2.e(str2, StringBuilderCache.release(sb2), null, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS30S0400000_31 r7) {
        /*
            java.lang.Object r0 = r7.l0
            com.bytedance.ies.bullet.lynx.resource.forest.ForestTemplateResourceProvider r0 = (com.bytedance.ies.bullet.lynx.resource.forest.ForestTemplateResourceProvider) r0
            java.lang.Object r1 = r7.l1
            X.0pnb r1 = (X.C1529640pnb) r1
            java.lang.Object r3 = r7.l2
            com.lynx.tasm.resourceprovider.LynxResourceCallback r3 = (com.lynx.tasm.resourceprovider.LynxResourceCallback) r3
            java.lang.Object r4 = r7.l3
            com.lynx.tasm.resourceprovider.LynxResourceRequest$LynxResourceType r4 = (com.lynx.tasm.resourceprovider.LynxResourceRequest.LynxResourceType) r4
            r5 = 0
            r0.getClass()     // Catch: java.lang.Throwable -> L7a
            X.0pnb r0 = X.C1526560pid.LJIIJJI(r1)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L32
            java.lang.Object r0 = r0.LJIJ()     // Catch: java.lang.Throwable -> L7a
            com.lynx.tasm.TemplateBundle r0 = (com.lynx.tasm.TemplateBundle) r0     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L32
            if (r3 == 0) goto L67
            com.lynx.tasm.resourceprovider.template.TemplateProviderResult r0 = com.lynx.tasm.resourceprovider.template.TemplateProviderResult.fromTemplateBundle(r0)     // Catch: java.lang.Throwable -> L7a
            com.lynx.tasm.resourceprovider.LynxResourceResponse r0 = com.lynx.tasm.resourceprovider.LynxResourceResponse.onSuccess(r0)     // Catch: java.lang.Throwable -> L7a
            r3.onResponse(r0)     // Catch: java.lang.Throwable -> L7a
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7a
            goto L76
        L32:
            byte[] r1 = r1.provideBytes()     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L3e
            int r0 = r1.length     // Catch: java.lang.Throwable -> L7a
            if (r0 <= 0) goto L3e
            if (r3 == 0) goto L67
            goto L69
        L3e:
            if (r3 == 0) goto L67
            java.lang.Error r2 = new java.lang.Error     // Catch: java.lang.Throwable -> L7a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7a
            if (r4 == 0) goto L65
            java.lang.String r0 = r4.name()     // Catch: java.lang.Throwable -> L7a
        L4c:
            r1.append(r0)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = " load error, bytes is empty"
            r1.append(r0)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7a
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L7a
            com.lynx.tasm.resourceprovider.LynxResourceResponse r0 = com.lynx.tasm.resourceprovider.LynxResourceResponse.onFailed(r2)     // Catch: java.lang.Throwable -> L7a
            r3.onResponse(r0)     // Catch: java.lang.Throwable -> L7a
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7a
            goto L76
        L65:
            r0 = r5
            goto L4c
        L67:
            r6 = r5
            goto L76
        L69:
            com.lynx.tasm.resourceprovider.template.TemplateProviderResult r0 = com.lynx.tasm.resourceprovider.template.TemplateProviderResult.fromBinary(r1)     // Catch: java.lang.Throwable -> L7a
            com.lynx.tasm.resourceprovider.LynxResourceResponse r0 = com.lynx.tasm.resourceprovider.LynxResourceResponse.onSuccess(r0)     // Catch: java.lang.Throwable -> L7a
            r3.onResponse(r0)     // Catch: java.lang.Throwable -> L7a
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7a
        L76:
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L7a
            goto L8d
        L7a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.bul.ly.res2.for2.ForestTemplateResourceProvider$fetchTemplate$2$2$resolveCb$1"
            java.lang.String r0 = "call-xLWZpok"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r6)
        L8d:
            java.lang.Object r4 = r7.l2
            com.lynx.tasm.resourceprovider.LynxResourceCallback r4 = (com.lynx.tasm.resourceprovider.LynxResourceCallback) r4
            java.lang.Object r0 = r7.l3
            com.lynx.tasm.resourceprovider.LynxResourceRequest$LynxResourceType r0 = (com.lynx.tasm.resourceprovider.LynxResourceRequest.LynxResourceType) r0
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r6)
            if (r3 == 0) goto Lc6
            if (r4 == 0) goto Lc6
            java.lang.Error r2 = new java.lang.Error
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r0 == 0) goto La9
            java.lang.String r5 = r0.name()
        La9:
            r1.append(r5)
            java.lang.String r0 = " load error, "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            com.lynx.tasm.resourceprovider.LynxResourceResponse r0 = com.lynx.tasm.resourceprovider.LynxResourceResponse.onFailed(r2)
            r4.onResponse(r0)
        Lc6:
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS30S0400000_31.call$1(Y.ACallableS30S0400000_31):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS30S0400000_31(Object obj, ForestTemplateResourceProvider forestTemplateResourceProvider, C1529640pnb<TemplateBundle> c1529640pnb, LynxResourceCallback<TemplateProviderResult> lynxResourceCallback, LynxResourceRequest.LynxResourceType lynxResourceType) {
        this.$t = lynxResourceType;
        this.l0 = obj;
        this.l1 = forestTemplateResourceProvider;
        this.l2 = c1529640pnb;
        this.l3 = lynxResourceCallback;
    }
}
