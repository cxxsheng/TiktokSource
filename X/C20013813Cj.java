package X;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.controller.PreloadDoneCheckExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotosPreloadCountExperiment;
import com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotosPreloadExperiment;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.ClickPreloadExp;
import com.ss.android.ugc.aweme.video.PreloadScene;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.experiment.PreloadPromptExp;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20013813Cj {
    public boolean LIZ;
    public PreloadStrategyConfig LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final InterfaceC1969607gp LJFF;
    public final PreloadStrategyConfig LJI;
    public Pair<String, String> LJII;

    public final void LIZ(String str, boolean z) {
        Video video;
        VideoUrlModel playAddr;
        String sourceId;
        InterfaceC1969607gp interfaceC1969607gp = this.LJFF;
        if (interfaceC1969607gp != null) {
            PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) interfaceC1969607gp;
            Aweme aweme = playerControllerV2.i.LJIILIIL;
            if (aweme != null && (video = aweme.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
                if (!z) {
                    sourceId = playAddr.getBitRatedRatioUri();
                } else {
                    sourceId = playAddr.getSourceId();
                }
                if (Intrinsics.areEqual(str, sourceId)) {
                    playerControllerV2.LJJIJLIJ(new AbstractC19892712le() { // from class: X.12ln
                        {
                            ((Boolean) PreloadDoneCheckExp.LIZ.getValue()).booleanValue();
                        }
                    }, false);
                    return;
                }
            }
            playerControllerV2.LJJIJLIJ(new AbstractC19892712le() { // from class: X.12lc
                {
                    PlayerHelper.LIZ.getClass();
                    ((Boolean) PlayerHelper.LJFF.getValue()).booleanValue();
                }
            }, false);
        }
    }

    public C20013813Cj(InterfaceC1969607gp interfaceC1969607gp, C19891112lO c19891112lO, PreloadStrategyConfig preloadStrategyConfig) {
        this.LJFF = interfaceC1969607gp;
        this.LJI = preloadStrategyConfig;
        if (interfaceC1969607gp != null && preloadStrategyConfig != null && preloadStrategyConfig.isEnableBufferPreload() && c19891112lO != null) {
            c19891112lO.LJIIJ = true;
        }
    }

    public static void LIZJ(List list, PreloadStrategyConfig preloadStrategyConfig, final int i, final PreloadScene preloadScene, long j, long j2) {
        boolean z;
        InterfaceC702602hx preloadStrategy = C01VX.LIZ().getConfig().getVideoPreloaderManagerConfig().getPreloadStrategy();
        if (preloadStrategyConfig != null) {
            final List listEmptyList = Collections.emptyList();
            Iterator<PreloadTask> it = preloadStrategyConfig.getTasks().iterator();
            while (true) {
                if (it.hasNext()) {
                    PreloadTask next = it.next();
                    if (!next.alreadyPreload && preloadStrategy != null) {
                        int iLIZ = preloadStrategy.LIZ(next.progress, j, j2);
                        if (iLIZ == -1) {
                            z = true;
                            break;
                        } else if (iLIZ == 1) {
                            if (listEmptyList.isEmpty()) {
                                listEmptyList = new ArrayList();
                            }
                            listEmptyList.add(next);
                            next.alreadyPreload = true;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
            }
            IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
            if (z) {
                if (iVideoPreloadManagerLIZ != null) {
                    iVideoPreloadManagerLIZ.cancelAll();
                }
                Iterator<PreloadTask> it2 = preloadStrategyConfig.getTasks().iterator();
                while (it2.hasNext()) {
                    it2.next().alreadyPreload = false;
                }
                return;
            }
            if (!listEmptyList.isEmpty() && !ListUtils.isEmpty(list)) {
                final ArrayList arrayList = new ArrayList(list);
                if (preloadScene == PreloadScene.Click && ((Boolean) ClickPreloadExp.LIZIZ.getValue()).booleanValue()) {
                    listEmptyList = (List) ClickPreloadExp.LIZ.getValue();
                }
                C335301Bs.LIZ.getClass();
                int i2 = C335301Bs.LIZIZ;
                if (i2 != 1 && i2 != 2) {
                    C13S7.LJIILJJIL(preloadScene, i, arrayList, listEmptyList);
                } else {
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.13Cl
                        @Override // java.lang.Runnable
                        public final void run() {
                            C13S7.LJIILJJIL(preloadScene, i, arrayList, listEmptyList);
                        }
                    });
                }
            }
        }
    }

    public final void LIZIZ(boolean z, String str, long j, long j2, AbstractFeedAdapter abstractFeedAdapter, int i, PreloadScene preloadScene) {
        boolean z2;
        String sourceId;
        PreloadStrategyConfig preloadStrategyConfig;
        VideoUrlModel videoUrlModel;
        Video video;
        PreloadStrategyConfig preloadStrategyConfig2 = this.LJI;
        int i2 = 0;
        if (preloadStrategyConfig2 != null && preloadStrategyConfig2.isEnableBufferPreload()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C20058113Tk.LJIIIZ() && !z2) {
            if (j == j2) {
                if (z) {
                    LIZ(str, z);
                    return;
                } else {
                    if (j <= 0) {
                        return;
                    }
                    LIZ(str, z);
                    return;
                }
            }
            return;
        }
        if (j > 0) {
            if (z2) {
                return;
            }
            if (j == j2) {
                LIZ(str, z);
            }
        }
        Aweme item = abstractFeedAdapter.getItem(i);
        if (item == null) {
            return;
        }
        Pair<String, String> pair = this.LJII;
        if (PlayerSettingCenter.INSTANCE.getEnableOddOpt() && pair != null && TextUtils.equals((CharSequence) pair.first, item.getAid())) {
            sourceId = (String) pair.second;
        } else {
            sourceId = null;
        }
        if (TextUtils.isEmpty(sourceId)) {
            if (!item.isVS()) {
                if (item.getVideo() == null || (video = item.getVideo()) == null) {
                    return;
                }
                if (ABManager.getInstance().getBooleanValue(true, "h265_play_addr_policy_unify", 31744, true)) {
                    videoUrlModel = C13S7.LJI(video);
                } else {
                    videoUrlModel = video.getProperPlayAddr();
                }
                if (videoUrlModel == null || TextUtils.isEmpty(str)) {
                    return;
                }
            } else {
                videoUrlModel = new VideoUrlModel();
                videoUrlModel.setSourceId(item.getAid());
            }
            if (!z) {
                sourceId = videoUrlModel.getBitRatedRatioUri();
            } else {
                sourceId = videoUrlModel.getSourceId();
            }
        }
        if (!TextUtils.equals(str, sourceId)) {
            return;
        }
        this.LJII = new Pair<>(item.getAid(), sourceId);
        if (!TextUtils.equals(sourceId, this.LIZJ)) {
            this.LJ = false;
            this.LIZLLL = true;
            this.LIZJ = sourceId;
            this.LIZ = false;
            PreloadStrategyConfig preloadStrategyConfig3 = this.LIZIZ;
            if (preloadStrategyConfig3 != null) {
                preloadStrategyConfig3.clearFlag();
            }
        } else {
            this.LIZLLL = false;
            this.LIZ = true;
        }
        if (j2 == j && !this.LJ) {
            this.LJ = true;
            item.getAid();
        }
        if (this.LIZLLL) {
            List<PreloadStrategyConfig> smartPreloadStrategyExperimentValue = SmartFeedPreloadService.instance().getSmartPreloadStrategyExperimentValue();
            if (smartPreloadStrategyExperimentValue != null && smartPreloadStrategyExperimentValue.size() > 0) {
                long jMin = Math.min(Math.max(Math.max(smartPreloadStrategyExperimentValue.get(0).getNetworkLower(), 0L), C20049013Px.LIZLLL()), Math.min(smartPreloadStrategyExperimentValue.get(smartPreloadStrategyExperimentValue.size() - 1).getNetworkUpper(), 25000L));
                Iterator<PreloadStrategyConfig> it = smartPreloadStrategyExperimentValue.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    PreloadStrategyConfig next = it.next();
                    if (next != null && jMin >= next.getNetworkLower() && jMin <= next.getNetworkUpper()) {
                        this.LIZIZ = next;
                        break;
                    }
                }
            } else {
                this.LIZIZ = SmartFeedPreloadService.instance().getCurrentSmartPreloadStrategyConfig();
            }
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = this.LJI;
        }
        if (((C01F1) PreloadPromptExp.LIZIZ.getValue()).LIZ() && !this.LIZ && (preloadStrategyConfig = this.LIZIZ) != null) {
            preloadStrategyConfig.clearFlag();
        }
        LIZJ(abstractFeedAdapter.getItems(), this.LIZIZ, i, preloadScene, j, j2);
        List<Aweme> awemeList = abstractFeedAdapter.getItems();
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        FeedPhotosPreloadExperiment.LIZ.getClass();
        if (!((Boolean) FeedPhotosPreloadExperiment.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        Aweme[] awemeArr = new Aweme[5];
        do {
            int i3 = i + 1 + i2;
            if (i3 < awemeList.size()) {
                awemeArr[i2] = awemeList.get(i3);
            }
            i2++;
        } while (i2 < 5);
        final List list = ArraysKt___ArraysKt.toList(awemeArr);
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0dzQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                List listLJFF;
                String str2;
                List<String> list2;
                String str3;
                for (final Aweme aweme : list) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("item : ");
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    StringBuilderCache.release(sb);
                    if (aweme != null && (listLJFF = HorizonPhotoUrlSelector.LJFF(aweme)) != null) {
                        if (((Number) FeedPhotosPreloadCountExperiment.LIZ.getValue()).intValue() > 1) {
                            Iterator it2 = listLJFF.iterator();
                            while (it2.hasNext()) {
                                List<String> list3 = ((ImageUrlStruct) it2.next()).urlList;
                                if (list3 != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                                    FrescoHelper.LJIJI(str2, new BaseRequestListener() { // from class: X.0NFv
                                        public long LIZ;

                                        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                                        public final void onRequestSuccess(ImageRequest imageRequest, String str4, boolean z3) {
                                            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZ;
                                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                            eventMapBuilderNewBuilder.appendParam("success", 1);
                                            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                                            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
                                            eventMapBuilderNewBuilder.appendParam("enter_from", "preload");
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_photo_loading_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotoPreloaderKt", "com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotoPreloaderKt$downloadImageInternal$1", "onRequestSuccess", "(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/String;Z)V", "0");
                                        }

                                        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                                        public final void onRequestStart(ImageRequest imageRequest, Object obj, String str4, boolean z3) {
                                            this.LIZ = SystemClock.elapsedRealtime();
                                        }

                                        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                                        public final void onRequestFailure(ImageRequest imageRequest, String str4, Throwable th, boolean z3) {
                                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                            eventMapBuilderNewBuilder.appendParam("duration", -1);
                                            eventMapBuilderNewBuilder.appendParam("success", 0);
                                            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                                            eventMapBuilderNewBuilder.appendParam("enter_from", "preload");
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_photo_loading_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotoPreloaderKt", "com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotoPreloaderKt$downloadImageInternal$1", "onRequestFailure", "(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/String;Ljava/lang/Throwable;Z)V", "0");
                                        }
                                    });
                                }
                            }
                        } else {
                            ImageUrlStruct imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull(listLJFF);
                            if (imageUrlStruct != null && (list2 = imageUrlStruct.urlList) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                                FrescoHelper.LJIJI(str3, new BaseRequestListener() { // from class: X.0NFv
                                    public long LIZ;

                                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                                    public final void onRequestSuccess(ImageRequest imageRequest, String str4, boolean z3) {
                                        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZ;
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("success", 1);
                                        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                                        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
                                        eventMapBuilderNewBuilder.appendParam("enter_from", "preload");
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_photo_loading_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotoPreloaderKt", "com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotoPreloaderKt$downloadImageInternal$1", "onRequestSuccess", "(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/String;Z)V", "0");
                                    }

                                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                                    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str4, boolean z3) {
                                        this.LIZ = SystemClock.elapsedRealtime();
                                    }

                                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                                    public final void onRequestFailure(ImageRequest imageRequest, String str4, Throwable th, boolean z3) {
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("duration", -1);
                                        eventMapBuilderNewBuilder.appendParam("success", 0);
                                        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                                        eventMapBuilderNewBuilder.appendParam("enter_from", "preload");
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_photo_loading_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotoPreloaderKt", "com.ss.android.ugc.aweme.feed.preload.photos.FeedPhotoPreloaderKt$downloadImageInternal$1", "onRequestFailure", "(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/String;Ljava/lang/Throwable;Z)V", "0");
                                    }
                                });
                            }
                        }
                    }
                }
            }
        });
    }
}
