package com.bytedance.android.ec.core.imagex;

import X.C0O9X;
import X.C0OL4;
import X.C0OL5;
import X.C0OL6;
import X.C1355120lG7;
import X.C1884710z2I;
import X.C1886280z4p;
import X.C1886290z4q;
import X.C1886380z4z;
import X.C616090NzI;
import X.C616100NzJ;
import X.C680502eO;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformer;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.host.api.core.api.ImagePreloadConfig;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECImageXService implements IECImageXService {
    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public ISlcImageLoaderHook provideSlcImageHook() {
        ImageExperiments.LIZ.getClass();
        if (((Boolean) ImageExperiments.LJIIIZ.getValue()).booleanValue()) {
            return C1884710z2I.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public void initFirstScreenImageRecord() {
        C0OL5.LIZ.getClass();
        if (((Boolean) ImageExperimentsKt.LIZ.getValue()).booleanValue() && !C0OL5.LIZJ) {
            ECLogService.INSTANCE.tag("FristScreenImagePreloadTask").i("initFirstScreenImageRecordSet");
            C0OL5.LIZJ = true;
            C0OL5.LIZIZ = new LinkedHashSet();
        }
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public void urlPreConnect(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C680502eO.LIZ(url);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public void savePreloadConfig(ImagePreloadConfig config) {
        JSONObject configCache;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getNeedSaveConfig() && LoaderUtils.INSTANCE.isNotNullOrEmpty(config.getSaveConfigPageTag()) && (configCache = config.getConfigCache()) != null) {
            Map<String, JSONObject> map = C0O9X.LIZ;
            String saveConfigPageTag = config.getSaveConfigPageTag();
            Intrinsics.checkNotNull(saveConfigPageTag);
            map.put(saveConfigPageTag, configCache);
        }
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public void saveFirstScreenImageSet(Context context) throws JSONException {
        int size;
        Set<C1355120lG7> set;
        Object objCreateFailure;
        C0OL5.LIZ.getClass();
        if (context != null) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("FristScreenImagePreloadTask");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveLastFirstScreenImageSet, size:");
            Set<C1355120lG7> set2 = C0OL5.LIZIZ;
            int size2 = -1;
            if (set2 != null) {
                size = set2.size();
            } else {
                size = -1;
            }
            sb.append(size);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            if (((Boolean) ImageExperimentsKt.LIZ.getValue()).booleanValue() && (set = C0OL5.LIZIZ) != null && !set.isEmpty()) {
                try {
                    objCreateFailure = new Gson().toJson(C0OL5.LIZIZ);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.op.EcMallImageRecordHelper", "saveLastFirstScreenImageSet", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str = (String) objCreateFailure;
                if (str != null) {
                    Keva.getRepo("legou_mall_first_screen_image_cache_sp").storeString("last_first_screen_image_set", str);
                }
                ECMonitorService.Companion companion = ECMonitorService.Companion;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "save");
                Set<C1355120lG7> set3 = C0OL5.LIZIZ;
                if (set3 != null) {
                    size2 = set3.size();
                }
                jSONObject.put("images_size", String.valueOf(size2));
                companion.monitorEvent("ec_mall_first_screen_image_preload", jSONObject, null, null);
                C0OL5.LIZIZ = null;
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public void recordFirstScreenEnd(boolean z) {
        float f;
        ReentrantReadWriteLock.WriteLock writeLock;
        int size;
        int size2;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        AtomicBoolean atomicBoolean = C616090NzI.LIZ;
        if (C616090NzI.LJIIJ) {
            AtomicBoolean atomicBoolean2 = C616090NzI.LIZ;
            if (!atomicBoolean2.get()) {
                ReentrantReadWriteLock reentrantReadWriteLock = C616090NzI.LJI;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    if (atomicBoolean2.get()) {
                        writeLock = reentrantReadWriteLock.writeLock();
                    } else {
                        atomicBoolean2.set(true);
                        C616090NzI.LIZIZ.set(System.currentTimeMillis());
                        JSONObject jSONObject = new JSONObject();
                        Collection<ConcurrentHashMap<String, C616100NzJ>> collectionValues = C616090NzI.LJ.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        Iterator<T> it = collectionValues.iterator();
                        int size3 = 0;
                        while (it.hasNext()) {
                            size3 += ((ConcurrentHashMap) it.next()).size();
                        }
                        Collection<ConcurrentHashMap<String, C616100NzJ>> collectionValues2 = C616090NzI.LIZLLL.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                        Iterator<T> it2 = collectionValues2.iterator();
                        int size4 = 0;
                        while (it2.hasNext()) {
                            size4 += ((ConcurrentHashMap) it2.next()).size();
                        }
                        if (size3 != 0) {
                            f = size4 / size3;
                        } else {
                            f = 0.0f;
                        }
                        jSONObject.put("load_count", size3);
                        jSONObject.put("load_success", size4);
                        jSONObject.put("load_rate", Float.valueOf(f));
                        Set<String> setKeySet = C616090NzI.LJ.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        for (String str : setKeySet) {
                            ConcurrentHashMap<String, C616100NzJ> concurrentHashMap = C616090NzI.LJ.get(str);
                            ConcurrentHashMap<String, C616100NzJ> concurrentHashMap2 = C616090NzI.LIZLLL.get(str);
                            if (concurrentHashMap != null) {
                                size = concurrentHashMap.size();
                            } else {
                                size = 0;
                            }
                            if (concurrentHashMap2 != null) {
                                size2 = concurrentHashMap2.size();
                            } else {
                                size2 = 0;
                            }
                            if (size != 0) {
                                f2 = size2 / size;
                            } else {
                                f2 = 0.0f;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("_load_count");
                            jSONObject.put(StringBuilderCache.release(sb), size);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append("_load_success");
                            jSONObject.put(StringBuilderCache.release(sb2), size2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append("_load_rate");
                            jSONObject.put(StringBuilderCache.release(sb3), Float.valueOf(f2));
                            if (concurrentHashMap2 != null) {
                                Iterator<Map.Entry<String, C616100NzJ>> it3 = concurrentHashMap2.entrySet().iterator();
                                i = 0;
                                i2 = 0;
                                i3 = 0;
                                i4 = 0;
                                while (it3.hasNext()) {
                                    int i5 = it3.next().getValue().LIZIZ;
                                    if (i5 != -1) {
                                        if (i5 != 0) {
                                            if (i5 != 1) {
                                                if (i5 != 2) {
                                                    if (i5 != 3) {
                                                    }
                                                } else {
                                                    i4++;
                                                }
                                            }
                                            i3++;
                                        } else {
                                            i++;
                                        }
                                    } else {
                                        i2++;
                                    }
                                }
                            } else {
                                i = 0;
                                i2 = 0;
                                i3 = 0;
                                i4 = 0;
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(str);
                            sb4.append("_load_from_net");
                            jSONObject.put(StringBuilderCache.release(sb4), i);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(str);
                            sb5.append("_load_from_memory");
                            jSONObject.put(StringBuilderCache.release(sb5), i3);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(str);
                            sb6.append("_load_from_disk");
                            jSONObject.put(StringBuilderCache.release(sb6), i4);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append(str);
                            sb7.append("_load_from_unknown");
                            jSONObject.put(StringBuilderCache.release(sb7), i2);
                        }
                        jSONObject.put("other_scene", CollectionsKt___CollectionsKt.joinToString$default(C616090NzI.LJII, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        jSONObject.put("from_cache", z);
                        ECMonitorService.Companion.monitorEvent("first_screen_image_load_rate", jSONObject, null, null);
                        writeLock = C616090NzI.LJI.writeLock();
                    }
                    writeLock.unlock();
                } catch (Throwable th) {
                    C616090NzI.LJI.writeLock().unlock();
                    throw th;
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public Object provideImageCallerContext(String bizTag, String sceneTag) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        return new C1886380z4z(bizTag, sceneTag);
    }

    private final Postprocessor createPostProcessor(String str, C1886380z4z c1886380z4z) {
        Uri uri;
        IHybridHostABService hostAB;
        Integer num;
        Postprocessor postprocessorLJIIJJI = null;
        if (ImageExtensionsKt.LIZJ(str, null, null)) {
            int iIntValue = 0;
            String str2 = ProfileManager.VERSION;
            if (str != null) {
                try {
                    if (str.length() != 0 && (uri = Uri.parse(str)) != null && !uri.isOpaque()) {
                        if (Intrinsics.areEqual(uri.getQueryParameter("need_judge_fast_scroll"), ProfileManager.VERSION)) {
                            if (C0OL6.LIZ == -2) {
                                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                                if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (num = (Integer) hostAB.getValue("iesec_mall_xtab_image_sr_type", 0)) != null) {
                                    iIntValue = num.intValue();
                                }
                                C0OL6.LIZ = iIntValue;
                            }
                            final String appId = HybridAppInfoService.INSTANCE.getAppId();
                            if (appId == null) {
                                appId = "1128";
                            }
                            if (PitayaCoreFactory.getCore(appId).isReady() && System.currentTimeMillis() - C0OL4.LIZJ >= 500) {
                                if (!C0OL4.LIZLLL) {
                                    ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0OL3
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            IKVStore iKVStoreCreateInMemoryKVStore;
                                            while (true) {
                                                if (C0OL4.LIZ != null && C0OL4.LIZIZ != null) {
                                                    return;
                                                }
                                                C0OL4.LIZ = FeatureCoreFactory.INSTANCE.getFeatureCore(appId);
                                                IFeatureCore iFeatureCore = C0OL4.LIZ;
                                                if (iFeatureCore != null) {
                                                    iKVStoreCreateInMemoryKVStore = iFeatureCore.createInMemoryKVStore("ecom_home_fast_scroll_recognize");
                                                } else {
                                                    iKVStoreCreateInMemoryKVStore = null;
                                                }
                                                C0OL4.LIZIZ = iKVStoreCreateInMemoryKVStore;
                                            }
                                        }
                                    });
                                    C0OL4.LIZLLL = true;
                                }
                                if (C0OL4.LIZIZ != null) {
                                    ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0OL2
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Object valueForKey;
                                            int iIntValue2;
                                            Integer num2;
                                            IKVStore iKVStore = C0OL4.LIZIZ;
                                            if (iKVStore != null && (valueForKey = iKVStore.getValueForKey("cache_key_scroll_mode")) != null) {
                                                if ((valueForKey instanceof Integer) && (num2 = (Integer) valueForKey) != null) {
                                                    iIntValue2 = num2.intValue();
                                                } else {
                                                    iIntValue2 = 0;
                                                }
                                                C0OL6.LIZIZ = iIntValue2;
                                            }
                                            C0OL4.LIZJ = System.currentTimeMillis();
                                        }
                                    });
                                }
                            }
                            if (C0OL6.LIZIZ == C0OL6.LIZ) {
                                postprocessorLJIIJJI = ImageExtensionsKt.LJIIJJI();
                                if (c1886380z4z != null) {
                                    c1886380z4z.LJ("use_image_sr", ProfileManager.VERSION);
                                }
                                if (C0OL6.LIZIZ == 0) {
                                    str2 = "0";
                                } else if (C0OL6.LIZIZ != 1) {
                                    str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                                }
                                if (c1886380z4z != null) {
                                    c1886380z4z.LJ("slow_or_fast_enable_sr", str2);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.ima2.ImageExtensionsKt", "needJudgeFastScroll", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }
        return postprocessorLJIIJJI;
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public void preloadImages(JSONObject configRule, JSONObject data, ImagePreloadConfig extras) throws JSONException {
        Intrinsics.checkNotNullParameter(configRule, "configRule");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extras, "extras");
        C0O9X.LIZJ(configRule, data, extras);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public String transformImageUrl(String url, String sceneTag, String bizTag) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        ImageUrlTransformer imageUrlTransformer = ImageUrlTransformer.INSTANCE;
        C1886380z4z c1886380z4z = new C1886380z4z(bizTag, sceneTag);
        imageUrlTransformer.getClass();
        List listLJFF = ImageUrlTransformer.LJFF(url, null, c1886380z4z);
        if ((!listLJFF.isEmpty()) && (str = (String) CollectionsKt___CollectionsKt.getOrNull(listLJFF, 0)) != null) {
            return str;
        }
        return url;
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public void bindImageByRequest(GenericDraweeView draweeView, List<? extends ImageRequest> imageRequests, ImageRequest imageRequest, Object obj) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(imageRequests, "imageRequests");
        ImageRequest[] imageRequestArr = (ImageRequest[]) imageRequests.toArray(new ImageRequest[0]);
        if (obj instanceof C1886380z4z) {
            c1886380z4z = (C1886380z4z) obj;
        } else {
            c1886380z4z = null;
        }
        ImageExtensionsKt.LJIJI(draweeView, imageRequestArr, imageRequest, c1886380z4z);
    }

    private final C1886380z4z createCallerContext(String str, String str2, HashMap<String, Object> map, Function0<? extends Map<String, ? extends Object>> function0) {
        if (str != null && str2 != null) {
            C1886380z4z c1886380z4z = new C1886380z4z(str, str2, function0);
            for (String str3 : map.keySet()) {
                Object obj = map.get(str3);
                if (obj != null) {
                    c1886380z4z.recordBizCategory(str3, obj);
                }
            }
            return c1886380z4z;
        }
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public Pair<List<ImageRequest>, C1886380z4z> prepareImageRequest(String url, String bizTag, String sceneTag, Function0<? extends Map<String, ? extends Object>> function0) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        C1886380z4z c1886380z4zCreateCallerContext = createCallerContext(bizTag, sceneTag, new HashMap<>(), function0);
        Postprocessor postprocessorCreatePostProcessor = createPostProcessor(url, c1886380z4zCreateCallerContext);
        List urlList = CollectionsKt__CollectionsJVMKt.listOf(url);
        KProperty<Object>[] kPropertyArr = ImageExtensionsKt.LIZ;
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        if (urlList.isEmpty()) {
            return null;
        }
        ResizeOptions resizeOptionsLJII = ImageExtensionsKt.LJII(-1, -1);
        C1886280z4p c1886280z4pLJIIIZ = ImageExtensionsKt.LJIIIZ(null, c1886380z4zCreateCallerContext);
        if (c1886280z4pLJIIIZ != null) {
            c1886280z4pLJIIIZ.LJJ(resizeOptionsLJII);
            c1886380z4z = c1886280z4pLJIIIZ;
        } else {
            c1886380z4z = c1886380z4zCreateCallerContext;
        }
        ImageRequest[] imageRequestArrLJIILJJIL = ImageExtensionsKt.LJIILJJIL(C1886290z4q.LIZ(ImageExtensionsKt.LJIIJ(), urlList, resizeOptionsLJII, c1886380z4zCreateCallerContext, null), c1886380z4z, resizeOptionsLJII, null, postprocessorCreatePostProcessor, null, null, null);
        if (imageRequestArrLJIILJJIL == null) {
            imageRequestArrLJIILJJIL = new ImageRequest[0];
        }
        return new Pair<>(ArraysKt___ArraysKt.toList(imageRequestArrLJIILJJIL), c1886380z4z);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public boolean bindByImageX(GenericDraweeView draweeView, ControllerListener<? super ImageInfo> controllerListener, String url, String str, String str2, HashMap<String, Object> monitor, String str3) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        return bindByImageX(draweeView, controllerListener, url, str, str2, monitor, str3, null);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public boolean downloadByImageX(String url, String bizTag, String sceneTag, Integer num, Integer num2, Postprocessor postprocessor, Function1<? super Bitmap, Unit> function1) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        ImageExtensionsKt.LJFF(url, new C1886380z4z(bizTag, sceneTag), num, num2, postprocessor, function1, 96);
        return true;
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public boolean bindByImageX(GenericDraweeView draweeView, ControllerListener<? super ImageInfo> controllerListener, String url, String str, String str2, HashMap<String, Object> monitor, String str3, Function0<? extends Map<String, ? extends Object>> function0) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        return bindImageXWithSize(draweeView, controllerListener, url, str, str2, -1, -1, monitor, str3, function0);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public boolean bindImageXWithSize(GenericDraweeView draweeView, ControllerListener<? super ImageInfo> controllerListener, String url, String str, String str2, Integer num, Integer num2, HashMap<String, Object> monitor, String str3, Function0<? extends Map<String, ? extends Object>> function0) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        C1886380z4z c1886380z4zCreateCallerContext = createCallerContext(str, str2, monitor, function0);
        ImageExtensionsKt.LJIIZILJ(draweeView, url, null, c1886380z4zCreateCallerContext, num, num2, null, createPostProcessor(url, c1886380z4zCreateCallerContext), controllerListener, true, null, null, str3);
        return true;
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECImageXService
    public void preloadImage(String imageUrl, Priority priority, String bizTag, String sceneTag, HashMap<String, Object> monitor, boolean z, String str, BaseRequestListener baseRequestListener, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        C1886380z4z c1886380z4z = new C1886380z4z(bizTag, sceneTag);
        Set<String> setKeySet = monitor.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str2 : setKeySet) {
            Object obj = monitor.get(str2);
            if (obj != null) {
                Intrinsics.checkNotNull(str2);
                c1886380z4z.recordBizCategory(str2, obj);
            }
        }
        ImageExtensionsKt.LJJIFFI(num, num2, c1886380z4z, imageUrl, null, priority, str, baseRequestListener, z);
    }
}
