package X;

import X.C5643021u;
import X.C583890MoS;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MoS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583890MoS implements ECHybridNetworkTask.Callback {
    public final C583970Moa LIZ;
    public final /* synthetic */ DataEngineWrapper LIZIZ;

    public C583890MoS(final DataEngineWrapper dataEngineWrapper, C583970Moa c583970Moa) {
        this.LIZIZ = dataEngineWrapper;
        this.LIZ = c583970Moa;
        if (c583970Moa != null) {
            c583970Moa.LIZ(new InterfaceC583980Mob<HomePageDTO>() { // from class: X.0MoT
                @Override // X.InterfaceC583980Mob
                public final void onSuccess(Object obj, String apiKey) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    dataEngineWrapper.LJJIIZ(System.currentTimeMillis());
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ECHybridChunkedDataProcessor.Callback#onSuccess()@");
                    sb.append(hashCode());
                    sb.append(", start handle merged data");
                    ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
                    DataEngineWrapper dataEngineWrapper2 = dataEngineWrapper;
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ECHybridDataEngine eCHybridDataEngine = dataEngineWrapper2.LIZ;
                        if (eCHybridDataEngine != null) {
                            eCHybridDataEngine.LJII(new Gson().toJson(obj));
                        }
                        C588570Mw0 c588570Mw0 = C588570Mw0.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("put merged data to api cache, duration = ");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        ECMallLogUtil.LIZLLL(c588570Mw0, StringBuilderCache.release(sb2));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.dat44", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                @Override // X.InterfaceC583980Mob
                public final void LIZ(String apiKey, Throwable error, ECHybridNetworkVO eCHybridNetworkVO) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(error, "error");
                }

                @Override // X.InterfaceC583980Mob
                public final void LIZIZ(String apiKey, ECHybridNetworkVO eCHybridNetworkVO, String chunkedResult, HomePageDTO homePageDTO) {
                    final HomePageDTO homePageDTO2 = homePageDTO;
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(chunkedResult, "chunkedResult");
                    if (homePageDTO2 != null) {
                        Lazy lazy = ECMallLogUtil.LIZ;
                        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ECHybridChunkedDataProcessor.Callback#onChunkedResult()@");
                        sb.append(hashCode());
                        sb.append(", try to prefetch images");
                        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
                        final DataEngineWrapper dataEngineWrapper2 = dataEngineWrapper;
                        Runnable runnable = new Runnable() { // from class: X.0MoW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (((Boolean) dataEngineWrapper2.LJIIIZ.getValue()).booleanValue()) {
                                    dataEngineWrapper2.LJIILLIIL = true;
                                    dataEngineWrapper2.LJJIJL(homePageDTO2, true);
                                }
                            }
                        };
                        if (((Boolean) dataEngineWrapper2.LJIIJ.getValue()).booleanValue()) {
                            Intrinsics.checkNotNull(Schedulers.io().createWorker().LIZIZ(runnable));
                        } else {
                            runnable.run();
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
        C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        C583970Moa c583970Moa;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallPrefetchApiCallback#onSuccess()@");
        sb.append(hashCode());
        sb.append(", apiKey = ");
        sb.append(apiKey);
        sb.append(", isChunked = ");
        sb.append(requestVO.LJFF);
        ECMallLogUtil.LIZ(c588560Mvz, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(apiKey, "homepage") && requestVO.LJFF && (c583970Moa = this.LIZ) != null) {
            c583970Moa.LJFF(apiKey, requestVO);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZLLL(ECHybridNetworkVO requestVO, String apiKey, final String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz scene = C588560Mvz.LIZIZ;
        ALambdaS143S1200000_14 aLambdaS143S1200000_14 = new ALambdaS143S1200000_14(this, apiKey, requestVO, 18);
        Intrinsics.checkNotNullParameter(scene, "scene");
        ECMallLogUtil.LIZJ().LJFF(aLambdaS143S1200000_14);
        if (Intrinsics.areEqual(apiKey, "homepage")) {
            if (requestVO.LJFF) {
                C583970Moa c583970Moa = this.LIZ;
                if (c583970Moa != null) {
                    c583970Moa.LIZLLL(requestVO, apiKey, result);
                    return;
                }
                return;
            }
            this.LIZIZ.LJJIIZ(System.currentTimeMillis());
            this.LIZIZ.LJIILL = requestVO.LJIIIIZZ;
            ECMallLogUtil.LIZLLL(scene, "mall prefetch end");
            final DataEngineWrapper dataEngineWrapper = this.LIZIZ;
            Runnable runnable = new Runnable() { // from class: com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper$ECMallPrefetchApiCallback$onResult$prepareDataRunnable$1
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    IHybridHostABService hostAB;
                    Object value;
                    if (dataEngineWrapper.LJIILLIIL) {
                        return;
                    }
                    if (((Boolean) dataEngineWrapper.LJIIIIZZ.getValue()).booleanValue()) {
                        C5643021u.LIZIZ(new ALambdaS190S1100000_14(dataEngineWrapper, result, 28));
                    }
                    if (((Boolean) dataEngineWrapper.LJIIIZ.getValue()).booleanValue()) {
                        Integer num = 0;
                        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_preload_config_thread_opt", num)) != 0) {
                            num = value;
                        }
                        if (num.intValue() == 3) {
                            ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                            final C583890MoS c583890MoS = this;
                            final String str = result;
                            iOExecutor.execute(new Runnable() { // from class: X.0MoX
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C583890MoS c583890MoS2 = c583890MoS;
                                    String str2 = str;
                                    c583890MoS2.getClass();
                                    C5643021u.LIZIZ(new ALambdaS190S1100000_14(c583890MoS2.LIZIZ, str2, 27));
                                }
                            });
                            return;
                        }
                        C583890MoS c583890MoS2 = this;
                        String str2 = result;
                        c583890MoS2.getClass();
                        C5643021u.LIZIZ(new ALambdaS190S1100000_14(c583890MoS2.LIZIZ, str2, 27));
                    }
                }
            };
            if (((Boolean) dataEngineWrapper.LJIIJ.getValue()).booleanValue()) {
                Intrinsics.checkNotNull(Schedulers.io().createWorker().LIZIZ(runnable));
            } else {
                runnable.run();
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
        Boolean boolValueOf;
        C583970Moa c583970Moa;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallPrefetchApiCallback#onError()@");
        sb.append(hashCode());
        sb.append(", apiKey = ");
        sb.append(apiKey);
        sb.append(", isChunked = ");
        if (eCHybridNetworkVO != null) {
            boolValueOf = Boolean.valueOf(eCHybridNetworkVO.LJFF);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ECMallLogUtil.LIZ(c588560Mvz, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(apiKey, "homepage") && eCHybridNetworkVO != null && eCHybridNetworkVO.LJFF && (c583970Moa = this.LIZ) != null) {
            c583970Moa.LJ(apiKey, t2, eCHybridNetworkVO);
        }
    }
}
