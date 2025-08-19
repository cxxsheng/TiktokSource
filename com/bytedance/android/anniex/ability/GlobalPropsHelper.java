package com.bytedance.android.anniex.ability;

import X.C1430140nD7;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.service.AnnieXServiceCenter;
import com.bytedance.android.anniex.lite.utils.AnnieXSettings;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.device.PropsUtilsKt;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IGlobalPropsInjectService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.TraceEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes26.dex */
public final class GlobalPropsHelper {
    public static final GlobalPropsHelper INSTANCE = new GlobalPropsHelper();
    public static final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();
    public static final LruCache<String, ConcurrentHashMap<String, Object>> LIZIZ = new LruCache<>(1024);
    public static final LruCache<Integer, ConcurrentHashMap<String, Object>> LIZJ = new LruCache<>(1024);
    public static final LruCache<String, ConcurrentHashMap<String, Object>> LIZLLL = new LruCache<>(1024);

    public static void LJIILL() {
        PropsUtilsKt.LIZJ(null);
        LIZ("default_bid", KitType.LYNX);
        LIZ("default_bid", KitType.WEB);
    }

    @Deprecated(message = "废弃", replaceWith = @ReplaceWith(expression = "getDeviceProps(context)", imports = {}))
    public static Map LIZJ() {
        TraceEvent.beginSection("GlobalPropsHelper:getDeviceProps");
        try {
            ConcurrentHashMap<String, Object> concurrentHashMap = LIZ;
            if (!(!concurrentHashMap.isEmpty())) {
                PropsUtilsKt.LIZJ(null);
                if (BulletEnv.Companion.getInstance().getApplication() != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(PropsUtilsKt.LIZ);
                    concurrentHashMap.putAll(linkedHashMap);
                }
            }
            return concurrentHashMap;
        } finally {
            TraceEvent.endSection("GlobalPropsHelper:getDeviceProps");
        }
    }

    public static void LJIL(Context context) {
        if (context != null && (context instanceof Activity)) {
            LIZJ.remove(Integer.valueOf(context.hashCode()));
        }
    }

    public static Map LIZLLL(Context context) {
        TraceEvent.beginSection("GlobalPropsHelper:getDeviceProps");
        try {
            ConcurrentHashMap<String, Object> concurrentHashMap = LIZ;
            if (!(!concurrentHashMap.isEmpty())) {
                PropsUtilsKt.LIZJ(context);
                if (context != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(PropsUtilsKt.LIZ);
                    concurrentHashMap.putAll(linkedHashMap);
                }
            }
            return concurrentHashMap;
        } finally {
            TraceEvent.endSection("GlobalPropsHelper:getDeviceProps");
        }
    }

    public static KitType LJI(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != -1772600516) {
                if (iHashCode != 3213448) {
                    if (iHashCode == 99617003 && scheme.equals("https")) {
                        return KitType.WEB;
                    }
                } else if (scheme.equals("http")) {
                    return KitType.WEB;
                }
            } else if (scheme.equals("lynxview")) {
                return KitType.LYNX;
            }
        }
        return KitType.UNKNOWN;
    }

    public static IAnnieXPropsProvider LJIIIIZZ(String str) {
        Lazy lazy = AnnieXSettings.LIZ;
        if (AnnieXSettings.LIZIZ()) {
            AnnieXServiceCenter.LIZ.getClass();
            return (IAnnieXPropsProvider) AnnieXServiceCenter.LIZLLL(IAnnieXPropsProvider.class, str);
        }
        AnnieX.INSTANCE.getClass();
        IAnnieXPropsProvider iAnnieXPropsProvider = (IAnnieXPropsProvider) AnnieX.LJI(IAnnieXPropsProvider.class, str);
        if (iAnnieXPropsProvider != null) {
            return iAnnieXPropsProvider;
        }
        return (IAnnieXPropsProvider) ServiceCenter.Companion.instance().get(str, IAnnieXPropsProvider.class);
    }

    public static boolean LJIILLIIL(Activity activity) {
        Integer numValueOf;
        if (activity != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity))) != null) {
            if (numValueOf.intValue() == 0 || numValueOf.intValue() == 8 || numValueOf.intValue() == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIZILJ(Application application) {
        Resources resources;
        Configuration configuration;
        Integer numValueOf;
        if (application != null && (resources = application.getResources()) != null && (configuration = resources.getConfiguration()) != null && (numValueOf = Integer.valueOf(configuration.orientation)) != null) {
            if (numValueOf.intValue() == 0 || numValueOf.intValue() == 8 || numValueOf.intValue() == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Map LJII(Application application) {
        ConcurrentHashMap<String, Object> concurrentHashMap;
        boolean z;
        TraceEvent.beginSection("GlobalPropsHelper:getPageGlobalPropsByActivity");
        try {
            if (application != null) {
                LruCache<Integer, ConcurrentHashMap<String, Object>> lruCache = LIZJ;
                int i = 1;
                boolean z2 = true;
                if (lruCache.get(Integer.valueOf(application.hashCode())) != null) {
                    concurrentHashMap = lruCache.get(Integer.valueOf(application.hashCode()));
                } else {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    INSTANCE.getClass();
                    concurrentHashMap.putAll(LJIIJ(application));
                    concurrentHashMap.put("statusBarHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(application, BulletDeviceUtils.INSTANCE.LJII(application))));
                    concurrentHashMap.putAll(PropsUtilsKt.getPageCommonProps(application));
                    Object obj = concurrentHashMap.get("contentHeight");
                    if (obj != null) {
                        concurrentHashMap.put("safeAreaHeight", obj);
                    }
                    if (application.getResources().getConfiguration().orientation == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        i = 0;
                    }
                    concurrentHashMap.put("isLandscape", Integer.valueOf(i));
                    if (IConditionCallKt.enableDevicePropsRollBack()) {
                        concurrentHashMap.putAll(LIZLLL(application));
                    }
                    lruCache.put(Integer.valueOf(application.hashCode()), concurrentHashMap);
                    z2 = false;
                }
                if (concurrentHashMap.get("screenWidth") == null || Intrinsics.areEqual(concurrentHashMap.get("screenWidth"), (Object) 0)) {
                    String str = "getScreenWidth exp, is by cache :" + z2;
                    HybridLogger.INSTANCE.i("AnnieX", str, null, null);
                    C1430140nD7.LIZ(str);
                }
            } else {
                HybridLogger.INSTANCE.i("AnnieX", "getPageGlobalPropsByActivity exp: context is not activity", null, null);
                C1430140nD7.LIZ("getPageGlobalPropsByActivity exp: context is not activity");
                concurrentHashMap = null;
            }
            return concurrentHashMap;
        } finally {
            TraceEvent.endSection("GlobalPropsHelper:getPageGlobalPropsByActivity");
        }
    }

    public static Map LJIIIZ(Activity activity) {
        boolean z;
        int iMin;
        int iMax;
        BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
        int screenWidth = bulletDeviceUtils.getScreenWidth(activity);
        int screenHeight = bulletDeviceUtils.getScreenHeight(activity);
        if (screenWidth != 0 && screenHeight != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(activity, screenWidth)));
            linkedHashMap.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(activity, screenHeight)));
            linkedHashMap.put("screenWidthPx", Integer.valueOf(screenWidth));
            linkedHashMap.put("screenHeightPx", Integer.valueOf(screenHeight));
            INSTANCE.getClass();
            linkedHashMap.put("orientation", Integer.valueOf(LJIILLIIL(activity) ? 1 : 0));
            return linkedHashMap;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getScreenSize exp width:");
        sb.append(screenWidth);
        sb.append(", height: ");
        sb.append(screenHeight);
        hybridLogger.i("AnnieX", StringBuilderCache.release(sb), null, null);
        if (activity.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        ScreenUtils screenUtils = ScreenUtils.INSTANCE;
        int screenWidth2 = screenUtils.getScreenWidth(activity);
        int screenHeight2 = screenUtils.getScreenHeight(activity);
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            iMin = Math.max(screenWidth2, screenHeight2);
            iMax = Math.min(screenWidth2, screenHeight2);
        } else {
            iMin = Math.min(screenWidth2, screenHeight2);
            iMax = Math.max(screenWidth2, screenHeight2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(activity, iMin)));
        linkedHashMap2.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(activity, iMax)));
        linkedHashMap2.put("screenWidthPx", Integer.valueOf(iMin));
        linkedHashMap2.put("screenHeightPx", Integer.valueOf(iMax));
        INSTANCE.getClass();
        linkedHashMap2.put("orientation", Integer.valueOf(LJIILLIIL(activity) ? 1 : 0));
        return linkedHashMap2;
    }

    public static Map LJIIJ(Application application) {
        boolean z;
        int iMin;
        int iMax;
        BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
        int screenWidth = bulletDeviceUtils.getScreenWidth(application);
        int screenHeight = bulletDeviceUtils.getScreenHeight(application);
        if (screenWidth != 0 && screenHeight != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(application, screenWidth)));
            linkedHashMap.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(application, screenHeight)));
            linkedHashMap.put("screenWidthPx", Integer.valueOf(screenWidth));
            linkedHashMap.put("screenHeightPx", Integer.valueOf(screenHeight));
            INSTANCE.getClass();
            linkedHashMap.put("orientation", Integer.valueOf(LJIIZILJ(application) ? 1 : 0));
            return linkedHashMap;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getScreenSize exp width:");
        sb.append(screenWidth);
        sb.append(", height: ");
        sb.append(screenHeight);
        hybridLogger.i("AnnieX", StringBuilderCache.release(sb), null, null);
        if (application.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        ScreenUtils screenUtils = ScreenUtils.INSTANCE;
        int screenWidth2 = screenUtils.getScreenWidth(application);
        int screenHeight2 = screenUtils.getScreenHeight(application);
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            iMin = Math.max(screenWidth2, screenHeight2);
            iMax = Math.min(screenWidth2, screenHeight2);
        } else {
            iMin = Math.min(screenWidth2, screenHeight2);
            iMax = Math.max(screenWidth2, screenHeight2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(application, iMin)));
        linkedHashMap2.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(application, iMax)));
        linkedHashMap2.put("screenWidthPx", Integer.valueOf(iMin));
        linkedHashMap2.put("screenHeightPx", Integer.valueOf(iMax));
        INSTANCE.getClass();
        linkedHashMap2.put("orientation", Integer.valueOf(LJIIZILJ(application) ? 1 : 0));
        return linkedHashMap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ec A[Catch: all -> 0x00fe, TRY_LEAVE, TryCatch #0 {all -> 0x00fe, blocks: (B:4:0x000b, B:6:0x000f, B:8:0x0025, B:9:0x0034, B:11:0x003a, B:31:0x00b8, B:32:0x00c0, B:34:0x00c6, B:36:0x00d4, B:14:0x004c, B:22:0x008e, B:24:0x009b, B:25:0x00a2, B:37:0x00ec), top: B:43:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> getPageGlobalPropsByActivity(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.ability.GlobalPropsHelper.getPageGlobalPropsByActivity(android.content.Context):java.util.Map");
    }

    public static void LJIJI(Uri uri, Map map) {
        TraceEvent.beginSection("GlobalPropsHelper:putQueryItems");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "input.queryParameterNames");
            for (String key : queryParameterNames) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, uri.getQueryParameter(key));
            }
            ((ConcurrentHashMap) map).put("queryItems", linkedHashMap);
        } finally {
            TraceEvent.endSection("GlobalPropsHelper:putQueryItems");
        }
    }

    public static void LJIJ(Uri uri, Map map) {
        TraceEvent.beginSection("GlobalPropsHelper:putGlobalProps");
        try {
            List<PrefetchResult> cacheBySchemaUri = PrefetchV2.INSTANCE.getCacheBySchemaUri(uri, false);
            if (cacheBySchemaUri != null && (!cacheBySchemaUri.isEmpty())) {
                for (PrefetchResult prefetchResult : cacheBySchemaUri) {
                    String str = prefetchResult.LJI;
                    if (str != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(str) && prefetchResult.getBody() != null) {
                        ((ConcurrentHashMap) map).put(str, String.valueOf(prefetchResult.getBody()));
                    }
                }
            }
        } finally {
            TraceEvent.endSection("GlobalPropsHelper:putGlobalProps");
        }
    }

    public static void LJIJJ(Uri uri, Map map) {
        TraceEvent.beginSection("GlobalPropsHelper:putSchemeItems");
        try {
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "font_scale");
            if (queryParameterSafely != null) {
                ((ConcurrentHashMap) map).put("fontScale", Float.valueOf(Float.parseFloat(queryParameterSafely)));
                ((ConcurrentHashMap) map).put("font_scale", Float.valueOf(Float.parseFloat(queryParameterSafely)));
            }
            String queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(uri, "view_zoom");
            if (queryParameterSafely2 != null) {
                ((ConcurrentHashMap) map).put("viewZoom", Float.valueOf(Float.parseFloat(queryParameterSafely2)));
            }
        } finally {
            TraceEvent.endSection("GlobalPropsHelper:putSchemeItems");
        }
    }

    public static Map LIZ(String bid, KitType kitType) {
        boolean z;
        Map<? extends String, ? extends Object> linkedHashMap;
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(bid, "bid");
        TraceEvent.beginSection("GlobalPropsHelper:getCommonGlobalProps");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bid);
            sb.append('_');
            sb.append(kitType.getTag());
            String strRelease = StringBuilderCache.release(sb);
            LruCache<String, ConcurrentHashMap<String, Object>> lruCache = LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(bid);
            sb2.append('_');
            sb2.append(kitType.getTag());
            ConcurrentHashMap<String, Object> concurrentHashMap = lruCache.get(StringBuilderCache.release(sb2));
            if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ConcurrentHashMap<String, Object> concurrentHashMap2 = new ConcurrentHashMap<>();
                HybridLogger.INSTANCE.i("AnnieX", "getCommonGlobalProps withoutCache", null, null);
                INSTANCE.getClass();
                concurrentHashMap2.putAll(LIZJ());
                TraceEvent.beginSection("GlobalPropsHelper:getCommonAppProps");
                try {
                    IAnnieXPropsProvider iAnnieXPropsProviderLJIIIIZZ = LJIIIIZZ(bid);
                    if (iAnnieXPropsProviderLJIIIIZZ != null) {
                        linkedHashMap = iAnnieXPropsProviderLJIIIIZZ.getAppCommonProps(bid, kitType);
                    } else {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    if (linkedHashMap != null) {
                        concurrentHashMap2.putAll(linkedHashMap);
                    }
                    concurrentHashMap2.put("isPreInstallApp", Integer.valueOf(AnnieXRuntime.LIZ().LJIIIIZZ() ? 1 : 0));
                    concurrentHashMap2.putAll(LIZIZ(bid, kitType));
                    if (kitType == KitType.LYNX) {
                        TraceEvent.beginSection("GlobalPropsHelper:getLynxCommonProps");
                        try {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            String lynxVersion = LynxEnv.inst().getLynxVersion();
                            Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
                            linkedHashMap2.put("lynxSdkVersion", lynxVersion);
                            TraceEvent.endSection("GlobalPropsHelper:getLynxCommonProps");
                            concurrentHashMap2.putAll(linkedHashMap2);
                        } catch (Throwable th) {
                            TraceEvent.endSection("GlobalPropsHelper:getLynxCommonProps");
                            throw th;
                        }
                    } else if (kitType == KitType.WEB) {
                        TraceEvent.beginSection("GlobalPropsHelper:getWebCommonProps");
                        try {
                            Map<? extends String, ? extends Object> linkedHashMap3 = new LinkedHashMap<>();
                            TraceEvent.endSection("GlobalPropsHelper:getWebCommonProps");
                            concurrentHashMap2.putAll(linkedHashMap3);
                        } catch (Throwable th2) {
                            TraceEvent.endSection("GlobalPropsHelper:getWebCommonProps");
                            throw th2;
                        }
                    }
                    lruCache.put(strRelease, concurrentHashMap2);
                } finally {
                    TraceEvent.endSection("GlobalPropsHelper:getCommonAppProps");
                }
            }
            ConcurrentHashMap<String, Object> concurrentHashMap3 = lruCache.get(strRelease);
            Intrinsics.checkNotNull(concurrentHashMap3, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            return TypeIntrinsics.asMutableMap(concurrentHashMap3);
        } finally {
            TraceEvent.endSection("GlobalPropsHelper:getCommonGlobalProps");
        }
    }

    public static Map LIZIZ(String str, KitType kitType) {
        LinkedHashMap linkedHashMap;
        boolean z;
        int iMin;
        int iMax;
        boolean z2;
        TraceEvent.beginSection("GlobalPropsHelper:getCommonPageProps");
        try {
            INSTANCE.getClass();
            IAnnieXPropsProvider iAnnieXPropsProviderLJIIIIZZ = LJIIIIZZ(str);
            int i = 1;
            if (iAnnieXPropsProviderLJIIIIZZ != null) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCommonPageProps by provider bid:");
                sb.append(str);
                sb.append(", kitType:");
                sb.append(kitType.getTag());
                hybridLogger.i("AnnieX", StringBuilderCache.release(sb), null, null);
                linkedHashMap = new LinkedHashMap();
                Application application = BulletEnv.Companion.getInstance().getApplication();
                if (application != null) {
                    if (application.getResources().getConfiguration().orientation != 2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        i = 0;
                    }
                    linkedHashMap.put("isLandscape", Integer.valueOf(i));
                }
                Map<String, Object> pageCommonProps = iAnnieXPropsProviderLJIIIIZZ.getPageCommonProps(str, kitType);
                if (pageCommonProps != null) {
                    linkedHashMap.putAll(pageCommonProps);
                }
            } else {
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCommonPageProps by reveal bid:");
                sb2.append(str);
                sb2.append(", kitType:");
                sb2.append(kitType.getTag());
                hybridLogger2.i("AnnieX", StringBuilderCache.release(sb2), null, null);
                linkedHashMap = new LinkedHashMap();
                BulletEnv.Companion companion = BulletEnv.Companion;
                Application application2 = companion.getInstance().getApplication();
                if (application2 != null) {
                    linkedHashMap.putAll(PropsUtilsKt.getPageCommonProps(companion.getInstance().getApplication()));
                    UIUtils uIUtils = UIUtils.INSTANCE;
                    ScreenUtils.INSTANCE.getClass();
                    int iPx2dip = uIUtils.px2dip(application2, ScreenUtils.LIZ());
                    if (application2.getResources().getConfiguration().orientation == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    int iPx2dip2 = uIUtils.px2dip(application2, r8.getScreenWidth(application2));
                    int iPx2dip3 = uIUtils.px2dip(application2, r8.getScreenHeight(application2));
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        iMin = Math.max(iPx2dip2, iPx2dip3);
                        iMax = Math.min(iPx2dip2, iPx2dip3);
                    } else {
                        iMin = Math.min(iPx2dip2, iPx2dip3);
                        iMax = Math.max(iPx2dip2, iPx2dip3);
                    }
                    linkedHashMap.put("screenWidth", Integer.valueOf(iMin));
                    linkedHashMap.put("screenHeight", Integer.valueOf(iMax));
                    linkedHashMap.put("statusBarHeight", Integer.valueOf(iPx2dip));
                    linkedHashMap.put("topHeight", Integer.valueOf(iPx2dip));
                    if (!boolValueOf.booleanValue()) {
                        i = 0;
                    }
                    linkedHashMap.put("isLandscape", Integer.valueOf(i));
                }
            }
            return linkedHashMap;
        } finally {
            TraceEvent.endSection("GlobalPropsHelper:getCommonPageProps");
        }
    }

    @Deprecated(message = "Use getStaticGlobalPropsForAppend instead")
    public static Map LJ(Uri uri, String bid, List list) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map mapLJFF = LJFF(LJI(uri), bid, uri);
        if (list != null) {
            for (Object obj : list) {
                Object obj2 = ((LinkedHashMap) mapLJFF).get(obj);
                if (obj2 != null) {
                    linkedHashMap.put(obj, obj2.toString());
                }
            }
        }
        return linkedHashMap;
    }

    public static Map LJFF(KitType kitType, String str, Uri uri) {
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        INSTANCE.getClass();
        linkedHashMap.putAll(LIZ(str, kitType));
        AnnieX.INSTANCE.getClass();
        IAnnieXBizPropsProvider iAnnieXBizPropsProvider = (IAnnieXBizPropsProvider) AnnieX.LJI(IAnnieXBizPropsProvider.class, str);
        if (iAnnieXBizPropsProvider != null) {
            iAnnieXBizPropsProvider.LIZ(linkedHashMap, kitType, str, uri);
        }
        Map mapLJII = LJII(BulletEnv.Companion.getInstance().getApplication());
        if (mapLJII != null) {
            linkedHashMap.putAll(mapLJII);
            if (Intrinsics.areEqual(str, "webcast") && (obj = mapLJII.get("statusBarHeight")) != null) {
                linkedHashMap.put("status_bar_height", obj);
            }
        }
        return linkedHashMap;
    }

    public static void LJIJJLI(Context context, Uri uri, Map map) {
        Map map2;
        Map map3;
        TraceEvent.beginSection("GlobalPropsHelper:putStorageGlobalProps");
        if (context != null) {
            try {
                IGlobalPropsInjectService iGlobalPropsInjectService = (IGlobalPropsInjectService) StandardServiceManager.INSTANCE.get(IGlobalPropsInjectService.class);
                if (iGlobalPropsInjectService != null) {
                    Map<String, Object> storageValues = iGlobalPropsInjectService.getStorageValues(uri, context);
                    if (storageValues != null && (map3 = MapsKt__MapsKt.toMap(storageValues)) != null) {
                        ((ConcurrentHashMap) map).put("bulletStorageValues", map3);
                        ((ConcurrentHashMap) map).putAll(map3);
                    }
                    Map<String, Object> userDomainStorageValues = iGlobalPropsInjectService.getUserDomainStorageValues(uri, context);
                    if (userDomainStorageValues != null && (map2 = MapsKt__MapsKt.toMap(userDomainStorageValues)) != null) {
                        ((ConcurrentHashMap) map).put("userDomainStorageValues", map2);
                        ((ConcurrentHashMap) map).putAll(map2);
                    }
                }
            } finally {
                TraceEvent.endSection("GlobalPropsHelper:putStorageGlobalProps");
            }
        }
    }

    public static Map LJIIJJI(String bid, KitType kitType, Uri uri, String sessionId) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LJIILL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        INSTANCE.getClass();
        Map mapLJFF = LJFF(kitType, bid, uri);
        Map mapLJIILIIL = LJIILIIL(kitType, uri, bid, sessionId, false);
        linkedHashMap.putAll(mapLJFF);
        linkedHashMap.putAll(mapLJIILIIL);
        return linkedHashMap;
    }

    public static Map LJIIL(Uri uri, String bid, String sessionId, List list) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map mapLJIIJJI = LJIIJJI(bid, LJI(uri), uri, sessionId);
        if (list != null) {
            for (Object obj : list) {
                Object obj2 = ((LinkedHashMap) mapLJIIJJI).get(obj);
                if (obj2 != null) {
                    linkedHashMap.put(obj, obj2);
                }
            }
        }
        return linkedHashMap;
    }

    public static Map LJIILIIL(KitType kitType, Uri uri, String bid, String sessionId, boolean z) {
        boolean z2;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Map<String, Object> linkedHashMap;
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        TraceEvent.beginSection("GlobalPropsHelper:getUriGlobalProps");
        try {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            LruCache<String, ConcurrentHashMap<String, Object>> lruCache = LIZLLL;
            ConcurrentHashMap<String, Object> concurrentHashMap2 = lruCache.get(string);
            if (concurrentHashMap2 != null && !concurrentHashMap2.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && z) {
                concurrentHashMap = lruCache.get(string);
            } else {
                concurrentHashMap = new ConcurrentHashMap<>();
                INSTANCE.getClass();
                TraceEvent.beginSection("GlobalPropsHelper:getPageDynamicProps");
                try {
                    IAnnieXPropsProvider iAnnieXPropsProviderLJIIIIZZ = LJIIIIZZ(bid);
                    if (iAnnieXPropsProviderLJIIIIZZ != null) {
                        linkedHashMap = iAnnieXPropsProviderLJIIIIZZ.getPageDynamicProps(bid, kitType, uri, sessionId);
                    } else {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    if (linkedHashMap != null) {
                        concurrentHashMap.putAll(linkedHashMap);
                    }
                    LJIJJ(uri, concurrentHashMap);
                    LJIJI(uri, concurrentHashMap);
                    LJIJJLI(BulletEnv.Companion.getInstance().getApplication(), uri, concurrentHashMap);
                    if (IConditionCallKt.enablePrefetchDataGlobalProps()) {
                        LJIJ(uri, concurrentHashMap);
                    }
                    if (z) {
                        lruCache.put(string, concurrentHashMap);
                    }
                } finally {
                    TraceEvent.endSection("GlobalPropsHelper:getPageDynamicProps");
                }
            }
            TraceEvent.endSection("GlobalPropsHelper:getUriGlobalProps");
            Intrinsics.checkNotNullExpressionValue(concurrentHashMap, "lynxTrace(GET_URI_GLOBAL….get(key)\n        }\n    }");
            return concurrentHashMap;
        } catch (Throwable th) {
            TraceEvent.endSection("GlobalPropsHelper:getUriGlobalProps");
            throw th;
        }
    }
}
