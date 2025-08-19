package com.bytedance.android.live.effect.sticker.presenter;

import X.C0HJU;
import X.C1430760nE7;
import X.C1431320nF1;
import X.C1431330nF2;
import X.C1431860nFt;
import X.C1435400nLb;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C788310UpO;
import X.C945080aal;
import X.InterfaceC1418710mug;
import X.InterfaceC1423760n2p;
import X.InterfaceC1431290nEy;
import X.InterfaceC1431310nF0;
import X.InterfaceC788330UpQ;
import X.InterfaceC788350UpS;
import Y.AConsumerS117S0100000_30;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.api.AigcBackgroundImageGenerateTask;
import com.bytedance.android.live.effect.sticker.api.CheckAigcBackgroundImageGenerateTaskByTaskIDResponse;
import com.bytedance.android.live.effect.sticker.api.CheckAigcBackgroundImageGenerateTaskListByEffectIDResponse;
import com.bytedance.android.live.effect.sticker.api.CommitAigcBackgroundImageGenerateTaskResponse;
import com.bytedance.android.live.effect.sticker.api.LiveEffectApi;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS45S2100000_30;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes25.dex */
public final class LiveEffectAigcTaskManager {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public boolean LJFF;
    public boolean LJIIJ;
    public Disposable LJIIJJI;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final Map<Long, C788310UpO> LIZIZ = new LinkedHashMap();
    public final Map<Long, List<InterfaceC788330UpQ>> LIZJ = new LinkedHashMap();
    public final Map<Long, Long> LIZLLL = new LinkedHashMap();
    public final List<Long> LJ = new ArrayList();
    public final Map<Long, Sticker> LJI = new LinkedHashMap();
    public final Integer LJII = LiveEffectSettings.LIVE_EFFECT_AIGC_TASK_BACKGROUND_IMAGE_TARGET_SIZE.getValue();
    public final Map<String, String> LJIIIIZZ = new LinkedHashMap();
    public final Map<String, List<InterfaceC1431310nF0>> LJIIIZ = new LinkedHashMap();
    public final Map<Long, Long> LJIIL = new LinkedHashMap();
    public final Map<Long, String> LJIILIIL = new LinkedHashMap();
    public final C1431320nF1 LJIILJJIL = new C1431330nF2() { // from class: X.0nF1
        @Override // X.C1431330nF2, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onSuccessed(DownloadInfo downloadInfo) {
            if (downloadInfo != null) {
                LiveEffectAigcTaskManager liveEffectAigcTaskManager = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(downloadInfo.getSavePath());
                sb.append('/');
                sb.append(downloadInfo.getName());
                String strRelease = StringBuilderCache.release(sb);
                List listEmptyList = (List) ((LinkedHashMap) liveEffectAigcTaskManager.LJIIIZ).get(downloadInfo.getUrl());
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator it = listEmptyList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1431310nF0) it.next()).LIZ(strRelease);
                }
                liveEffectAigcTaskManager.LJIIIZ.remove(downloadInfo.getUrl());
                liveEffectAigcTaskManager.LJIIIIZZ.put(downloadInfo.getUrl(), strRelease);
            }
        }

        @Override // X.C1431330nF2, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            if (downloadInfo != null) {
                LiveEffectAigcTaskManager liveEffectAigcTaskManager = this.a;
                List listEmptyList = (List) ((LinkedHashMap) liveEffectAigcTaskManager.LJIIIZ).get(downloadInfo.getUrl());
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator it = listEmptyList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1431310nF0) it.next()).LIZ("");
                }
                liveEffectAigcTaskManager.LJIIIZ.remove(downloadInfo.getUrl());
            }
        }
    };
    public final LiveEffectAigcTaskManager$pollingJob$1 LJIILL = new Runnable() { // from class: com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager$pollingJob$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.LJFF) {
                JsonArray jsonArray = new JsonArray();
                Iterator it = ((ArrayList) this.a.LJ).iterator();
                while (it.hasNext()) {
                    jsonArray.add(String.valueOf(((Number) it.next()).longValue()));
                }
                String string = jsonArray.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Observable<C1430760nE7<CheckAigcBackgroundImageGenerateTaskByTaskIDResponse, Extra>> observableCheckAigcBackgroundImageGenerateTaskByTaskID = ((LiveEffectApi) LiveClient.get().getService(LiveEffectApi.class)).checkAigcBackgroundImageGenerateTaskByTaskID(string);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                RxUtilKt.LIZIZ(observableCheckAigcBackgroundImageGenerateTaskByTaskID.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS903S0100000_19(this.a, 27), 363), new AConsumerS117S0100000_30((Function1) new ALambdaS903S0100000_19(this.a, 28), 363)), this.a.LIZ);
            }
        }
    };

    public final void LIZJ() {
        if (((ArrayList) this.LJ).isEmpty()) {
            if (this.LJFF) {
                this.LJFF = false;
            }
        } else {
            if (this.LJFF) {
                return;
            }
            this.LJFF = true;
            LJIILIIL();
        }
    }

    public final void LJIILIIL() {
        LiveEffectAigcTaskManager$pollingJob$1 liveEffectAigcTaskManager$pollingJob$1 = this.LJIILL;
        Long value = LiveEffectSettings.LIVE_EFFECT_POLLING_AIGC_TASK_INTERVAL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        MainThreadPostUtils.LIZJ(liveEffectAigcTaskManager$pollingJob$1, value.longValue());
    }

    public static String LJIIIZ(String str) {
        String strMd5Hex = DigestUtils.md5Hex(str);
        if (StringUtils.isEmpty(strMd5Hex)) {
            strMd5Hex = "images";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strMd5Hex);
        sb.append(".jpeg");
        return StringBuilderCache.release(sb);
    }

    public final boolean LJIIIIZZ(long j) {
        Iterator<String> it = LJIIJ(j).iterator();
        while (it.hasNext()) {
            if (!LJIIL(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final List<String> LJI(List<String> urlList) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = urlList.iterator();
        while (it.hasNext()) {
            Object obj = ((LinkedHashMap) this.LJIIIIZZ).get(it.next());
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final Map<Long, Map<Long, AigcBackgroundImageGenerateTask>> LJII(List<Long> effectIDList) {
        Map<Long, AigcBackgroundImageGenerateTask> mapEmptyMap;
        Intrinsics.checkNotNullParameter(effectIDList, "effectIDList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Long> it = effectIDList.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            Long lValueOf = Long.valueOf(jLongValue);
            C788310UpO c788310UpO = (C788310UpO) ((LinkedHashMap) this.LIZIZ).get(Long.valueOf(jLongValue));
            if (c788310UpO == null || (mapEmptyMap = c788310UpO.LIZ) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.put(lValueOf, mapEmptyMap);
        }
        return linkedHashMap;
    }

    public final void LJIIJJI(final InterfaceC1418710mug interfaceC1418710mug) {
        if (this.LJIIJ) {
            if (interfaceC1418710mug != null) {
                interfaceC1418710mug.onSuccess();
            }
        } else {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ().LJIJI(C1431860nFt.LIZJ, "aibackground", LiveEffectSettings.LIVE_ANCHOR_STICKER_DIALOG_CONFIG.getValue().LIZ(), new InterfaceC1423760n2p() { // from class: X.0mul
                @Override // X.InterfaceC1423760n2p
                public final void LIZ() {
                    InterfaceC1418710mug interfaceC1418710mug2 = interfaceC1418710mug;
                    if (interfaceC1418710mug2 != null) {
                        interfaceC1418710mug2.onFail();
                    }
                }

                @Override // X.InterfaceC1423760n2p
                public final void LIZIZ(final List<Effect> effectList, EffectDataFetchCacheType cacheType) {
                    Intrinsics.checkNotNullParameter(effectList, "effectList");
                    Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final LiveEffectAigcTaskManager liveEffectAigcTaskManager = this.LIZ;
                    final InterfaceC1418710mug interfaceC1418710mug2 = interfaceC1418710mug;
                    normalExecutor.submit(new Runnable() { // from class: X.0mui
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            long jLongValue;
                            final ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            for (Effect effect : effectList) {
                                Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
                                Intrinsics.checkNotNullExpressionValue(stickerLIZIZ, "convertStickerBean(...)");
                                arrayList.add(stickerLIZIZ);
                                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(effect.getEffect_id());
                                if (longOrNull != null) {
                                    jLongValue = longOrNull.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                arrayList2.add(Long.valueOf(jLongValue));
                            }
                            final LiveEffectAigcTaskManager liveEffectAigcTaskManager2 = liveEffectAigcTaskManager;
                            final List<Effect> list2 = effectList;
                            final InterfaceC1418710mug interfaceC1418710mug3 = interfaceC1418710mug2;
                            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0mue
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    long jLongValue2;
                                    LiveEffectAigcTaskManager liveEffectAigcTaskManager3 = liveEffectAigcTaskManager2;
                                    List<Sticker> stickers = arrayList;
                                    liveEffectAigcTaskManager3.getClass();
                                    Intrinsics.checkNotNullParameter(stickers, "stickers");
                                    ((LinkedHashMap) liveEffectAigcTaskManager3.LJI).clear();
                                    for (Sticker sticker : stickers) {
                                        liveEffectAigcTaskManager3.LJI.put(Long.valueOf(sticker.getId()), sticker);
                                    }
                                    LiveEffectAigcTaskManager liveEffectAigcTaskManager4 = liveEffectAigcTaskManager2;
                                    List<Effect> list3 = list2;
                                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                    Iterator<T> it = list3.iterator();
                                    while (it.hasNext()) {
                                        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(((Effect) it.next()).getEffect_id());
                                        if (longOrNull2 != null) {
                                            jLongValue2 = longOrNull2.longValue();
                                        } else {
                                            jLongValue2 = 0;
                                        }
                                        arrayList3.add(Long.valueOf(jLongValue2));
                                    }
                                    final LiveEffectAigcTaskManager liveEffectAigcTaskManager5 = liveEffectAigcTaskManager2;
                                    final InterfaceC1418710mug interfaceC1418710mug4 = interfaceC1418710mug3;
                                    InterfaceC788340UpR interfaceC788340UpR = new InterfaceC788340UpR() { // from class: X.0muf
                                        @Override // X.InterfaceC788340UpR
                                        public final void onFail() {
                                            InterfaceC1418710mug interfaceC1418710mug5 = interfaceC1418710mug4;
                                            if (interfaceC1418710mug5 != null) {
                                                interfaceC1418710mug5.onFail();
                                            }
                                        }

                                        @Override // X.InterfaceC788340UpR
                                        public final void LIZ(Map<Long, ? extends Map<Long, AigcBackgroundImageGenerateTask>> taskMap) {
                                            Intrinsics.checkNotNullParameter(taskMap, "taskMap");
                                            liveEffectAigcTaskManager5.LJIIJ = true;
                                            InterfaceC1418710mug interfaceC1418710mug5 = interfaceC1418710mug4;
                                            if (interfaceC1418710mug5 != null) {
                                                interfaceC1418710mug5.onSuccess();
                                            }
                                        }
                                    };
                                    liveEffectAigcTaskManager4.getClass();
                                    JsonArray jsonArray = new JsonArray();
                                    Iterator it2 = arrayList3.iterator();
                                    while (it2.hasNext()) {
                                        jsonArray.add(String.valueOf(((Number) it2.next()).longValue()));
                                    }
                                    String string = jsonArray.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    Observable<C1430760nE7<CheckAigcBackgroundImageGenerateTaskListByEffectIDResponse, Extra>> observableCheckAigcBackgroundImageGenerateTaskListByEffectID = ((LiveEffectApi) LiveClient.get().getService(LiveEffectApi.class)).checkAigcBackgroundImageGenerateTaskListByEffectID(string);
                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                    RxUtilKt.LIZIZ(observableCheckAigcBackgroundImageGenerateTaskListByEffectID.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS242S0300000_19((List) arrayList3, (List<Long>) liveEffectAigcTaskManager4, (LiveEffectAigcTaskManager) interfaceC788340UpR, (InterfaceC788340UpR) 1), 363), new AConsumerS117S0100000_30((Function1) new ALambdaS903S0100000_19(interfaceC788340UpR, 26), 363)), liveEffectAigcTaskManager4.LIZ);
                                }
                            });
                        }
                    });
                }
            });
        }
    }

    public final void LJFF(AigcBackgroundImageGenerateTask aigcBackgroundImageGenerateTask) {
        List<String> listEmptyList;
        Sticker.AigcEffectInfo aigcEffectInfo;
        Map<String, Sticker.AigcKeywordInfo> keywordInfoMap;
        Sticker.AigcKeywordInfo aigcKeywordInfo;
        int iIntValue = this.LJII.intValue() - aigcBackgroundImageGenerateTask.getImageList().size();
        if (iIntValue > 0) {
            Sticker sticker = (Sticker) ((LinkedHashMap) this.LJI).get(Long.valueOf(aigcBackgroundImageGenerateTask.getEffectID()));
            if (sticker == null || (aigcEffectInfo = sticker.getAigcEffectInfo()) == null || (keywordInfoMap = aigcEffectInfo.getKeywordInfoMap()) == null || (aigcKeywordInfo = keywordInfoMap.get(aigcBackgroundImageGenerateTask.getKeyWord())) == null || (listEmptyList = aigcKeywordInfo.getDefaultUrlList()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            int i = 0;
            do {
                if (i < listEmptyList.size()) {
                    List<ImageModel> imageList = aigcBackgroundImageGenerateTask.getImageList();
                    ImageModel imageModelGenBy = ImageModel.genBy(listEmptyList.get(i));
                    Intrinsics.checkNotNullExpressionValue(imageModelGenBy, "genBy(...)");
                    imageList.add(imageModelGenBy);
                }
                i++;
            } while (i < iIntValue);
        }
    }

    public final List<String> LJIIJ(long j) {
        List<AigcBackgroundImageGenerateTask> listEmptyList;
        Object objFirstOrNull;
        Collection collectionValues;
        Map map = (Map) ((LinkedHashMap) LJII(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j)))).get(Long.valueOf(j));
        if (map == null || (collectionValues = map.values()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (AigcBackgroundImageGenerateTask aigcBackgroundImageGenerateTask : listEmptyList) {
            if (aigcBackgroundImageGenerateTask.getStatus() == LiveEffectApi.AigcTaskStatus.FINISH.getValue()) {
                ArrayList arrayList = new ArrayList();
                Iterator<ImageModel> it = aigcBackgroundImageGenerateTask.getImageList().iterator();
                while (it.hasNext()) {
                    List<String> urls = it.next().getUrls();
                    if (urls != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls)) != null) {
                        arrayList.add(objFirstOrNull);
                    }
                }
                return arrayList;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean LJIIL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (((LinkedHashMap) this.LJIIIIZZ).get(url) != null) {
            return true;
        }
        File file = new File(C0HJU.LIZ(C1621630sBy.LJI()), "pixel_loop_sticker");
        String strLJIIIZ = LJIIIZ(url);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file);
        sb.append('/');
        sb.append(strLJIIIZ);
        String strRelease = StringBuilderCache.release(sb);
        boolean zExists = new File(strRelease).exists();
        if (zExists) {
            this.LJIIIIZZ.put(url, strRelease);
        }
        return zExists;
    }

    public final void LIZIZ(long j, long j2) {
        if (((ArrayList) this.LJ).contains(Long.valueOf(j2))) {
            return;
        }
        this.LIZLLL.put(Long.valueOf(j2), Long.valueOf(j));
        ((ArrayList) this.LJ).add(Long.valueOf(j2));
        LIZJ();
    }

    public final void LIZ(long j, InterfaceC788330UpQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((LinkedHashMap) this.LIZJ).get(Long.valueOf(j)) == null) {
            this.LIZJ.put(Long.valueOf(j), new ArrayList());
        }
        List list = (List) ((LinkedHashMap) this.LIZJ).get(Long.valueOf(j));
        if (list != null && list.contains(listener)) {
            return;
        }
        List list2 = (List) ((LinkedHashMap) this.LIZJ).get(Long.valueOf(j));
        if (list2 == null) {
            return;
        }
        list2.add(listener);
    }

    public final void LJ(final List<String> urls, final InterfaceC1431290nEy interfaceC1431290nEy) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        final Ref.IntRef intRef = new Ref.IntRef();
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) urls;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = ((LinkedHashMap) this.LJIIIIZZ).get(str);
            if (obj != null) {
                arrayList.add(obj);
                int i = intRef.element + 1;
                intRef.element = i;
                if (i == arrayList2.size()) {
                    interfaceC1431290nEy.LIZ(arrayList);
                }
            } else {
                InterfaceC1431310nF0 interfaceC1431310nF0 = new InterfaceC1431310nF0() { // from class: X.0nEx
                    @Override // X.InterfaceC1431310nF0
                    public final void LIZ(String path) {
                        InterfaceC1431290nEy interfaceC1431290nEy2;
                        Intrinsics.checkNotNullParameter(path, "path");
                        if (path.length() > 0) {
                            arrayList.add(path);
                        }
                        Ref.IntRef intRef2 = intRef;
                        int i2 = intRef2.element + 1;
                        intRef2.element = i2;
                        if (i2 == urls.size() && (interfaceC1431290nEy2 = interfaceC1431290nEy) != null) {
                            interfaceC1431290nEy2.LIZ(arrayList);
                        }
                    }
                };
                if (str != null) {
                    File file = new File(C0HJU.LIZ(C1621630sBy.LJI()), "pixel_loop_sticker");
                    String strLJIIIZ = LJIIIZ(str);
                    if (LJIIL(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(file);
                        sb.append('/');
                        sb.append(strLJIIIZ);
                        String strRelease = StringBuilderCache.release(sb);
                        this.LJIIIIZZ.put(str, strRelease);
                        interfaceC1431310nF0.LIZ(strRelease);
                    } else if (this.LJIIIZ.containsKey(str)) {
                        List list = (List) ((LinkedHashMap) this.LJIIIZ).get(str);
                        if (list != null) {
                            list.add(interfaceC1431310nF0);
                        }
                    } else {
                        this.LJIIIZ.put(str, CollectionsKt__CollectionsKt.mutableListOf(interfaceC1431310nF0));
                        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
                        downloadTaskWith.url(str);
                        downloadTaskWith.name(strLJIIIZ);
                        downloadTaskWith.savePath(file.getPath());
                        downloadTaskWith.monitorScene("live_pixel_loop_sticker");
                        downloadTaskWith.addDownloadListener(hashCode(), this.LJIILJJIL, ListenerType.MAIN, false);
                        downloadTaskWith.download();
                    }
                }
            }
        }
    }

    public final void LJIILJJIL(Sticker sticker, String keyWord, String eventPage) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        long id = sticker.getId();
        this.LJIIL.put(Long.valueOf(id), Long.valueOf(SystemClock.elapsedRealtime()));
        this.LJIILIIL.put(Long.valueOf(id), keyWord);
        Disposable disposable2 = this.LJIIJJI;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIJJI) != null) {
            disposable.dispose();
        }
        Long value = LiveEffectSettings.LIVE_FACE_STICKER_EFFECTIVELY_USE_TIME.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJIIJJI = Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS45S2100000_30(sticker, keyWord, eventPage, 0), 363), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(80), 363));
    }

    public final void LIZLLL(final long j, String keyword, String modelKeyword, String modelReqKey, final InterfaceC788350UpS interfaceC788350UpS) {
        List<Long> list;
        final boolean z = true;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(modelKeyword, "modelKeyword");
        Intrinsics.checkNotNullParameter(modelReqKey, "modelReqKey");
        C788310UpO c788310UpO = (C788310UpO) ((LinkedHashMap) this.LIZIZ).get(Long.valueOf(j));
        if (c788310UpO != null && (list = c788310UpO.LIZIZ) != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(" has running tasks, fail to commit new task");
            ALogger.e("LiveEffectAigcTaskManager", StringBuilderCache.release(sb));
            return;
        }
        Observable<C1430760nE7<CommitAigcBackgroundImageGenerateTaskResponse, Extra>> observableCommitAigcBackgroundImageGenerateTask = ((LiveEffectApi) LiveClient.get().getService(LiveEffectApi.class)).commitAigcBackgroundImageGenerateTask(j, keyword, modelKeyword, modelReqKey);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableCommitAigcBackgroundImageGenerateTask.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C1430760nE7<CommitAigcBackgroundImageGenerateTaskResponse, Extra>, Unit>() { // from class: com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager$commitEffectAigcTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1430760nE7<CommitAigcBackgroundImageGenerateTaskResponse, Extra> c1430760nE7) {
                C1430760nE7<CommitAigcBackgroundImageGenerateTaskResponse, Extra> c1430760nE72 = c1430760nE7;
                if (c1430760nE72.statusCode == 0) {
                    AigcBackgroundImageGenerateTask task = c1430760nE72.data.getTask();
                    if (((LinkedHashMap) this.this$0.LIZIZ).get(Long.valueOf(j)) == null) {
                        this.this$0.LIZIZ.put(Long.valueOf(j), new C788310UpO(MapsKt__MapsKt.emptyMap()));
                    }
                    C788310UpO c788310UpO2 = (C788310UpO) ((LinkedHashMap) this.this$0.LIZIZ).get(Long.valueOf(j));
                    if (c788310UpO2 != null) {
                        c788310UpO2.LIZ(task.getTaskID(), task);
                    }
                    InterfaceC788350UpS interfaceC788350UpS2 = interfaceC788350UpS;
                    if (interfaceC788350UpS2 != null) {
                        interfaceC788350UpS2.LIZ(c1430760nE72.data.getTask());
                    }
                    if (z) {
                        this.this$0.LIZIZ(j, task.getTaskID());
                    }
                } else {
                    InterfaceC788350UpS interfaceC788350UpS3 = interfaceC788350UpS;
                    if (interfaceC788350UpS3 != null) {
                        interfaceC788350UpS3.onFail();
                    }
                }
                return Unit.INSTANCE;
            }
        }, 363), new AConsumerS117S0100000_30((Function1) new ALambdaS903S0100000_19(interfaceC788350UpS, 25), 363)), this.LIZ);
    }
}
