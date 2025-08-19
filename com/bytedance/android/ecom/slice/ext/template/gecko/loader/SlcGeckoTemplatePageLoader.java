package com.bytedance.android.ecom.slice.ext.template.gecko.loader;

import X.C0CU8;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateMeta;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoConfig;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoDebug;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoLoaderHelper;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplateCache;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplatePageLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplatePageLoader$doCreateTemplateViews$$inlined$let$lambda$2;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateViewCacheItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.ALambdaS182S0400000_37;
import kotlin.jvm.internal.ALambdaS32S2100000_7;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class SlcGeckoTemplatePageLoader implements ISlcTemplateLoader {
    public final ConcurrentHashMap<String, SlcTemplateLoadResult> LIZ;
    public final C0CU8 LIZIZ;
    public final ConcurrentHashMap<String, SlcTemplateLoadContext> LIZJ;
    public volatile boolean LIZLLL;
    public final ISlcTemplateLoader LJ;
    public final String LJFF;
    public final String LJI;
    public final Forest LJII;
    public final SlcExprCacheManager LJIIIIZZ;
    public final SlcGeckoTemplateMgr LJIIIZ;

    @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader
    public final SlcExprCacheManager getExprCache() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader
    public final void cancelPreRender() {
        ISlcTemplateLoader iSlcTemplateLoader = this.LJ;
        if (iSlcTemplateLoader != null) {
            iSlcTemplateLoader.cancelPreRender();
        }
        this.LIZLLL = true;
    }

    @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader
    public final void release() {
        ISlcTemplateLoader iSlcTemplateLoader = this.LJ;
        if (iSlcTemplateLoader != null) {
            iSlcTemplateLoader.release();
        }
        Collection<SlcTemplateLoadContext> collectionValues = this.LIZJ.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "loadMap.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((SlcTemplateLoadContext) it.next()).LJIIIIZZ();
        }
        SlcGeckoTemplateMgr slcGeckoTemplateMgr = SlcGeckoTemplateMgr.INSTANCE;
        String str = this.LJFF;
        slcGeckoTemplateMgr.getClass();
        HashMap<String, ISlcTemplateLoader> map = SlcGeckoTemplateMgr.LJFF;
        synchronized (map) {
        }
    }

    public final SlcTemplateLoadResult LIZJ(String str) {
        ISlcGeckoDebug slcGeckoDebug;
        List<Pair<String, Boolean>> selectedForestFetchers;
        ISlcGeckoConfig config = SlcGeckoTemplateMgr.INSTANCE.getConfig();
        if (config != null && (slcGeckoDebug = config.getSlcGeckoDebug()) != null && (selectedForestFetchers = slcGeckoDebug.getSelectedForestFetchers()) != null && !selectedForestFetchers.isEmpty()) {
            return null;
        }
        return this.LIZ.get(str);
    }

    @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader
    public final void preCreateTemplateView(final SlcRenderContext slcRenderContext) {
        List<SlcTemplatePreloadInfo> preloadList;
        ISlcTemplateLoader iSlcTemplateLoader = this.LJ;
        if (iSlcTemplateLoader != null) {
            iSlcTemplateLoader.preCreateTemplateView(slcRenderContext);
            return;
        }
        SlcLogUtil.INSTANCE.d(AFLambdaS395S0000000_37.get$arr$(9));
        SlcGeckoTemplateMgr slcGeckoTemplateMgr = SlcGeckoTemplateMgr.INSTANCE;
        String str = this.LJI;
        slcGeckoTemplateMgr.getClass();
        SlcGeckoChannelPreloadInfo slcGeckoChannelPreloadInfo = SlcGeckoTemplateMgr.LJI.LJ.get(str);
        if (slcGeckoChannelPreloadInfo != null && (preloadList = slcGeckoChannelPreloadInfo.getPreloadList()) != null) {
            for (final SlcTemplatePreloadInfo slcTemplatePreloadInfo : preloadList) {
                SlcGeckoTemplateMgr slcGeckoTemplateMgr2 = SlcGeckoTemplateMgr.INSTANCE;
                Runnable runnable = new Runnable() { // from class: X.0zLl
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v12, types: [T, com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult] */
                    /* JADX WARN: Type inference failed for: r0v25, types: [T, com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        final Map<String, List<Object>> preRenderFieldsMap;
                        String url;
                        SlcElement rootElement;
                        List<Object> list;
                        String version;
                        SlcGeckoChannelPreloadInfo slcGeckoChannelPreloadInfo2;
                        final SlcGeckoTemplatePageLoader slcGeckoTemplatePageLoader = this;
                        final SlcRenderContext slcRenderContext2 = slcRenderContext;
                        SlcTemplatePreloadInfo slcTemplatePreloadInfo2 = slcTemplatePreloadInfo;
                        SlcGeckoTemplateMgr slcGeckoTemplateMgr3 = SlcGeckoTemplateMgr.INSTANCE;
                        String str2 = slcGeckoTemplatePageLoader.LJI;
                        slcGeckoTemplateMgr3.getClass();
                        SlcGeckoTemplateCache slcGeckoTemplateCache = SlcGeckoTemplateMgr.LJI;
                        SlcGeckoChannelPreloadInfo slcGeckoChannelPreloadInfo3 = slcGeckoTemplateCache.LJ.get(str2);
                        if (slcGeckoChannelPreloadInfo3 != null && slcGeckoChannelPreloadInfo3.getEnablePreRender() && (slcGeckoChannelPreloadInfo2 = slcGeckoTemplateCache.LJ.get(str2)) != null) {
                            preRenderFieldsMap = slcGeckoChannelPreloadInfo2.getPreRenderFieldsMap();
                        } else {
                            preRenderFieldsMap = null;
                        }
                        try {
                            final Ref.IntRef intRef = new Ref.IntRef();
                            int num = slcTemplatePreloadInfo2.getNum();
                            intRef.element = num;
                            if (num > 0) {
                                if (num > 16) {
                                    intRef.element = 16;
                                }
                                final String url2 = slcTemplatePreloadInfo2.getUrl();
                                final String name = slcTemplatePreloadInfo2.getName();
                                if ((name == null || name.length() == 0) && (url = slcTemplatePreloadInfo2.getUrl()) != null) {
                                    name = SlcGeckoLoaderHelper.INSTANCE.getTemplateNameByUrl(url);
                                }
                                if (url2 != null && url2.length() != 0 && name != null && name.length() != 0) {
                                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    objectRef.element = slcGeckoTemplatePageLoader.LIZJ(url2);
                                    SlcLogUtil slcLogUtil = SlcLogUtil.INSTANCE;
                                    slcLogUtil.d(new ALambdaS162S1100000_37(url2, objectRef, 14));
                                    if (((SlcTemplateLoadResult) objectRef.element) == null) {
                                        slcGeckoTemplatePageLoader.LJIIIZ.getClass();
                                        objectRef.element = slcGeckoTemplateCache.LIZ(url2);
                                        slcLogUtil.d(new ALambdaS921S0100000_37(objectRef, 29));
                                    }
                                    SlcTemplateLoadResult slcTemplateLoadResult = (SlcTemplateLoadResult) objectRef.element;
                                    if (slcTemplateLoadResult != null && (rootElement = slcTemplateLoadResult.getRootElement()) != null) {
                                        int i = intRef.element;
                                        int i2 = 0;
                                        while (i2 < i) {
                                            SliceRender sliceRender = SliceRender.INSTANCE;
                                            SlcTemplateMeta meta = rootElement.getMeta();
                                            if (meta == null || (version = meta.getVersion()) == null) {
                                                version = "";
                                            }
                                            SlcTemplateInfo slcTemplateInfo = new SlcTemplateInfo(((SlcTemplateLoadResult) objectRef.element).getGeckoVersion(), url2, name, version, ((SlcTemplateLoadResult) objectRef.element).getLoadFrom(), ((SlcTemplateLoadResult) objectRef.element).getLoadSeq(), ((SlcTemplateLoadResult) objectRef.element).getTemplateJsonStr());
                                            sliceRender.getClass();
                                            SlcTemplateViewInfo slcTemplateViewInfoLIZIZ = SliceRender.LIZIZ(slcRenderContext2, rootElement, slcTemplateInfo);
                                            C0CU8 c0cu8 = slcGeckoTemplatePageLoader.LIZIZ;
                                            SlcTemplateViewCacheItem slcTemplateViewCacheItem = new SlcTemplateViewCacheItem((SlcTemplateLoadResult) objectRef.element, slcTemplateViewInfoLIZIZ);
                                            synchronized (c0cu8) {
                                                C1896840zLr c1896840zLr = c0cu8.LIZ.get(url2);
                                                if (c1896840zLr == null) {
                                                    c1896840zLr = new C1896840zLr();
                                                    c0cu8.LIZ.put(url2, c1896840zLr);
                                                }
                                                c1896840zLr.LIZ.add(slcTemplateViewCacheItem);
                                            }
                                            SlcLogUtil.INSTANCE.d(new Function1<SlcLogBuilder, Unit>() { // from class: com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplatePageLoader$doCreateTemplateViews$$inlined$let$lambda$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(SlcLogBuilder slcLogBuilder) {
                                                    SlcLogBuilder slcLogBuilder2 = slcLogBuilder;
                                                    slcLogBuilder2.setTag("SlcGeckoTemplateMgr");
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("doCreateTemplateViews success:");
                                                    sb.append(url2);
                                                    slcLogBuilder2.setMsg(StringBuilderCache.release(sb));
                                                    return Unit.INSTANCE;
                                                }
                                            });
                                            i2++;
                                            name = name;
                                        }
                                        if (preRenderFieldsMap != null && (list = preRenderFieldsMap.get(url2)) != null && !list.isEmpty() && !slcGeckoTemplatePageLoader.LIZLLL) {
                                            SlcOsUtils.executeOnUIThread(new SlcGeckoTemplatePageLoader$doCreateTemplateViews$$inlined$let$lambda$2(list, slcGeckoTemplatePageLoader, intRef, slcRenderContext2, name, url2, objectRef, preRenderFieldsMap));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                SlcLogUtil.INSTANCE.e(new ALambdaS32S2100000_7(slcRenderContext2, url2, name, 0));
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.eco.sl.ext2.tem.ge.loa.SlcGeckoTemplatePageLoader", "doCreateTemplateViews", "java/lang/Throwable", ProfileManager.VERSION);
                            SlcDebug.assertNotPossible(th, null);
                        }
                    }
                };
                slcGeckoTemplateMgr2.getClass();
                SlcGeckoTemplateMgr.LIZJ.execute(runnable);
            }
        }
    }

    @Override // com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader
    public final void LIZ(SlcCreateViewInfo slcCreateViewInfo, Map<String, ? extends Object> map, Function2<? super SlcTemplateLoadResult, ? super SlcTemplateViewInfo, Unit> function2) {
        SlcDebug.LIZ(SlcOsUtils.LIZ(), null, new ALambdaS562S0200000_37(this, slcCreateViewInfo, 18));
        ISlcTemplateLoader iSlcTemplateLoader = this.LJ;
        if (iSlcTemplateLoader != null) {
            iSlcTemplateLoader.LIZ(slcCreateViewInfo, map, new ALambdaS182S0400000_37(this, slcCreateViewInfo, map, function2, 0));
        } else {
            LIZIZ(slcCreateViewInfo, map, function2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12, kotlin.jvm.functions.Function2<? super com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult, ? super com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo, kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplatePageLoader.LIZIZ(com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo, java.util.Map, kotlin.jvm.functions.Function2):void");
    }

    public SlcGeckoTemplatePageLoader(String str, String str2, Forest forest, SlcExprCacheManager slcExprCacheManager, SlcGeckoTemplateMgr slcGeckoTemplateMgr) {
        List<SlcTemplatePreloadInfo> preloadList;
        SlcTemplateLoadResult slcTemplateLoadResultLIZ;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = forest;
        this.LJIIIIZZ = slcExprCacheManager;
        this.LJIIIZ = slcGeckoTemplateMgr;
        slcGeckoTemplateMgr.getClass();
        SlcGeckoChannelPreloadInfo slcGeckoChannelPreloadInfo = SlcGeckoTemplateMgr.LJI.LJ.get(str2);
        if (slcGeckoChannelPreloadInfo != null) {
            preloadList = slcGeckoChannelPreloadInfo.getPreloadList();
        } else {
            preloadList = null;
        }
        HashMap map = new HashMap();
        if (preloadList != null) {
            Iterator<T> it = preloadList.iterator();
            while (it.hasNext()) {
                String url = ((SlcTemplatePreloadInfo) it.next()).getUrl();
                if (url != null && url.length() != 0 && (slcTemplateLoadResultLIZ = SlcGeckoTemplateMgr.LJI.LIZ(url)) != null) {
                    map.put(url, slcTemplateLoadResultLIZ);
                }
            }
        }
        this.LIZ = new ConcurrentHashMap<>(map);
        this.LIZIZ = new C0CU8();
        this.LIZJ = new ConcurrentHashMap<>();
        Function0<ISlcTemplateLoader> function0LIZLLL = SlcGeckoTemplateMgr.INSTANCE.LIZLLL(this.LJI);
        this.LJ = function0LIZLLL != null ? function0LIZLLL.invoke() : null;
    }
}
