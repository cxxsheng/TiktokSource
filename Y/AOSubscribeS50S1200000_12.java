package Y;

import X.AbstractC594302Di;
import X.C0GU1;
import X.C0L9D;
import X.C0L9M;
import X.C21629519e6;
import X.C410370FwG;
import X.C413780G4f;
import X.C421910GZm;
import X.C503050JhM;
import X.C515580K3t;
import X.C594202Dh;
import X.C594402Dj;
import X.InterfaceC1760420vnp;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.social.AbsolutePosition;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.services.social.StickerTextConfig;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import com.ss.android.ugc.aweme.social.music.MusicVideoEditGenerator;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FaceDetection;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult;
import com.ss.android.ugc.aweme.xray.frame.face_detect.PointF;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.algorithm.VEBachFaceDetectParam;
import com.ss.android.vesdk.algorithm.VEBachFaceDetectResult;
import com.ss.android.vesdk.algorithm.VEScanResult;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.MusicImageBeatsStruct;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes5.dex */
public class AOSubscribeS50S1200000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS50S1200000_12 aOSubscribeS50S1200000_12, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SPILoadTask sPILoadTaskLoadService = Hive.INSTANCE.loadService(IExternalService.class);
        final DownloadImageAndMusicHelper downloadImageAndMusicHelper = (DownloadImageAndMusicHelper) aOSubscribeS50S1200000_12.l1;
        final List list = (List) aOSubscribeS50S1200000_12.l2;
        final String str = aOSubscribeS50S1200000_12.s0;
        sPILoadTaskLoadService.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0KtH
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str2) {
                final DownloadImageAndMusicHelper downloadImageAndMusicHelper2 = downloadImageAndMusicHelper;
                Activity activity = downloadImageAndMusicHelper2.LIZ;
                final List<List<String>> list2 = list;
                final ObservableEmitter<String> observableEmitter = it;
                final String str3 = str;
                ((IExternalService) obj).asyncService(activity, "", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper$convertImgListToMp4$1$1$1
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onDismiss() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onFailed() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onOK() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        MusicImageBeatsStruct musicImageBeatsStruct;
                        MusicImageBeatsStruct musicImageBeatsStruct2;
                        ImageUrlStruct imageUrlStruct;
                        Intrinsics.checkNotNullParameter(service, "service");
                        List<List<String>> list3 = list2;
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it2 = list3.iterator();
                        while (it2.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (List) it2.next());
                        }
                        downloadImageAndMusicHelper2.getClass();
                        if (!C410370FwG.LIZ(arrayList)) {
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                if (!FileUtils.LIZ((String) it3.next())) {
                                }
                            }
                            String str4 = null;
                            if (C21629519e6.LJJJJZI(downloadImageAndMusicHelper2.LIZIZ) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().getCanSaveLivePhotoAsVideo()) {
                                List<ImageUrlStruct> list4 = downloadImageAndMusicHelper2.LIZIZ.images;
                                if (list4 != null && (imageUrlStruct = list4.get(0)) != null && imageUrlStruct.livePhotoType == 2) {
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it4 = arrayList.iterator();
                                    while (it4.hasNext()) {
                                        Object next = it4.next();
                                        if (!FileAdapterUtils.LJIJ((String) next, true)) {
                                            arrayList2.add(next);
                                        }
                                    }
                                    arrayList = arrayList2;
                                }
                                IStoryService iStoryServiceStoryService = service.uiService().storyService();
                                Activity activity2 = downloadImageAndMusicHelper2.LIZ;
                                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                                Music music = downloadImageAndMusicHelper2.LIZIZ.getMusic();
                                String str5 = str3;
                                final ObservableEmitter<String> observableEmitter2 = observableEmitter;
                                iStoryServiceStoryService.convertSingleLivePhotoToMp4UseMusicUrl(activity2, (LifecycleOwner) activity2, arrayList, music, false, true, str5, new Function1<File, Unit>() { // from class: com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper$convertImgListToMp4$1$1$1$onLoad$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(File file) {
                                        String path;
                                        File file2 = file;
                                        if (file2 != null && file2.exists()) {
                                            observableEmitter2.onNext(file2.getPath());
                                            observableEmitter2.onComplete();
                                        } else {
                                            ObservableEmitter<String> observableEmitter3 = observableEmitter2;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("file not exists! file:");
                                            if (file2 != null) {
                                                path = file2.getPath();
                                            } else {
                                                path = null;
                                            }
                                            sb.append(path);
                                            observableEmitter3.onError(new Throwable(StringBuilderCache.release(sb)));
                                            observableEmitter2.onComplete();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                return;
                            }
                            if (PhotosService.LIZIZ.LJJJ().isSlides(downloadImageAndMusicHelper2.LIZIZ)) {
                                List<List<String>> list5 = list2;
                                List<String> arrayList3 = new ArrayList<>();
                                Iterator<T> it5 = list5.iterator();
                                while (it5.hasNext()) {
                                    List list6 = (List) it5.next();
                                    if (list6.size() > 1) {
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj2 : list6) {
                                            if (!FileAdapterUtils.LJIJ((String) obj2, true)) {
                                                arrayList4.add(obj2);
                                            }
                                        }
                                        list6 = arrayList4;
                                    }
                                    CollectionsKt__MutableCollectionsKt.addAll(arrayList3, list6);
                                }
                                IStoryService iStoryServiceStoryService2 = service.uiService().storyService();
                                Activity activity3 = downloadImageAndMusicHelper2.LIZ;
                                Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                                LifecycleOwner lifecycleOwner = (LifecycleOwner) activity3;
                                Music music2 = downloadImageAndMusicHelper2.LIZIZ.getMusic();
                                Aweme aweme = downloadImageAndMusicHelper2.LIZIZ;
                                boolean z = aweme.isImageBeat;
                                Music music3 = aweme.getMusic();
                                if (music3 != null && (musicImageBeatsStruct2 = music3.musicImageBeats) != null) {
                                    str4 = musicImageBeatsStruct2.musicImageBeatsRaw;
                                }
                                final ObservableEmitter<String> observableEmitter3 = observableEmitter;
                                iStoryServiceStoryService2.convertSlidesListToMp4UseMusicUrl(activity3, lifecycleOwner, arrayList3, music2, false, z, str4, true, new Function1<File, Unit>() { // from class: com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper$convertImgListToMp4$1$1$1$onLoad$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(File file) {
                                        File file2 = file;
                                        if (file2 != null && file2.exists()) {
                                            observableEmitter3.onNext(file2.getPath());
                                            observableEmitter3.onComplete();
                                        } else {
                                            observableEmitter3.onError(new Throwable(""));
                                            observableEmitter3.onComplete();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                return;
                            }
                            IStoryService iStoryServiceStoryService3 = service.uiService().storyService();
                            Activity activity4 = downloadImageAndMusicHelper2.LIZ;
                            Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) activity4;
                            Music music4 = downloadImageAndMusicHelper2.LIZIZ.getMusic();
                            Aweme aweme2 = downloadImageAndMusicHelper2.LIZIZ;
                            boolean z2 = aweme2.isImageBeat;
                            Music music5 = aweme2.getMusic();
                            if (music5 != null && (musicImageBeatsStruct = music5.musicImageBeats) != null) {
                                str4 = musicImageBeatsStruct.musicImageBeatsRaw;
                            }
                            final ObservableEmitter<String> observableEmitter4 = observableEmitter;
                            iStoryServiceStoryService3.convertImgListToMp4UseMusicUrl(activity4, lifecycleOwner2, arrayList, music4, false, z2, str4, true, new Function1<File, Unit>() { // from class: com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper$convertImgListToMp4$1$1$1$onLoad$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(File file) {
                                    File file2 = file;
                                    if (file2 != null && file2.exists()) {
                                        observableEmitter4.onNext(file2.getPath());
                                        observableEmitter4.onComplete();
                                    } else {
                                        observableEmitter4.onError(new Throwable(""));
                                        observableEmitter4.onComplete();
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            return;
                        }
                        observableEmitter.onError(new Throwable("images file not exist!"));
                        observableEmitter.onComplete();
                    }
                });
            }
        }).requireByUser("convertImgListToMp4");
    }

    public static final void subscribe$3(AOSubscribeS50S1200000_12 aOSubscribeS50S1200000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (com.ss.android.ugc.tools.utils.FileUtils.LIZJ(aOSubscribeS50S1200000_12.s0)) {
            Bitmap bitmapLIZ = C421910GZm.LIZ(((Number) ((Pair) aOSubscribeS50S1200000_12.l1).getFirst()).intValue(), new File(aOSubscribeS50S1200000_12.s0));
            Intrinsics.checkNotNull(bitmapLIZ);
            it.onNext(new C503050JhM(bitmapLIZ, ((PreviewFrameConfig.TaskFrom) aOSubscribeS50S1200000_12.l2).name()));
        }
    }

    public static final void subscribe$2(AOSubscribeS50S1200000_12 aOSubscribeS50S1200000_12, ObservableEmitter it) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.isEmpty(((MusicVideoEditGenerator) aOSubscribeS50S1200000_12.l1).LIZJ.getLrcUrl()) && ((TextUtils.equals("0", ((MusicVideoEditGenerator) aOSubscribeS50S1200000_12.l1).LIZJ.getBindChallengeId()) || TextUtils.isEmpty(((MusicVideoEditGenerator) aOSubscribeS50S1200000_12.l1).LIZJ.getBindChallengeId())) && !TextUtils.isEmpty(aOSubscribeS50S1200000_12.s0))) {
            AbsolutePosition absolutePosition = new AbsolutePosition(0.5f, 0.7f);
            int i = ((MusicVideoEditGenerator) aOSubscribeS50S1200000_12.l1).LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aOSubscribeS50S1200000_12.s0);
            sb.append(' ');
            listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(new GenerateStickerConfig(absolutePosition, 0.0f, 1.0f, 0, 0.0f, 0.0f, i, true, new StickerTextConfig(StringBuilderCache.release(sb), UnitUtils.px2sp(UnitUtils.dp2px(24.0d)), -1, "", false, (List) aOSubscribeS50S1200000_12.l2, 1.0f), null, null, null, false, null, 0, null));
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        it.onNext(listEmptyList);
        it.onComplete();
    }

    public static final void subscribe$4(AOSubscribeS50S1200000_12 aOSubscribeS50S1200000_12, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            VEUtils.VEVideoFileInfo vEVideoFileInfo = VEUtils.getVEVideoFileInfo(aOSubscribeS50S1200000_12.s0);
            if (vEVideoFileInfo != null) {
                AbstractC594302Di abstractC594302Di = (AbstractC594302Di) aOSubscribeS50S1200000_12.l1;
                if (abstractC594302Di instanceof C594402Dj) {
                    long j = vEVideoFileInfo.duration;
                    ((C594402Dj) abstractC594302Di).getClass();
                    LongRange longRangeUntil = RangesKt___RangesKt.until(0, j);
                    ArrayList arrayList = new ArrayList();
                    Iterator<Long> it = longRangeUntil.iterator();
                    while (it.hasNext()) {
                        Long next = it.next();
                        if (next.longValue() % 0 == 0) {
                            arrayList.add(next);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Integer.valueOf((int) ((Number) it2.next()).longValue()));
                    }
                    int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
                    C515580K3t c515580K3t = (C515580K3t) aOSubscribeS50S1200000_12.l2;
                    String str = aOSubscribeS50S1200000_12.s0;
                    c515580K3t.getClass();
                    final Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = intArray.length;
                    final ArrayList arrayList3 = new ArrayList();
                    VEUtils.getVideoFrames(str, intArray, vEVideoFileInfo.width / 4, vEVideoFileInfo.height / 4, true, true, new InterfaceC1760420vnp() { // from class: X.0w4t
                        @Override // X.InterfaceC1760420vnp
                        public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                            Buffer bufferPosition;
                            if (emitter.isDisposed()) {
                                return false;
                            }
                            Ref.IntRef intRef2 = intRef;
                            intRef2.element--;
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            if (byteBuffer != null && (bufferPosition = byteBuffer.position(0)) != null) {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(bufferPosition);
                            }
                            VEBachFaceDetectParam vEBachFaceDetectParam = new VEBachFaceDetectParam();
                            vEBachFaceDetectParam.bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                            System.currentTimeMillis();
                            List<VEScanResult> listScanPicture = VEUtils.scanPicture(vEBachFaceDetectParam);
                            Intrinsics.checkNotNullExpressionValue(listScanPicture, "scanPicture(...)");
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listScanPicture, 10));
                            for (VEScanResult vEScanResult : listScanPicture) {
                                Intrinsics.checkNotNull(vEScanResult, "null cannot be cast to non-null type com.ss.android.vesdk.algorithm.VEBachFaceDetectResult");
                                List<C699010RNg> points = ((VEBachFaceDetectResult) vEScanResult).getPoints();
                                Intrinsics.checkNotNullExpressionValue(points, "getPoints(...)");
                                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(points, 10));
                                for (C699010RNg c699010RNg : points) {
                                    arrayList5.add(new PointF((float) c699010RNg.LIZ, (float) c699010RNg.LIZIZ));
                                }
                                arrayList4.add(new FaceDetection(arrayList5));
                            }
                            arrayList3.add(new FrameFaceResult(i3, i, i2, arrayList4));
                            if (intRef.element == 0) {
                                emitter.onNext(arrayList3);
                                emitter.onComplete();
                            }
                            if (intRef.element == 0) {
                                return false;
                            }
                            return true;
                        }
                    }, true);
                } else if (abstractC594302Di instanceof C594202Dh) {
                    C515580K3t c515580K3t2 = (C515580K3t) aOSubscribeS50S1200000_12.l2;
                    String str2 = aOSubscribeS50S1200000_12.s0;
                    List listLIZ = C594202Dh.LIZ((C594202Dh) abstractC594302Di);
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                    Iterator it3 = listLIZ.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(Integer.valueOf((int) ((Number) it3.next()).longValue()));
                    }
                    int[] intArray2 = CollectionsKt___CollectionsKt.toIntArray(arrayList4);
                    c515580K3t2.getClass();
                    C515580K3t.LIZIZ(str2, vEVideoFileInfo, intArray2, emitter);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                emitter.onComplete();
                return;
            }
            throw new IllegalStateException("Failed to get video info");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xra.fra2.face_detect.FaceRecognitionServiceImpl$detectFacesInVideo$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [X.0L9T] */
    public static final void subscribe$1(AOSubscribeS50S1200000_12 aOSubscribeS50S1200000_12, final ObservableEmitter emitter) {
        C0GU1 c0gu1LIZIZ;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0L9M c0l9m = ((StoryServiceImpl) aOSubscribeS50S1200000_12.l1).LJII.get(aOSubscribeS50S1200000_12.s0);
        if (c0l9m == null) {
            StoryServiceImpl storyServiceImpl = (StoryServiceImpl) aOSubscribeS50S1200000_12.l1;
            ConcurrentHashMap<String, C0L9M> concurrentHashMap = storyServiceImpl.LJII;
            String str = aOSubscribeS50S1200000_12.s0;
            synchronized (concurrentHashMap) {
                c0l9m = storyServiceImpl.LJII.get(str);
                if (c0l9m == null) {
                    c0l9m = new C0L9M(str, new Object() { // from class: X.0L9T
                    }, System.currentTimeMillis());
                    storyServiceImpl.LJII.put(str, c0l9m);
                }
            }
        } else {
            C0L9M c0l9m2 = c0l9m;
            if (System.currentTimeMillis() - c0l9m2.LJ >= 65000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("newStyle go get fresh style, cause since last fetch time past=");
                sb.append(System.currentTimeMillis() - c0l9m2.LJ);
                C0L9D.LIZJ(StringBuilderCache.release(sb));
            } else {
                while (c0l9m2.LIZIZ == 1) {
                    synchronized (c0l9m2.LIZLLL) {
                        C0L9D.LIZJ("newStyle in waiting");
                        c0l9m2.LIZLLL.wait(10L);
                    }
                }
                if (c0l9m2.LIZIZ == 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("newStyle use last fetching resource!!!! path=");
                    String str2 = c0l9m2.LIZJ;
                    Intrinsics.checkNotNull(str2);
                    sb2.append(str2);
                    C0L9D.LIZJ(StringBuilderCache.release(sb2));
                    String str3 = c0l9m2.LIZJ;
                    Intrinsics.checkNotNull(str3);
                    emitter.onNext(str3);
                    emitter.onComplete();
                    return;
                }
                C0L9D.LIZJ("newStyle go get fresh style cause last fetch failed");
            }
        }
        final C0L9M c0l9m3 = c0l9m;
        c0l9m3.LIZIZ = 1;
        c0l9m3.LJ = System.currentTimeMillis();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = c0l9m3.LJ;
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(0, "stream-edit-new-style", "begin");
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(0, "net-req", "begin");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start effectId=");
        sb3.append(aOSubscribeS50S1200000_12.s0);
        C0L9D.LIZ(StringBuilderCache.release(sb3));
        if (((StoryServiceImpl) aOSubscribeS50S1200000_12.l1).LJFF == null) {
            StoryServiceImpl storyServiceImpl2 = (StoryServiceImpl) aOSubscribeS50S1200000_12.l1;
            if (StoryOptimizeSwitch.LJII()) {
                c0gu1LIZIZ = EffectPlatformExtension.LIZLLL();
            } else {
                c0gu1LIZIZ = EffectPlatformExtension.LIZIZ((Context) aOSubscribeS50S1200000_12.l2, true, null);
            }
            storyServiceImpl2.LJFF = c0gu1LIZIZ;
        }
        C0GU1 c0gu1 = ((StoryServiceImpl) aOSubscribeS50S1200000_12.l1).LJFF;
        if (c0gu1 != null) {
            final StoryServiceImpl storyServiceImpl3 = (StoryServiceImpl) aOSubscribeS50S1200000_12.l1;
            String str4 = storyServiceImpl3.LJ;
            final String str5 = aOSubscribeS50S1200000_12.s0;
            C413780G4f.LJFF(new IFetchEffectChannelListener() { // from class: X.0L9J
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult exceptionResult) {
                    C0L9M c0l9m4 = c0l9m3;
                    synchronized (c0l9m4.LIZLLL) {
                        c0l9m4.LIZIZ = 3;
                        c0l9m4.LIZLLL.notifyAll();
                    }
                    C0L9D.LIZ("getEffectUnzipPath combineFetchListOrCache failed");
                    emitter.onNext("");
                    emitter.onComplete();
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    final EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                    if (StoryOptimizeSwitch.LJI()) {
                        Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
                        AVEditOptUtil$Companion$avEditOptimizer$2$1 aVEditOptUtil$Companion$avEditOptimizer$2$1LIZ = C0L9S.LIZ();
                        final StoryServiceImpl storyServiceImpl4 = storyServiceImpl3;
                        final Ref.LongRef longRef2 = longRef;
                        final String str6 = str5;
                        final ObservableEmitter<String> observableEmitter = emitter;
                        final C0L9M c0l9m4 = c0l9m3;
                        aVEditOptUtil$Companion$avEditOptimizer$2$1LIZ.LIZLLL(new Runnable() { // from class: X.0L9P
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0L9D.LIZIZ("async handle handleEffectFetchListResponse");
                                StoryServiceImpl storyServiceImpl5 = storyServiceImpl4;
                                long j = longRef2.element;
                                EffectChannelResponse effectChannelResponse3 = effectChannelResponse2;
                                String str7 = str6;
                                ObservableEmitter<String> observableEmitter2 = observableEmitter;
                                Intrinsics.checkNotNull(observableEmitter2);
                                storyServiceImpl5.LIZJ(j, effectChannelResponse3, str7, observableEmitter2, c0l9m4);
                            }
                        });
                        return;
                    }
                    StoryServiceImpl storyServiceImpl5 = storyServiceImpl3;
                    long j = longRef.element;
                    String str7 = str5;
                    ObservableEmitter<String> observableEmitter2 = emitter;
                    Intrinsics.checkNotNull(observableEmitter2);
                    storyServiceImpl5.LIZJ(j, effectChannelResponse2, str7, observableEmitter2, c0l9m3);
                }
            }, c0gu1, str4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS50S1200000_12(Object obj, DownloadImageAndMusicHelper downloadImageAndMusicHelper, List<? extends List<String>> list, String str) {
        this.$t = str;
        this.l1 = obj;
        this.l2 = downloadImageAndMusicHelper;
        this.s0 = list;
    }
}
