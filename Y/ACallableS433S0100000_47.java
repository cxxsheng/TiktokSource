package Y;

import X.C1181120gjT;
import X.C1532150pre;
import X.C1CGQ;
import X.C1CGT;
import X.C2216481BiF;
import X.C2216501BiH;
import X.C2217731BkG;
import X.C2217751BkI;
import X.C2217771BkK;
import X.C2218121Bkt;
import X.C2218291BlA;
import X.C2218331BlE;
import X.C228200nd;
import X.C409610Fv2;
import X.C629802Qz;
import X.RunnableC2217781BkL;
import X.RunnableC2217791BkM;
import X.RunnableC2217801BkN;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.storage.autoclean.CommonExpireAutoCleanV2;
import com.aweme.storage.autoclean.StorageCleanIntervalOpt;
import com.aweme.storage.experiments.EnableMockCommonCleanCurrently;
import com.bytedance.android.live.broadcast.LiveCameraResManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.datalevel.AbsBookProviderProxy;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt;
import com.ss.android.ugc.aweme.bullet.transcode.GeckoFetcher;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodingMaximumTime;
import com.ss.android.ugc.aweme.bullet.transcode.net.TranscodingApi;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.livewallpaper.model.LiveWallPaperBean;
import com.ss.android.ugc.aweme.search.model.TranscodingResponse;
import com.ss.android.ugc.aweme.video.FileHelper;
import io.reactivex.Completable;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ACallableS433S0100000_47 implements Callable {
    public final int $t;
    public Object l0;

    public static final Object call$0(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        return LiveCameraResManager.LIZIZ((LiveCameraResManager) aCallableS433S0100000_47.l0);
    }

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
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS433S0100000_47 aCallableS433S0100000_47) throws Throwable {
        AbsBookProviderProxy absBookProviderProxy = (AbsBookProviderProxy) aCallableS433S0100000_47.l0;
        absBookProviderProxy.handlePrepareBook(absBookProviderProxy.getBookId());
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        RunnableC2217791BkM runnableC2217791BkM = (RunnableC2217791BkM) aCallableS433S0100000_47.l0;
        runnableC2217791BkM.getClass();
        GeckoFetcher.Normal.LIZ(new ALambdaS983S0100000_47(runnableC2217791BkM, 6));
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        FileHelper.LJIJJ(((LiveWallPaperBean) aCallableS433S0100000_47.l0).getThumbnailPath());
        FileHelper.LJIJJ(((LiveWallPaperBean) aCallableS433S0100000_47.l0).getVideoPath());
        return null;
    }

    public static final Object call$2(ACallableS433S0100000_47 aCallableS433S0100000_47) throws Throwable {
        AbsBookProviderProxy absBookProviderProxy = (AbsBookProviderProxy) aCallableS433S0100000_47.l0;
        absBookProviderProxy.handlePrepareCatalog(absBookProviderProxy.getBookId());
        AbsBookProviderProxy absBookProviderProxy2 = (AbsBookProviderProxy) aCallableS433S0100000_47.l0;
        absBookProviderProxy2.handlePrepareProgress(absBookProviderProxy2.getBookId());
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        final RunnableC2217801BkN runnableC2217801BkN = (RunnableC2217801BkN) aCallableS433S0100000_47.l0;
        runnableC2217801BkN.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String str = GeckoFetcher.Video.LIZ;
        GeckoFetcher.Video.LIZ(new Function2<Response, String, Unit>() { // from class: com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt$UrlLoadingTask$fetchVideoTranscodeScript$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Response response, String str2) throws JSONException {
                Response response2 = response;
                String str3 = str2;
                Intrinsics.checkNotNullParameter(response2, "response");
                JSONObject jSONObject = new JSONObject();
                String str4 = GeckoFetcher.Video.LIZ;
                jSONObject.put("channel", str4);
                String str5 = GeckoFetcher.Video.LIZIZ;
                jSONObject.put("bundle", str5);
                jSONObject.put("url", GeckoFetcher.Video.LIZJ);
                jSONObject.put("result", response2.isSucceed() ? 1 : 0);
                if (response2.isSucceed()) {
                    jSONObject.put("source_version", response2.getVersion());
                    jSONObject.put("source_from", response2.getFrom());
                    jSONObject.put("origin_from", response2.getOriginFrom());
                    jSONObject.put("is_cache", response2.isCache() ? 1 : 0);
                    jSONObject.put("is_online", !C1532150pre.LJII() ? 1 : 0);
                    if (str3 != null) {
                        runnableC2217801BkN.e = str3;
                        try {
                            jSONObject.put("js", str3.subSequence(0, 50));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.VideoPreTranscodeHelperOpt$UrlLoadingTask$fetchVideoTranscodeScript$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else {
                        jSONObject.put("js", "null");
                        C1181120gjT.LIZLLL("VideoPreTranscodeHelperOpt", "channel=" + str4 + " bundle=" + str5 + " js fetch succeed, but js is null");
                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                        String str6 = runnableC2217801BkN.a;
                        c2218291BlA.getClass();
                        C2218291BlA.LJIJJ(1, 6, str6, "转码脚本下载失败，转码失败");
                    }
                } else {
                    C1181120gjT.LIZLLL("VideoPreTranscodeHelperOpt", "channel=" + str4 + " bundle=" + str5 + " js fetch failed, errorInfo=" + response2.getErrorInfo());
                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                    String str7 = runnableC2217801BkN.a;
                    c2218291BlA2.getClass();
                    C2218291BlA.LJIJJ(1, 6, str7, "转码脚本下载失败，转码失败");
                }
                jSONObject.put("inject_time", System.currentTimeMillis() - jCurrentTimeMillis);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_video_transcode_js_fetch_result", jSONObject, "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt", "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt$UrlLoadingTask$fetchVideoTranscodeScript$1", "invoke", "(Lcom/bytedance/forest/model/Response;Ljava/lang/String;)V", "0");
                runnableC2217801BkN.d.countDown();
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        RunnableC2217791BkM runnableC2217791BkM = (RunnableC2217791BkM) aCallableS433S0100000_47.l0;
        runnableC2217791BkM.getClass();
        GeckoFetcher.Novel.LIZ(new ALambdaS983S0100000_47(runnableC2217791BkM, 7));
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        Context context = (Context) aCallableS433S0100000_47.l0;
        if (context == null) {
            return null;
        }
        KevaSpAopHook.getSharedPreferences(context, "clean_storage_pref", 0).edit().putLong("key_clean_date", System.currentTimeMillis()).commit();
        C1CGQ.LIZ = false;
        return null;
    }

    public static final Object call$3(ACallableS433S0100000_47 aCallableS433S0100000_47) throws JSONException {
        for (C2216501BiH c2216501BiH : ((C2216481BiF) aCallableS433S0100000_47.l0).LIZIZ) {
            if (c2216501BiH.LJ) {
                ((C2216481BiF) aCallableS433S0100000_47.l0).LIZ(c2216501BiH.LIZ, c2216501BiH.LIZIZ, c2216501BiH.LIZJ, c2216501BiH.LIZLLL);
            } else {
                C2216481BiF c2216481BiF = (C2216481BiF) aCallableS433S0100000_47.l0;
                String str = c2216501BiH.LIZ;
                JSONObject jSONObject = c2216501BiH.LIZIZ;
                JSONObject jSONObject2 = c2216501BiH.LIZJ;
                JSONObject jSONObject3 = c2216501BiH.LIZLLL;
                if (c2216481BiF.LIZJ != -1) {
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("readerType", c2216481BiF.LIZJ);
                    c2216481BiF.LJ(str, jSONObject, C2216481BiF.LIZLLL(jSONObject2), c2216481BiF.LIZJ(jSONObject3));
                } else {
                    c2216481BiF.LIZIZ.add(new C2216501BiH(str, jSONObject, jSONObject2, jSONObject3, false));
                }
            }
        }
        ((C2216481BiF) aCallableS433S0100000_47.l0).LIZIZ.clear();
        return Completable.complete();
    }

    public static final Object call$12(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_type", ((C2218331BlE) aCallableS433S0100000_47.l0).LIZ);
        eventMapBuilderNewBuilder.appendParam("sub_page_type", ((C2218331BlE) aCallableS433S0100000_47.l0).LIZIZ);
        eventMapBuilderNewBuilder.appendParam("website_url", ((C2218331BlE) aCallableS433S0100000_47.l0).LIZJ);
        eventMapBuilderNewBuilder.appendParam("enter_method", ((C2218331BlE) aCallableS433S0100000_47.l0).LIZLLL);
        eventMapBuilderNewBuilder.appendParam("search_params", ((C2218331BlE) aCallableS433S0100000_47.l0).LJI);
        eventMapBuilderNewBuilder.appendParam("transcode_type", ((C2218331BlE) aCallableS433S0100000_47.l0).LJII);
        eventMapBuilderNewBuilder.appendParam("is_pre_transcode_data", ((C2218331BlE) aCallableS433S0100000_47.l0).LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("data_from_server", ((C2218331BlE) aCallableS433S0100000_47.l0).LJIIIZ);
        C2218331BlE c2218331BlE = (C2218331BlE) aCallableS433S0100000_47.l0;
        eventMapBuilderNewBuilder.appendParam("original_web_load_cost", RangesKt___RangesKt.coerceAtLeast(c2218331BlE.LJIIJJI - c2218331BlE.LJIIJ, 0L));
        C2218331BlE c2218331BlE2 = (C2218331BlE) aCallableS433S0100000_47.l0;
        eventMapBuilderNewBuilder.appendParam("interface_request_cost", RangesKt___RangesKt.coerceAtLeast(c2218331BlE2.LJIILIIL - c2218331BlE2.LJIIL, 0L));
        C2218331BlE c2218331BlE3 = (C2218331BlE) aCallableS433S0100000_47.l0;
        eventMapBuilderNewBuilder.appendParam("server_data_request_cost", RangesKt___RangesKt.coerceAtLeast(c2218331BlE3.LJIILL - c2218331BlE3.LJIILJJIL, 0L));
        C2218331BlE c2218331BlE4 = (C2218331BlE) aCallableS433S0100000_47.l0;
        eventMapBuilderNewBuilder.appendParam("script_transcode_cost", RangesKt___RangesKt.coerceAtLeast(c2218331BlE4.LJIIZILJ - c2218331BlE4.LJIILLIIL, 0L));
        C2218331BlE c2218331BlE5 = (C2218331BlE) aCallableS433S0100000_47.l0;
        eventMapBuilderNewBuilder.appendParam("transcode_page_render_cost", RangesKt___RangesKt.coerceAtLeast(c2218331BlE5.LJIJI - c2218331BlE5.LJIJ, 0L));
        C2218331BlE c2218331BlE6 = (C2218331BlE) aCallableS433S0100000_47.l0;
        eventMapBuilderNewBuilder.appendParam("transcode_total_cost", RangesKt___RangesKt.coerceAtLeast(c2218331BlE6.LJIJJLI - c2218331BlE6.LJIJJ, 0L));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_transcode_cost", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchWebTranscodeCost$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_type", ((C2218331BlE) aCallableS433S0100000_47.l0).LIZ);
        eventMapBuilderNewBuilder.appendParam("sub_page_type", ((C2218331BlE) aCallableS433S0100000_47.l0).LIZIZ);
        eventMapBuilderNewBuilder.appendParam("website_url", ((C2218331BlE) aCallableS433S0100000_47.l0).LIZJ);
        eventMapBuilderNewBuilder.appendParam("enter_method", ((C2218331BlE) aCallableS433S0100000_47.l0).LIZLLL);
        eventMapBuilderNewBuilder.appendParam("transcode_result_code", ((C2218331BlE) aCallableS433S0100000_47.l0).LJ);
        eventMapBuilderNewBuilder.appendParam("fail_reason", ((C2218331BlE) aCallableS433S0100000_47.l0).LJFF);
        eventMapBuilderNewBuilder.appendParam("search_params", ((C2218331BlE) aCallableS433S0100000_47.l0).LJI);
        eventMapBuilderNewBuilder.appendParam("transcode_type", ((C2218331BlE) aCallableS433S0100000_47.l0).LJII);
        eventMapBuilderNewBuilder.appendParam("is_pre_transcode_data", ((C2218331BlE) aCallableS433S0100000_47.l0).LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("data_from_server", ((C2218331BlE) aCallableS433S0100000_47.l0).LJIIIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_transcode_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchWebTranscodeResult$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        boolean z;
        long jLIZIZ;
        boolean z2;
        Context context = (Context) aCallableS433S0100000_47.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCleanAsync ");
        sb.append(C1CGQ.LIZ);
        StringBuilderCache.release(sb);
        if (!C1CGQ.LIZ && context != null) {
            if (((Boolean) EnableMockCommonCleanCurrently.LIZ.getValue()).booleanValue()) {
                C629802Qz.LIZJ(context);
                CommonExpireAutoCleanV2.LIZLLL(context);
                C1CGQ.LJIILJJIL(context);
            }
            C1CGT c1cgt = C1CGQ.LIZLLL;
            boolean z3 = false;
            if (c1cgt != null && c1cgt.LIZIZ()) {
                z = true;
            } else {
                z = false;
            }
            long j = KevaSpAopHook.getSharedPreferences(context, "clean_storage_pref", 0).getLong("key_clean_date", 0L);
            C409610Fv2 c409610Fv2 = C1CGQ.LIZJ;
            if (c409610Fv2 != null && c409610Fv2.LIZIZ() > 0) {
                jLIZIZ = c409610Fv2.LIZIZ() * 3600000;
            } else {
                jLIZIZ = 259200000;
            }
            long jLongValue = ((Number) StorageCleanIntervalOpt.LIZ.getValue()).longValue();
            if (jLongValue > 0) {
                jLIZIZ = jLongValue * 3600000;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" interval : ");
            sb2.append(jLongValue);
            sb2.append(" limit(H): ");
            sb2.append(jLIZIZ / 3600000);
            StringBuilderCache.release(sb2);
            if (System.currentTimeMillis() - j > jLIZIZ) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && z2) {
                z3 = true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("shouldClean: ");
            sb3.append(z3);
            sb3.append(" isHome: ");
            sb3.append(z);
            sb3.append(" needClean: ");
            sb3.append(z2);
            StringBuilderCache.release(sb3);
            if (z3) {
                C1CGQ.LIZ = true;
                C1CGQ.LJIILL(context);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object call$4(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        String str;
        RunnableC2217801BkN runnableC2217801BkN = (RunnableC2217801BkN) aCallableS433S0100000_47.l0;
        runnableC2217801BkN.getClass();
        try {
            if (runnableC2217801BkN.d.await(((Number) VideoTranscodingMaximumTime.LIZ.getValue()).intValue(), TimeUnit.SECONDS)) {
                if (runnableC2217801BkN.f && (str = runnableC2217801BkN.e) != null) {
                    String str2 = runnableC2217801BkN.a;
                    long j = runnableC2217801BkN.b;
                    String str3 = runnableC2217801BkN.c;
                    C2217731BkG c2217731BkG = runnableC2217801BkN.h;
                    Intrinsics.checkNotNull(str);
                    C2218121Bkt.LIZJ.add(new VideoPreTranscodeHelperOpt.JsExecutionTask(str2, j, str3, c2217731BkG, str));
                } else {
                    VideoPreTranscodeHelperOpt.LIZ(null);
                }
            } else {
                VideoPreTranscodeHelperOpt.LIZ(null);
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                String str4 = runnableC2217801BkN.a;
                c2218291BlA.getClass();
                C2218291BlA.LJIJJ(1, 100016, str4, "预转码时，原网页加载超时或拉取gecko资源超时或接口返回数据超时");
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.VideoPreTranscodeHelperOpt$UrlLoadingTask", "waitForScheduleJsExecutionTask", "java/lang/InterruptedException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("latchForScheduleJSExecutionTask await error, e=");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            C1181120gjT.LIZJ("VideoPreTranscodeHelperOpt", StringBuilderCache.release(sb), e);
            VideoPreTranscodeHelperOpt.LIZ(null);
            C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
            String str5 = runnableC2217801BkN.a;
            c2218291BlA2.getClass();
            C2218291BlA.LJIJJ(1, 100100, str5, "除以上情况之外的所有无法成功转码的情形，包括空值、捕获异常，等等");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        try {
            if (((RunnableC2217781BkL) aCallableS433S0100000_47.l0).c.LIZ.await(C228200nd.LIZ, TimeUnit.MILLISECONDS)) {
                if (((RunnableC2217781BkL) aCallableS433S0100000_47.l0).c.LIZIZ) {
                    C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                    String str = ((RunnableC2217781BkL) aCallableS433S0100000_47.l0).a;
                    c2218291BlA.getClass();
                    C2218291BlA.LJJ(1, str, "fe_script_transcode", false);
                    C2218291BlA.LJJ(1, ((RunnableC2217781BkL) aCallableS433S0100000_47.l0).a, "transcode_process_total", false);
                    C2218291BlA.LJIJ(1, ((RunnableC2217781BkL) aCallableS433S0100000_47.l0).a);
                    C2218291BlA.LJIIZILJ(1, ((RunnableC2217781BkL) aCallableS433S0100000_47.l0).a);
                    C2218291BlA.LJJI(1, ((RunnableC2217781BkL) aCallableS433S0100000_47.l0).a);
                }
            } else {
                C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                String str2 = ((RunnableC2217781BkL) aCallableS433S0100000_47.l0).a;
                c2218291BlA2.getClass();
                C2218291BlA.LJIJJ(1, 7, str2, "脚本提取数据失败，转码失败");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.NovelPreTranscodeHelper$JsExecutionTask$run$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("latch await error, e=");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            C1181120gjT.LIZJ("NovelPreTranscodeHelper", StringBuilderCache.release(sb), e);
            C2218291BlA c2218291BlA3 = C2218291BlA.LIZ;
            String str3 = ((RunnableC2217781BkL) aCallableS433S0100000_47.l0).a;
            c2218291BlA3.getClass();
            C2218291BlA.LJIJJ(1, 100100, str3, "除以上情况之外的所有无法成功转码的情形，包括空值、捕获异常，等等");
        }
        C2217751BkI.LIZ(((RunnableC2217781BkL) aCallableS433S0100000_47.l0).c);
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        Task<TranscodingResponse> task;
        Task<TranscodingResponse> task2;
        TranscodingResponse result;
        String str;
        String str2;
        RunnableC2217791BkM runnableC2217791BkM = (RunnableC2217791BkM) aCallableS433S0100000_47.l0;
        runnableC2217791BkM.getClass();
        try {
            if (runnableC2217791BkM.d.await(C228200nd.LIZ, TimeUnit.MILLISECONDS)) {
                if (runnableC2217791BkM.i && (task = runnableC2217791BkM.g) != null && task.isCompleted() && (task2 = runnableC2217791BkM.g) != null && (result = task2.getResult()) != null && result.getCode() == 1000 && (str = runnableC2217791BkM.e) != null && str.length() != 0 && (str2 = runnableC2217791BkM.f) != null && str2.length() != 0) {
                    String str3 = runnableC2217791BkM.a;
                    JSONObject jSONObject = runnableC2217791BkM.h;
                    C2217771BkK c2217771BkK = runnableC2217791BkM.k;
                    Task<TranscodingResponse> task3 = runnableC2217791BkM.g;
                    Intrinsics.checkNotNull(task3);
                    String str4 = runnableC2217791BkM.e;
                    Intrinsics.checkNotNull(str4);
                    String str5 = runnableC2217791BkM.f;
                    Intrinsics.checkNotNull(str5);
                    C2218121Bkt.LIZJ.add(new RunnableC2217781BkL(str3, jSONObject, c2217771BkK, task3, str4, str5));
                } else {
                    C2217751BkI.LIZ(null);
                }
            } else {
                C2217751BkI.LIZ(null);
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                String str6 = runnableC2217791BkM.a;
                c2218291BlA.getClass();
                C2218291BlA.LJIJJ(1, 100016, str6, "预转码时，原网页加载超时或拉取gecko资源超时或接口返回数据超时");
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.NovelPreTranscodeHelper$UrlLoadingTask", "waitForScheduleJsExecutionTask", "java/lang/InterruptedException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("latchForScheduleJSExecutionTask await error, e=");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            C1181120gjT.LIZJ("NovelPreTranscodeHelper", StringBuilderCache.release(sb), e);
            C2217751BkI.LIZ(null);
            C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
            String str7 = runnableC2217791BkM.a;
            c2218291BlA2.getClass();
            C2218291BlA.LJIJJ(1, 100100, str7, "除以上情况之外的所有无法成功转码的情形，包括空值、捕获异常，等等");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS433S0100000_47 aCallableS433S0100000_47) {
        String strOptString;
        RunnableC2217791BkM runnableC2217791BkM = (RunnableC2217791BkM) aCallableS433S0100000_47.l0;
        runnableC2217791BkM.getClass();
        try {
            runnableC2217791BkM.h = new JSONObject(runnableC2217791BkM.c);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.NovelPreTranscodeHelper$UrlLoadingTask", "requestTranscodingInterface", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestTranscodingInterface() error: ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            C1181120gjT.LIZJ("NovelPreTranscodeHelper", StringBuilderCache.release(sb), e);
        }
        JSONObject jSONObject = runnableC2217791BkM.h;
        String strOptString2 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("ala_src");
        } else {
            strOptString = null;
        }
        if (strOptString == null || strOptString.length() == 0) {
            JSONObject jSONObject2 = runnableC2217791BkM.h;
            if (jSONObject2 != null) {
                strOptString2 = jSONObject2.optString("token_type");
            }
            strOptString = strOptString2;
        }
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        String str = runnableC2217791BkM.a;
        c2218291BlA.getClass();
        C2218291BlA.LJJ(1, str, "network_request", true);
        TranscodingApi.LIZ.getClass();
        TranscodingApi.Companion.LIZ().getTranscodingUrl(runnableC2217791BkM.a, strOptString).continueWithTask(new AContinuationS691S0100000_47(runnableC2217791BkM, 0), Task.BACKGROUND_EXECUTOR);
        return Unit.INSTANCE;
    }

    public ACallableS433S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
