package com.bytedance.android.ecom.slice.ext.template.gecko;

import X.C083N;
import X.C1896810zLo;
import X.C1896820zLp;
import X.C1896850zLs;
import X.C1896860zLt;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoConfig;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateFetchType;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoLoaderHelper;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplateCache;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplatePageLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.interceptor.ForestInterceptor;
import com.bytedance.forest.interceptor.GlobalInterceptor;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.ALambdaS64S1300000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class SlcGeckoTemplateMgr {
    public static final SlcGeckoTemplateMgr INSTANCE;
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Gson LIZIZ;
    public static final Executor LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final HashMap<String, ISlcTemplateLoader> LJFF;
    public static final SlcGeckoTemplateCache LJI;
    public static ISlcGeckoConfig LJII;
    public static final Lazy LJIIIIZZ;

    private final ConcurrentHashMap<String, Function0<ISlcTemplateLoader>> getDelegateProviderMap() {
        Lazy lazy = LJIIIIZZ;
        KProperty[] kPropertyArr = LIZ;
        return (ConcurrentHashMap) lazy.getValue();
    }

    private final Executor getTemplateFetchExecutor() {
        Lazy lazy = LIZLLL;
        KProperty[] kPropertyArr = LIZ;
        return (Executor) lazy.getValue();
    }

    public final SlcExprContext getExprContext() {
        Lazy lazy = LJ;
        KProperty[] kPropertyArr = LIZ;
        return (SlcExprContext) lazy.getValue();
    }

    public final ISlcGeckoConfig getConfig() {
        return LJII;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcGeckoTemplateMgr.class), "templateFetchExecutor", "getTemplateFetchExecutor()Ljava/util/concurrent/Executor;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcGeckoTemplateMgr.class), "exprContext", "getExprContext()Lcom/bytedance/android/ecom/arch/slice/expr/SlcExprContext;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcGeckoTemplateMgr.class), "delegateProviderMap", "getDelegateProviderMap()Ljava/util/concurrent/ConcurrentHashMap;");
        Reflection.property1(propertyReference1Impl3);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        INSTANCE = new SlcGeckoTemplateMgr();
        LIZIZ = new Gson();
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(6);
        Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "Executors.newFixedThreadPool(6)");
        LIZJ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(64));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(244));
        LJFF = new HashMap<>();
        LJI = new SlcGeckoTemplateCache();
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(63));
        GeckoGlobalManager.registerGeckoUpdateListener(new TemplateUpdateListener());
        GlobalInterceptor.INSTANCE.registerHook(new ForestInterceptor() { // from class: X.0zLm
            public static List LIZ(List list) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int i = C0E0P.LIZ[((SlcTemplateFetchType) it.next()).ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                arrayList.add(FetcherType.CDN);
                            }
                        } else {
                            arrayList.add(FetcherType.BUILTIN);
                        }
                    } else {
                        arrayList.add(FetcherType.GECKO);
                    }
                }
                return arrayList;
            }

            @Override // com.bytedance.forest.interceptor.ForestInterceptor
            public final void onRequestCreated(Request request) {
                List<FetcherType> listLIZ;
                List<SlcTemplateFetchType> list;
                JSONObject geckoSwitch;
                ISlcGeckoConfig config = SlcGeckoTemplateMgr.INSTANCE.getConfig();
                if (config == null || (geckoSwitch = config.getGeckoSwitch()) == null || !geckoSwitch.optBoolean("disable_custom_fetch_seq")) {
                    GeckoModel geckoModel = request.getGeckoModel();
                    String bundle = geckoModel.getBundle();
                    String channel = geckoModel.getChannel();
                    SlcGeckoTemplateCache.LJIIIIZZ.getClass();
                    Lazy lazy = SlcGeckoTemplateCache.LJII;
                    KProperty[] kPropertyArr = C1896820zLp.LIZ;
                    C083N c083n = (C083N) ((ConcurrentHashMap) lazy.getValue()).get(channel);
                    if (c083n != null) {
                        List<SlcTemplateFetchType> list2 = c083n.LIZ;
                        Map<String, List<SlcTemplateFetchType>> map = c083n.LIZIZ;
                        if (map != null && (list = map.get(bundle)) != null && !list.isEmpty()) {
                            listLIZ = LIZ(list);
                        } else if (list2 == null || list2.isEmpty()) {
                            return;
                        } else {
                            listLIZ = LIZ(list2);
                        }
                        if (listLIZ != null && !listLIZ.isEmpty()) {
                            request.setFetcherSequence(listLIZ);
                        }
                    }
                }
            }
        });
    }

    public final void initGeckoConfig(ISlcGeckoConfig iSlcGeckoConfig) {
        if (LJII != null) {
            return;
        }
        LJII = iSlcGeckoConfig;
    }

    public final void resetCacheSize(int i) {
        SlcGeckoTemplateCache slcGeckoTemplateCache = LJI;
        if (!slcGeckoTemplateCache.LIZ && i > 0 && slcGeckoTemplateCache.LIZIZ.maxSize() != i) {
            slcGeckoTemplateCache.LIZIZ.resize(i);
            slcGeckoTemplateCache.LIZ = true;
        }
    }

    public final Function0<ISlcTemplateLoader> LIZLLL(String str) {
        if (!SlcDebug.LIZIZ() || !(!getDelegateProviderMap().isEmpty())) {
            return null;
        }
        Iterator<Map.Entry<String, Set<String>>> it = LJI.LIZLLL.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Set<String>> next = it.next();
            if (next.getValue().contains(str)) {
                String key = next.getKey();
                if (key != null && !StringsKt__StringsKt.isBlank(key)) {
                    return getDelegateProviderMap().get(key);
                }
            }
        }
        return null;
    }

    public static final class TemplateUpdateListener extends GeckoUpdateListener {
        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
            super.onUpdateSuccess(updatePackage, j);
            final String channel = updatePackage.getChannel();
            if (channel != null && channel.length() != 0) {
                SlcLogUtil.INSTANCE.d(new ALambdaS58S1000000_7(channel, 2));
                Set<String> set = SlcGeckoTemplateMgr.LJI.LIZLLL.get(channel);
                Object obj = null;
                if (set != null) {
                    Iterator<T> it = set.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!StringsKt__StringsKt.isBlank((String) next)) {
                            obj = next;
                            break;
                        }
                    }
                    final String str = (String) obj;
                    if (str != null) {
                        Runnable runnable = new Runnable() { // from class: X.0zLn
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                JSONObject geckoSwitch;
                                ISlcGeckoConfig config;
                                ArrayList arrayList = (ArrayList) SlcGeckoTemplateMgr.LJI.LIZIZ(channel);
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    SlcGeckoTemplateMgr.LJI.LIZIZ.remove(it2.next());
                                }
                                SlcGeckoTemplateMgr slcGeckoTemplateMgr = SlcGeckoTemplateMgr.INSTANCE;
                                String str2 = str;
                                slcGeckoTemplateMgr.getClass();
                                Forest forestCreateForestInstance = SlcGeckoTemplateMgr.LJI.LIZJ.get(str2);
                                if (forestCreateForestInstance != null || ((config = slcGeckoTemplateMgr.getConfig()) != null && (forestCreateForestInstance = config.createForestInstance(str2)) != null)) {
                                    ISlcGeckoConfig config2 = slcGeckoTemplateMgr.getConfig();
                                    if (config2 == null || (geckoSwitch = config2.getGeckoSwitch()) == null || !geckoSwitch.optBoolean("remove_template_cache_only")) {
                                        Iterator it3 = arrayList.iterator();
                                        while (it3.hasNext()) {
                                            String str3 = (String) it3.next();
                                            String templateNameByUrl = SlcGeckoLoaderHelper.INSTANCE.getTemplateNameByUrl(str3);
                                            if (templateNameByUrl.length() > 0) {
                                                SlcTemplateLoadContext slcTemplateLoadContext = new SlcTemplateLoadContext(str, false, str3, templateNameByUrl, "", C1896850zLs.LIZ(false, false, 7));
                                                SlcGeckoTemplateMgr.INSTANCE.getClass();
                                                SlcGeckoTemplateMgr.LIZJ(forestCreateForestInstance, slcTemplateLoadContext, null);
                                            }
                                        }
                                    }
                                }
                            }
                        };
                        SlcGeckoTemplateMgr.INSTANCE.getClass();
                        SlcGeckoTemplateMgr.LIZJ.execute(runnable);
                    }
                }
            }
        }
    }

    public final SlcTemplateLoadResult LIZ(SlcTemplateLoadContext slcTemplateLoadContext, SlcElement slcElement) {
        ISlcGeckoDebug slcGeckoDebug;
        boolean z;
        long version;
        String strLIZJ;
        String string;
        byte[] bArrProvideBytes;
        Request request;
        List<FetcherType> fetcherSequence;
        ErrorInfo errorInfo;
        ISlcGeckoConfig config = getConfig();
        String str = null;
        if (config != null) {
            slcGeckoDebug = config.getSlcGeckoDebug();
        } else {
            slcGeckoDebug = null;
        }
        int errorCode = 0;
        if (slcGeckoDebug != null) {
            z = true;
        } else {
            z = false;
        }
        Response response = slcTemplateLoadContext.LJIIIZ;
        if (response != null) {
            version = response.getVersion();
        } else {
            version = 0;
        }
        Response response2 = slcTemplateLoadContext.LJIIIZ;
        if (response2 != null && (errorInfo = response2.getErrorInfo()) != null) {
            errorCode = errorInfo.getErrorCode();
        }
        Response response3 = slcTemplateLoadContext.LJIIIZ;
        if (response3 != null) {
            strLIZJ = SlcTemplateLoadContext.LIZJ(response3);
        } else {
            strLIZJ = null;
        }
        String strLJI = slcTemplateLoadContext.LJI();
        if (z) {
            Response response4 = slcTemplateLoadContext.LJIIIZ;
            if (response4 == null || (request = response4.LJIILLIIL) == null || (fetcherSequence = request.getFetcherSequence()) == null || (string = fetcherSequence.toString()) == null) {
                string = "";
            }
            try {
                Response response5 = slcTemplateLoadContext.LJIIIZ;
                if (response5 != null && (bArrProvideBytes = response5.provideBytes()) != null) {
                    Charset charsetForName = Charset.forName("utf-8");
                    Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(\"utf-8\")");
                    str = new String(bArrProvideBytes, charsetForName);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.sl.ext2.tem.ge.loa.SlcTemplateLoadContext", "getTemplateJsonStr", "java/lang/Throwable", ProfileManager.VERSION);
                SlcDebug.ensureNotReachHere(th, th.getMessage());
            }
        } else {
            string = null;
        }
        return new SlcTemplateLoadResult(slcElement, version, errorCode, strLIZJ, strLJI, string, str, 2);
    }

    public final ISlcTemplateLoader getPageLoader(Object obj, String str) {
        HashMap<String, ISlcTemplateLoader> map = LJFF;
        synchronized (map) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(obj.hashCode()));
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            ISlcTemplateLoader iSlcTemplateLoader = map.get(strRelease);
            if (iSlcTemplateLoader != null) {
                return iSlcTemplateLoader;
            }
            SlcGeckoTemplateMgr slcGeckoTemplateMgr = INSTANCE;
            slcGeckoTemplateMgr.getClass();
            SlcGeckoTemplateCache slcGeckoTemplateCache = LJI;
            Forest forestCreateForestInstance = slcGeckoTemplateCache.LIZJ.get(str);
            if (forestCreateForestInstance == null) {
                ISlcGeckoConfig config = slcGeckoTemplateMgr.getConfig();
                if (config != null) {
                    forestCreateForestInstance = config.createForestInstance(str);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" 还没有初始化:需要先调用initChannel");
                throw new IllegalStateException(StringBuilderCache.release(sb2));
            }
            if (forestCreateForestInstance != null) {
                Lazy lazy = slcGeckoTemplateCache.LJFF;
                KProperty[] kPropertyArr = SlcGeckoTemplateCache.LJI;
                SlcExprCacheManager slcExprCacheManager = (SlcExprCacheManager) ((ConcurrentHashMap) lazy.getValue()).get(str);
                if (slcExprCacheManager == null) {
                    slcExprCacheManager = new SlcExprCacheManager(1000);
                    ((ConcurrentHashMap) slcGeckoTemplateCache.LJFF.getValue()).put(str, slcExprCacheManager);
                }
                SlcGeckoTemplatePageLoader slcGeckoTemplatePageLoader = new SlcGeckoTemplatePageLoader(strRelease, str, forestCreateForestInstance, slcExprCacheManager, slcGeckoTemplateMgr);
                map.put(strRelease, slcGeckoTemplatePageLoader);
                return slcGeckoTemplatePageLoader;
            }
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append(str);
            sb22.append(" 还没有初始化:需要先调用initChannel");
            throw new IllegalStateException(StringBuilderCache.release(sb22));
        }
    }

    public static void LIZJ(Forest forest, SlcTemplateLoadContext slcTemplateLoadContext, Function2 function2) {
        slcTemplateLoadContext.LJIIL = true;
        slcTemplateLoadContext.LIZJ = SystemClock.elapsedRealtime();
        String str = slcTemplateLoadContext.LJIILL;
        SlcLogUtil.INSTANCE.d(new ALambdaS162S1100000_37(str, slcTemplateLoadContext, 9));
        SlcGeckoLoaderHelper slcGeckoLoaderHelper = SlcGeckoLoaderHelper.INSTANCE;
        C1896860zLt c1896860zLt = slcTemplateLoadContext.LJIJ;
        ALambdaS64S1300000_37 aLambdaS64S1300000_37 = new ALambdaS64S1300000_37(slcTemplateLoadContext, function2, str, forest, 0);
        slcGeckoLoaderHelper.getClass();
        SlcGeckoLoaderHelper.LIZJ(forest, str, c1896860zLt, aLambdaS64S1300000_37);
    }

    public final void registerForestFetcherSequenceWithChannel(String str, List<? extends SlcTemplateFetchType> list, Map<String, ? extends List<? extends SlcTemplateFetchType>> map) {
        if (!StringsKt__StringsKt.isBlank(str)) {
            if ((list == null || list.isEmpty()) && (map == null || map.isEmpty())) {
                return;
            }
            SlcGeckoTemplateCache.LJIIIIZZ.getClass();
            Lazy lazy = SlcGeckoTemplateCache.LJII;
            KProperty[] kPropertyArr = C1896820zLp.LIZ;
            ((ConcurrentHashMap) lazy.getValue()).put(str, new C083N(list, map));
        }
    }

    public final void LJFF(final Forest forest, final SlcTemplateLoadContext slcTemplateLoadContext, C1896810zLo c1896810zLo) {
        ISlcGeckoConfig config;
        ISlcGeckoConfig config2;
        JSONObject geckoSwitch;
        ISlcGeckoDebug slcGeckoDebug;
        List<Pair<String, Boolean>> selectedForestFetchers;
        slcTemplateLoadContext.getClass();
        slcTemplateLoadContext.LIZLLL = SystemClock.elapsedRealtime();
        slcTemplateLoadContext.LJI = true;
        slcTemplateLoadContext.LJFF = c1896810zLo.LJFF;
        Response response = c1896810zLo.LJ;
        ResourceFrom from = null;
        if (response != null) {
            from = response.getFrom();
        }
        if (from == ResourceFrom.BUILTIN && !slcTemplateLoadContext.LJIIJJI && (((config = getConfig()) == null || (slcGeckoDebug = config.getSlcGeckoDebug()) == null || (selectedForestFetchers = slcGeckoDebug.getSelectedForestFetchers()) == null || selectedForestFetchers.isEmpty()) && ((config2 = getConfig()) == null || (geckoSwitch = config2.getGeckoSwitch()) == null || !geckoSwitch.optBoolean("disable_hit_builtin_opt")))) {
            SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37(slcTemplateLoadContext, 23));
            getTemplateFetchExecutor().execute(new Runnable() { // from class: X.0zLk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SlcTemplateLoadContext slcTemplateLoadContext2 = slcTemplateLoadContext;
                    SlcTemplateLoadContext slcTemplateLoadContext3 = new SlcTemplateLoadContext(slcTemplateLoadContext2.LJIILIIL, false, slcTemplateLoadContext2.LJIILL, slcTemplateLoadContext2.LJIILLIIL, slcTemplateLoadContext2.LJIIZILJ, C1896850zLs.LIZ(true, true, 4));
                    slcTemplateLoadContext3.LIZ = slcTemplateLoadContext.LIZ;
                    slcTemplateLoadContext3.LJIIJJI = true;
                    SlcGeckoTemplateMgr slcGeckoTemplateMgr = SlcGeckoTemplateMgr.INSTANCE;
                    Forest forest2 = forest;
                    slcGeckoTemplateMgr.getClass();
                    SlcGeckoTemplateMgr.LIZJ(forest2, slcTemplateLoadContext3, null);
                }
            });
        }
        SliceRender.INSTANCE.getLogExecutor().execute(new Runnable() { // from class: X.0zLa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SlcGeckoTemplateMgr slcGeckoTemplateMgr = SlcGeckoTemplateMgr.INSTANCE;
                Map<String, ? extends Object> mapLIZLLL = slcTemplateLoadContext.LIZLLL();
                slcGeckoTemplateMgr.getClass();
                ISliceRenderConfig config3 = SliceRender.INSTANCE.getConfig();
                if (config3 != null) {
                    config3.logEvent("slice_load_template", mapLIZLLL);
                }
            }
        });
    }

    public final SlcTemplateLoadResult LIZIZ(Forest forest, SlcTemplateLoadContext slcTemplateLoadContext, boolean z) {
        C1896810zLo c1896810zLoLIZLLL;
        String str;
        String str2;
        Character orNull;
        String str3;
        SlcLogUtil slcLogUtil;
        boolean zLIZ = SlcOsUtils.LIZ();
        slcTemplateLoadContext.LJIIL = !zLIZ;
        try {
            slcTemplateLoadContext.LIZJ = SystemClock.elapsedRealtime();
            str3 = slcTemplateLoadContext.LJIILL;
            slcLogUtil = SlcLogUtil.INSTANCE;
            slcLogUtil.d(new ALambdaS162S1100000_37(str3, slcTemplateLoadContext, 8));
            SlcGeckoLoaderHelper slcGeckoLoaderHelper = SlcGeckoLoaderHelper.INSTANCE;
            C1896860zLt c1896860zLt = slcTemplateLoadContext.LJIJ;
            slcGeckoLoaderHelper.getClass();
            c1896810zLoLIZLLL = SlcGeckoLoaderHelper.LIZLLL(forest, str3, c1896860zLt);
        } catch (Throwable th) {
            th = th;
            c1896810zLoLIZLLL = null;
        }
        try {
            slcTemplateLoadContext.LJIIIZ = c1896810zLoLIZLLL.LJ;
            String str4 = c1896810zLoLIZLLL.LIZ;
            if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                SlcElement element = (SlcElement) LIZIZ.fromJson(c1896810zLoLIZLLL.LIZ, SlcElement.class);
                slcTemplateLoadContext.LJ = SystemClock.elapsedRealtime() - jElapsedRealtime;
                Intrinsics.checkExpressionValueIsNotNull(element, "element");
                SlcGeckoTemplateCache slcGeckoTemplateCache = LJI;
                String str5 = slcTemplateLoadContext.LJIILIIL;
                Lazy lazy = slcGeckoTemplateCache.LJFF;
                KProperty[] kPropertyArr = SlcGeckoTemplateCache.LJI;
                SlcExprCacheManager slcExprCacheManager = (SlcExprCacheManager) ((ConcurrentHashMap) lazy.getValue()).get(str5);
                if (slcExprCacheManager == null) {
                    slcExprCacheManager = new SlcExprCacheManager(1000);
                    ((ConcurrentHashMap) slcGeckoTemplateCache.LJFF.getValue()).put(str5, slcExprCacheManager);
                }
                SlcGeckoTemplateMgr$preExecuteTemplate$runnable$1 slcGeckoTemplateMgr$preExecuteTemplate$runnable$1 = new SlcGeckoTemplateMgr$preExecuteTemplate$runnable$1(element, slcExprCacheManager, slcTemplateLoadContext);
                if (!zLIZ) {
                    slcGeckoTemplateMgr$preExecuteTemplate$runnable$1.run();
                } else {
                    LIZJ.execute(slcGeckoTemplateMgr$preExecuteTemplate$runnable$1);
                }
                slcLogUtil.d(new ALambdaS88S1000000_37(str3, 2));
                LJFF(forest, slcTemplateLoadContext, c1896810zLoLIZLLL);
                SlcTemplateLoadResult slcTemplateLoadResultLIZ = LIZ(slcTemplateLoadContext, element);
                slcGeckoTemplateCache.LIZJ(str3, slcTemplateLoadResultLIZ);
                return slcTemplateLoadResultLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch template failed: BlankContent:");
            sb.append(c1896810zLoLIZLLL.LIZIZ);
            sb.append(';');
            String strRelease = StringBuilderCache.release(sb);
            if (z) {
                LJ(slcTemplateLoadContext, c1896810zLoLIZLLL.LIZLLL, strRelease, c1896810zLoLIZLLL.LIZJ);
            }
            return LIZ(slcTemplateLoadContext, null);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.a.eco.sl.ext2.tem.ge.SlcGeckoTemplateMgr", "doGetSliceTemplate", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetch template failed: JSON解析失败,exception:");
            sb2.append(th.getMessage());
            sb2.append(",content:");
            if (c1896810zLoLIZLLL != null) {
                str = c1896810zLoLIZLLL.LIZ;
            } else {
                str = null;
            }
            sb2.append(str);
            sb2.append(' ');
            String strRelease2 = StringBuilderCache.release(sb2);
            if (c1896810zLoLIZLLL != null && (str2 = c1896810zLoLIZLLL.LIZ) != null && (orNull = StringsKt___StringsKt.getOrNull(str2, 0)) != null && orNull.charValue() == '{') {
                SlcDebug.ensureNotReachHere(th, strRelease2);
            }
            if (!zLIZ && Intrinsics.areEqual(slcTemplateLoadContext.LJI(), "GECKO") && !slcTemplateLoadContext.LJIIJ) {
                slcTemplateLoadContext.LJIIIZ = null;
                slcTemplateLoadContext.LJIJ = C1896850zLs.LIZ(true, true, 4);
                slcTemplateLoadContext.LJIIJ = true;
                return LIZIZ(forest, slcTemplateLoadContext, z);
            }
            if (z) {
                LJ(slcTemplateLoadContext, "json_parse", strRelease2, th);
            }
            return LIZ(slcTemplateLoadContext, null);
        }
    }

    public static void LJ(SlcTemplateLoadContext slcTemplateLoadContext, String str, String str2, Throwable th) {
        slcTemplateLoadContext.getClass();
        slcTemplateLoadContext.LIZLLL = SystemClock.elapsedRealtime();
        slcTemplateLoadContext.LJI = false;
        slcTemplateLoadContext.LJII = str;
        slcTemplateLoadContext.LJIIIIZZ = str2;
        SliceRender.INSTANCE.getLogExecutor().execute(new SlcGeckoTemplateMgr$logError$1(slcTemplateLoadContext, str, th));
    }

    public final void initBiz(String str, String str2, Forest forest, Function0<SlcGeckoChannelPreloadInfo> function0, Map<String, ? extends Object> map) {
        Set<String> setPutIfAbsent;
        if (!StringsKt__StringsKt.isBlank(str) && !StringsKt__StringsKt.isBlank(str2)) {
            SlcGeckoTemplateCache slcGeckoTemplateCache = LJI;
            slcGeckoTemplateCache.LIZJ.put(str, forest);
            ConcurrentHashMap<String, Set<String>> concurrentHashMap = slcGeckoTemplateCache.LIZLLL;
            Set<String> setNewSetFromMap = concurrentHashMap.get(str2);
            if (setNewSetFromMap == null && (setPutIfAbsent = concurrentHashMap.putIfAbsent(str2, (setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap())))) != null) {
                setNewSetFromMap = setPutIfAbsent;
            }
            setNewSetFromMap.add(str);
            if (function0 != null) {
                INSTANCE.getClass();
                LIZJ.execute(new SlcGeckoTemplateMgr$doPreload$preloadRunnable$1(forest, str, map, function0));
                return;
            }
            return;
        }
        SlcDebug.ensureNotReachHere(null, "initBiz,biz or channel is empty");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initBiz$default(SlcGeckoTemplateMgr slcGeckoTemplateMgr, String str, String str2, Forest forest, Function0 function0, Map map, int i, Object obj) {
        if ((i & 16) != 0) {
            map = null;
        }
        slcGeckoTemplateMgr.initBiz(str, str2, forest, function0, map);
    }
}
