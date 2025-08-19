package X;

import android.webkit.WebResourceResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.interceptor.ForestMonitor;
import com.bytedance.forest.interceptor.GlobalInterceptor;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.postprocessor.ForestPostProcessor;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0plk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528490plk implements InterfaceC1528540plp, C1FSC, ForestMonitor {
    public final String LIZIZ = LJ("pia_preload");
    public InterfaceC1508420pFN<C1528500pll> LIZJ;

    @Override // com.bytedance.forest.interceptor.ForestMonitor
    public final void onLoadStart(String url, RequestParams requestParams) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
    }

    @Override // X.C1FSC
    public final void release() {
        LogUtils.INSTANCE.getClass();
        LogUtils.LJFF("PiaCore", "[Forest] [Preload] release preloader.", false, null, "", null);
        GlobalInterceptor.INSTANCE.getClass();
        GlobalInterceptor.LIZLLL(this);
        this.LIZJ = null;
    }

    @Override // X.InterfaceC1528540plp
    public final void LIZIZ(C1GCL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LogUtils.INSTANCE.getClass();
        LogUtils.LJFF("PiaCore", "[Forest] [Preload] set listener.", false, null, "", null);
        GlobalInterceptor.INSTANCE.registerMonitor(this);
        this.LIZJ = listener;
    }

    public final String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MD5Utils.stringToMd5(str));
        sb.append('-');
        sb.append(hashCode());
        sb.append('-');
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.forest.interceptor.ForestMonitor
    public final void onLoadFinished(Response response) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.LIZJ == null) {
            LogUtils logUtils = LogUtils.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Forest] [Preload] ");
            sb.append(response.LJIILLIIL.getOriginUrl());
            sb.append(" finished but no perf listener injected");
            logUtils.e("PiaCore", StringBuilderCache.release(sb), null);
            return;
        }
        if (!response.LJIILLIIL.isPreload()) {
            return;
        }
        Object groupId = response.LJIILLIIL.getCustomParams().get("rl_container_uuid");
        if (!(groupId instanceof String) || groupId == null) {
            groupId = response.LJIILLIIL.getGroupId();
        }
        if (!Intrinsics.areEqual(groupId, this.LIZIZ)) {
            return;
        }
        Long l = (Long) ((ConcurrentHashMap) response.LIZJ).get("res_load_start");
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = (Long) ((ConcurrentHashMap) response.LIZJ).get("res_load_finish");
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        LogUtils logUtils2 = LogUtils.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[Forest] [Preload] ");
        sb2.append(response.LJIILLIIL.getOriginUrl());
        sb2.append(" finished, perf=[");
        sb2.append(jLongValue);
        sb2.append(", ");
        sb2.append(jLongValue2);
        sb2.append(']');
        String strRelease = StringBuilderCache.release(sb2);
        logUtils2.getClass();
        LogUtils.LJFF("PiaCore", strRelease, false, null, "", null);
        InterfaceC1508420pFN<C1528500pll> interfaceC1508420pFN = this.LIZJ;
        Intrinsics.checkNotNull(interfaceC1508420pFN);
        interfaceC1508420pFN.accept(new C1528500pll(response.LJIILLIIL.getOriginUrl(), jLongValue, jLongValue2));
    }

    @Override // X.InterfaceC1528540plp
    public final boolean LIZLLL(String url, C1C8K request) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(request, "request");
        RequestParams requestParams = new RequestParams(Scene.WEB_MAIN_DOCUMENT);
        LJFF(requestParams, request);
        return Forest.Companion.isPreloaded(url, requestParams);
    }

    @Override // X.InterfaceC1528540plp
    public final int LIZ(String mainUrl, Map<String, ?> subResource) throws Throwable {
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        Intrinsics.checkNotNullParameter(subResource, "subResource");
        ForestLoader forestLoader = ForestLoader.INSTANCE;
        JSONObject jSONObject = new JSONObject(subResource);
        String str = this.LIZIZ;
        PreloadType preloadType = PreloadType.WEB;
        Forest forest = forestLoader.getDefault();
        forestLoader.getClass();
        return ForestLoader.LIZLLL(forest, "", jSONObject, "pia_preload", str, preloadType, null, true);
    }

    public static void LJFF(RequestParams requestParams, InterfaceC1526160phz interfaceC1526160phz) {
        Object objCreateFailure;
        if (interfaceC1526160phz.getOptions() != null && interfaceC1526160phz.getOptions().containsKey("cacheKeySensitiveQueries")) {
            try {
                objCreateFailure = (Set) GsonUtils.LIZIZ().fromJson(interfaceC1526160phz.getOptions().get("cacheKeySensitiveQueries"), new TypeToken<Set<? extends String>>() { // from class: X.01la
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.web.pi.ForestPiaPreloader", "updateCacheQuery", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Set<String> set = (Set) objCreateFailure;
            if (set != null) {
                requestParams.LJIJJLI = set;
            }
        }
    }

    @Override // X.InterfaceC1528540plp
    public final void LIZJ(final InterfaceC1508420pFN resolve, final InterfaceC1508420pFN reject, InterfaceC1526160phz request, final LoadFrom loadFrom) throws Throwable {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(loadFrom, "loadFrom");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        final String strLJ = LJ("pia_load_html");
        GlobalInterceptor.INSTANCE.registerMonitor(new ForestMonitor() { // from class: X.0plb
            @Override // com.bytedance.forest.interceptor.ForestMonitor
            public final void onLoadStart(String url, RequestParams requestParams) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
            }

            @Override // com.bytedance.forest.interceptor.ForestMonitor
            public final void onLoadFinished(Response response) {
                Intrinsics.checkNotNullParameter(response, "response");
                Object groupId = response.LJIILLIIL.getCustomParams().get("rl_container_uuid");
                if (!(groupId instanceof String) || groupId == null) {
                    groupId = response.LJIILLIIL.getGroupId();
                }
                if (!Intrinsics.areEqual(groupId, strLJ)) {
                    return;
                }
                GlobalInterceptor.INSTANCE.getClass();
                GlobalInterceptor.LIZLLL(this);
                WebResourceResponse webResourceResponseProvideWebResourceResponse = response.provideWebResourceResponse();
                if (webResourceResponseProvideWebResourceResponse != null) {
                    LoadFrom loadFrom2 = loadFrom;
                    webResourceResponseProvideWebResourceResponse.setData(new C2380191Hzi(webResourceResponseProvideWebResourceResponse.getData()));
                    C0WA3 c0wa3LIZLLL = C1526030phm.LIZLLL(webResourceResponseProvideWebResourceResponse, loadFrom2);
                    if (c0wa3LIZLLL != null) {
                        resolve.accept(c0wa3LIZLLL);
                        return;
                    }
                }
                reject.accept(new IllegalStateException(response.getErrorInfo().toString()));
            }
        });
        C1528570pls c1528570pls = new C1528570pls();
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
        C1526890pjA c1526890pjALIZ = c1528570pls.LIZ(string, true, null, Scene.WEB_MAIN_DOCUMENT, strLJ, null);
        c1526890pjALIZ.LIZLLL.LJIIJJI("pia_load_html");
        RequestParams requestParams = c1526890pjALIZ.LIZLLL;
        requestParams.LJIILLIIL = NetWorker.TTNet;
        LJFF(requestParams, request);
        boolean z = false;
        if (request.getOptions() != null && request.getOptions().containsKey("customHttpMaxAge")) {
            String str = request.getOptions().get("customHttpMaxAge");
            if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            requestParams.LJIJ = iIntValue;
        }
        if (request.getOptions() != null && request.getOptions().containsKey("onlyOnline")) {
            String str2 = request.getOptions().get("onlyOnline");
            if (str2 != null) {
                z = Boolean.parseBoolean(str2);
            }
            requestParams.setOnlyOnline(z);
        }
        ForestLoader forestLoader = ForestLoader.INSTANCE;
        Forest forest = forestLoader.getDefault();
        Intrinsics.checkNotNull(forest);
        String strLIZ = c1526890pjALIZ.LIZ(forest);
        Forest forest2 = forestLoader.getDefault();
        if (forest2 != null) {
            forest2.preload(strLIZ, requestParams, false, strLJ, (String) null, (Function1<? super String, ? extends ForestPostProcessor<?>>) null);
        }
    }
}
