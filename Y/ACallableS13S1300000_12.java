package Y;

import X.C0GU1;
import X.C0KF8;
import X.C0KTR;
import X.C0KTW;
import X.C0KV1;
import X.C0KV9;
import X.C0KVJ;
import X.C0KYS;
import X.C1740710vI2;
import X.C2239721Ced;
import X.C413780G4f;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequest;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic.PictureMockViewModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ACallableS13S1300000_12 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static final Object call$1(ACallableS13S1300000_12 aCallableS13S1300000_12) {
        ((C0KF8) aCallableS13S1300000_12.l1).LIZIZ((Activity) aCallableS13S1300000_12.l2, false, aCallableS13S1300000_12.s0, new ALambdaS843S0100000_12((Context) aCallableS13S1300000_12.l3, 149));
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS13S1300000_12 aCallableS13S1300000_12) {
        IHostNetworkDepend iHostNetworkDependLJFF;
        PrefetchRequest prefetchRequest = (PrefetchRequest) aCallableS13S1300000_12.l1;
        String str = aCallableS13S1300000_12.s0;
        Map map = (Map) aCallableS13S1300000_12.l2;
        boolean z = prefetchRequest.LJFF;
        boolean z2 = prefetchRequest.LJIIIIZZ;
        final C0KTR c0ktr = (C0KTR) aCallableS13S1300000_12.l3;
        if (C0KVJ.LIZLLL() != null) {
            iHostNetworkDependLJFF = C0KVJ.LIZLLL();
            Intrinsics.checkNotNull(iHostNetworkDependLJFF);
        } else if (z) {
            iHostNetworkDependLJFF = C0KVJ.LIZJ();
        } else {
            iHostNetworkDependLJFF = C0KVJ.LJFF();
        }
        C0KTW c0ktw = new C0KTW() { // from class: X.0KTQ
            @Override // X.C0KTW
            public final void LIZ(C0KTM c0ktm) throws Throwable {
                BufferedInputStream bufferedInputStream;
                C0KTR c0ktr2;
                Exception exc;
                InputStream inputStreamLJ = c0ktm.LJ();
                int i = c0ktm.LIZIZ.element;
                if (inputStreamLJ == null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 0);
                    jSONObject.put("message", "body failed");
                    c0ktr.onRequestFailed(new Exception(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                    return;
                }
                LinkedHashMap<String, String> linkedHashMap = c0ktm.LIZ;
                BufferedInputStream bufferedInputStream2 = null;
                try {
                    try {
                        HybridLogger.INSTANCE.i("XPrefetch", "connect start stream", null, null);
                        bufferedInputStream = new BufferedInputStream(inputStreamLJ);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                }
                try {
                    byte[] bArr = new byte[IConditionCallKt.annieXStreamPrefetchChunkSize()];
                    while (true) {
                        int i2 = bufferedInputStream.read(bArr);
                        if (i2 != -1) {
                            C0KTR c0ktr3 = c0ktr;
                            INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
                            httpResponse.LIZ = ArraysKt___ArraysJvmKt.copyOfRange(bArr, 0, i2);
                            httpResponse.setHeaderMap(linkedHashMap);
                            httpResponse.setStatusCode(i);
                            c0ktr3.LIZ(httpResponse);
                        } else {
                            try {
                                HybridLogger.INSTANCE.i("XPrefetch", "connect finally close", null, null);
                                c0ktm.LIZ();
                                bufferedInputStream.close();
                                C0KTR c0ktr4 = c0ktr;
                                INetworkExecutor.HttpResponse httpResponse2 = new INetworkExecutor.HttpResponse();
                                httpResponse2.setHeaderMap(linkedHashMap);
                                httpResponse2.setStatusCode(i);
                                c0ktr4.onRequestSucceed(httpResponse2);
                                return;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ie.bul.pre19.PrefetchRequest$performStreamRequest$responseCallback$1", "handleConnection", "java/io/IOException", ProfileManager.VERSION);
                                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("connect finally exp e:");
                                sb.append(e2.getMessage());
                                hybridLogger.i("XPrefetch", StringBuilderCache.release(sb), null, null);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                c0ktr2 = c0ktr;
                                exc = new Exception(e2.getMessage());
                                c0ktr2.onRequestFailed(exc);
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    bufferedInputStream2 = bufferedInputStream;
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.pre19.PrefetchRequest$performStreamRequest$responseCallback$1", "handleConnection", "java/lang/Exception", ProfileManager.VERSION);
                    HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("connect performStreamRequest error reason: ");
                    sb2.append(e.getMessage());
                    hybridLogger2.i("XPrefetch", StringBuilderCache.release(sb2), null, null);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 0);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "unknown error";
                    }
                    jSONObject2.put("message", message);
                    c0ktr.onRequestFailed(new Exception(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
                    try {
                        hybridLogger2.i("XPrefetch", "connect finally close", null, null);
                        c0ktm.LIZ();
                        if (bufferedInputStream2 != null) {
                            bufferedInputStream2.close();
                        }
                        C0KTR c0ktr5 = c0ktr;
                        INetworkExecutor.HttpResponse httpResponse3 = new INetworkExecutor.HttpResponse();
                        httpResponse3.setHeaderMap(linkedHashMap);
                        httpResponse3.setStatusCode(i);
                        c0ktr5.onRequestSucceed(httpResponse3);
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.ie.bul.pre19.PrefetchRequest$performStreamRequest$responseCallback$1", "handleConnection", "java/io/IOException", ProfileManager.VERSION);
                        HybridLogger.INSTANCE.i("XPrefetch", "connect finally exp e:" + e4.getMessage(), null, null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        c0ktr2 = c0ktr;
                        exc = new Exception(e4.getMessage());
                        c0ktr2.onRequestFailed(exc);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        HybridLogger.INSTANCE.i("XPrefetch", "connect finally close", null, null);
                        c0ktm.LIZ();
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        C0KTR c0ktr6 = c0ktr;
                        INetworkExecutor.HttpResponse httpResponse4 = new INetworkExecutor.HttpResponse();
                        httpResponse4.setHeaderMap(linkedHashMap);
                        httpResponse4.setStatusCode(i);
                        c0ktr6.onRequestSucceed(httpResponse4);
                        throw th;
                    } catch (IOException e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.ie.bul.pre19.PrefetchRequest$performStreamRequest$responseCallback$1", "handleConnection", "java/io/IOException", ProfileManager.VERSION);
                        HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("connect finally exp e:");
                        sb3.append(e5.getMessage());
                        hybridLogger3.i("XPrefetch", StringBuilderCache.release(sb3), null, null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        c0ktr.onRequestFailed(new Exception(e5.getMessage()));
                        throw th;
                    }
                }
            }
        };
        String str2 = prefetchRequest.LIZIZ;
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str2.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, FetchV3Method.METHOD_GET)) {
            C0KYS.LIZLLL(C0KYS.LIZ, str, new LinkedHashMap(map), c0ktw, iHostNetworkDependLJFF, z, z2);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS13S1300000_12 aCallableS13S1300000_12) throws InterruptedException {
        C0GU1 c0gu1LIZIZ;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (((StoryServiceImpl) aCallableS13S1300000_12.l1).LJFF == null) {
            StoryServiceImpl storyServiceImpl = (StoryServiceImpl) aCallableS13S1300000_12.l1;
            if (StoryOptimizeSwitch.LJII()) {
                c0gu1LIZIZ = EffectPlatformExtension.LIZLLL();
            } else {
                c0gu1LIZIZ = EffectPlatformExtension.LIZIZ((Context) aCallableS13S1300000_12.l2, true, null);
            }
            storyServiceImpl.LJFF = c0gu1LIZIZ;
        }
        C0GU1 c0gu1 = (C0GU1) aCallableS13S1300000_12.l3;
        if (c0gu1 == null) {
            c0gu1 = ((StoryServiceImpl) aCallableS13S1300000_12.l1).LJFF;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (c0gu1 != null) {
            final StoryServiceImpl storyServiceImpl2 = (StoryServiceImpl) aCallableS13S1300000_12.l1;
            String str = storyServiceImpl2.LJ;
            final String str2 = aCallableS13S1300000_12.s0;
            C413780G4f.LJFF(new IFetchEffectChannelListener() { // from class: X.0L9L
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult exceptionResult) {
                    countDownLatch.countDown();
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    final EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                    Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
                    AVEditOptUtil$Companion$avEditOptimizer$2$1 aVEditOptUtil$Companion$avEditOptimizer$2$1LIZ = C0L9S.LIZ();
                    final StoryServiceImpl storyServiceImpl3 = storyServiceImpl2;
                    final Ref.ObjectRef<String> objectRef2 = objectRef;
                    final CountDownLatch countDownLatch2 = countDownLatch;
                    final String str3 = str2;
                    aVEditOptUtil$Companion$avEditOptimizer$2$1LIZ.LIZLLL(new Runnable() { // from class: X.0L9K
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            List<Effect> allCategoryEffects;
                            C0L9D.LIZIZ("async handle handleEffectFetchListResponse");
                            EffectChannelResponse effectChannelResponse3 = effectChannelResponse2;
                            Object obj = null;
                            if (effectChannelResponse3 != null && (allCategoryEffects = effectChannelResponse3.getAllCategoryEffects()) != null) {
                                String str4 = str3;
                                Iterator<T> it = allCategoryEffects.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (Intrinsics.areEqual(((Effect) next).getEffectId(), str4)) {
                                        obj = next;
                                        break;
                                    }
                                }
                                final Effect effect = (Effect) obj;
                                if (effect != null && storyServiceImpl3.LJFF != null) {
                                    C0GU1 c0gu12 = storyServiceImpl3.LJFF;
                                    Intrinsics.checkNotNull(c0gu12);
                                    if (!c0gu12.LJIJJ(effect)) {
                                        C0GU1 c0gu13 = storyServiceImpl3.LJFF;
                                        Intrinsics.checkNotNull(c0gu13);
                                        final Ref.ObjectRef<String> objectRef3 = objectRef2;
                                        final CountDownLatch countDownLatch3 = countDownLatch2;
                                        c0gu13.LJJJLZIJ(effect, new IFetchEffectListener() { // from class: X.0L9G
                                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                            public final void onStart(Effect effect2) {
                                                C0L9D.LIZ("onStart");
                                            }

                                            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
                                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                            public final void onSuccess(Effect effect2) {
                                                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(2, "stream-edit-new-style", "end");
                                                objectRef3.element = effect.getUnzipPath();
                                                countDownLatch3.countDown();
                                            }

                                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                            public final void onFail(Effect effect2, ExceptionResult e) {
                                                Intrinsics.checkNotNullParameter(e, "e");
                                                C0L9D.LIZ("download effect zip failed");
                                                countDownLatch3.countDown();
                                            }
                                        });
                                        return;
                                    }
                                    objectRef2.element = effect.getUnzipPath();
                                    countDownLatch2.countDown();
                                    return;
                                }
                            }
                            countDownLatch2.countDown();
                        }
                    });
                }
            }, c0gu1, str);
        }
        countDownLatch.await(20000L, TimeUnit.MILLISECONDS);
        return objectRef.element;
    }

    public static final Object call$2(ACallableS13S1300000_12 aCallableS13S1300000_12) {
        String strRelease;
        List<UrlModel> list = (List) aCallableS13S1300000_12.l1;
        String str = aCallableS13S1300000_12.s0;
        PictureMockViewModel pictureMockViewModel = (PictureMockViewModel) aCallableS13S1300000_12.l2;
        Function1 function1 = (Function1) aCallableS13S1300000_12.l3;
        for (UrlModel urlModel : list) {
            boolean z = !TextUtils.isEmpty(str);
            List<String> urlList = urlModel.getUrlList();
            if (urlList != null && (strRelease = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && (StringsKt__StringsJVMKt.startsWith$default(strRelease, "/storage/emulated", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strRelease, "/data/user", false, 2, null))) {
                if (z) {
                    String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1740710vI2.LIZJ()).getAbsolutePath();
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    C0KV1 c0kv1 = new C0KV1();
                    C0KV9 c0kv9 = new C0KV9();
                    c0kv9.LIZIZ = str;
                    c0kv9.LIZ = strRelease;
                    c0kv9.LJI = absolutePath;
                    c0kv9.LJII = strValueOf;
                    c0kv1.LIZ(c0kv9, AFLambdaS353S0000000_1.get$arr$(317));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(absolutePath);
                    sb.append('/');
                    sb.append(strValueOf);
                    strRelease = StringBuilderCache.release(sb);
                    pictureMockViewModel.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchDataByUrl finalPath ");
                    sb2.append(strRelease);
                    StringBuilderCache.release(sb2);
                } else {
                    pictureMockViewModel.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fetchDataByUrl no skey finalPath ");
                    sb3.append(strRelease);
                    StringBuilderCache.release(sb3);
                }
                pictureMockViewModel.getClass();
                ((ArrayList) pictureMockViewModel.b).add(PictureMockViewModel.al1(urlModel, strRelease, str, "local"));
                function1.invoke(pictureMockViewModel.b);
            } else {
                pictureMockViewModel.Zk1(urlModel, str, z, "", new ALambdaS485S0200000_12(pictureMockViewModel, (PictureMockViewModel) function1, (Function1<? super List<C2239721Ced>, Unit>) 129));
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS13S1300000_12(Object obj, String str, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
        this.l3 = obj3;
    }
}
