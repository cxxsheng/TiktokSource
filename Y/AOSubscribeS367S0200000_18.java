package Y;

import X.C0HQ2;
import X.C0TU4;
import X.C0TVZ;
import X.C21442218oz;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C428620Gkb;
import X.C754190TbS;
import X.C754230TbW;
import X.C758240Thz;
import X.C758370TiC;
import X.C758400TiF;
import X.C758570TiW;
import X.InterfaceC744940T3x;
import X.InterfaceC754260TbZ;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.publish.PublishDataCoverPrefetchParamsSwitch;
import com.ss.android.ugc.aweme.publish.dataprefetch.task.CoverPrefetchTask;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniOriginFramesUploader;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniUploadException;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.tools.extract.CustomStickerExtractor;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.extract.infini.InfiniSlidesExtractor;
import com.ss.android.ugc.aweme.tools.extract.upload.ImageGroupFrameBean;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AOSubscribeS367S0200000_18 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C758570TiW> observableEmitter) throws InterruptedException {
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

    public static final void subscribe$3(AOSubscribeS367S0200000_18 aOSubscribeS367S0200000_18, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((InterfaceC744940T3x) aOSubscribeS367S0200000_18.l0).isImageEditMode() && ((InterfaceC744940T3x) aOSubscribeS367S0200000_18.l0).Jl() > 1) {
            ((InterfaceC744940T3x) aOSubscribeS367S0200000_18.l0).jm((EventMapBuilder) aOSubscribeS367S0200000_18.l1);
        }
        it.onNext((EventMapBuilder) aOSubscribeS367S0200000_18.l1);
    }

    public static final void subscribe$1(AOSubscribeS367S0200000_18 aOSubscribeS367S0200000_18, ObservableEmitter source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        C0TU4 c0tu4LIZ = UploadFrameExtractorHelper.LIZ(application, (CreationData) aOSubscribeS367S0200000_18.l0);
        if (!(c0tu4LIZ instanceof InfiniSlidesExtractor)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("extractor is ");
            Intrinsics.checkNotNull(c0tu4LIZ);
            sb.append(c0tu4LIZ.getClass().getCanonicalName());
            source.onError(new InfiniUploadException(10001, StringBuilderCache.release(sb)));
        }
        UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag start Task", false);
        ((InfiniOriginFramesUploader) aOSubscribeS367S0200000_18.l1).getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Task.call(new ACallableS53S0300000_18(source, (InfiniSlidesExtractor) c0tu4LIZ, taskCompletionSource, 0));
        Task task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        task.onSuccess(new AContinuationS185S0300000_18((InfiniOriginFramesUploader) aOSubscribeS367S0200000_18.l1, (CreationData) aOSubscribeS367S0200000_18.l0, source, 0));
    }

    public static final void subscribe$4(AOSubscribeS367S0200000_18 aOSubscribeS367S0200000_18, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final String str = ((StickerItemModel) aOSubscribeS367S0200000_18.l0).path;
        if (!FileUtils.LIZJ(str)) {
            emitter.onError(new IllegalStateException("File not exists"));
            return;
        }
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(str)).build(), (CustomStickerExtractor) aOSubscribeS367S0200000_18.l1);
        Intrinsics.checkNotNullExpressionValue(dataSourceFetchDecodedImage, "fetchDecodedImage(...)");
        final CustomStickerExtractor customStickerExtractor = (CustomStickerExtractor) aOSubscribeS367S0200000_18.l1;
        dataSourceFetchDecodedImage.subscribe(new DataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yqn
            @Override // com.facebook.datasource.DataSubscriber
            public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                emitter.onError(new IllegalStateException("fetchDecodedImage Error"));
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onFailure(DataSource<CloseableReference<CloseableImage>> dataSource) {
                emitter.onError(new IllegalStateException("fetchDecodedImage Error"));
            }

            @Override // com.facebook.datasource.DataSubscriber
            public final void onNewResult(DataSource<CloseableReference<CloseableImage>> dataSource) {
                CloseableReference<CloseableImage> result;
                CloseableImage closeableImage;
                int duration;
                Pair pair;
                int iMin;
                int iMin2;
                if (dataSource != null && (result = dataSource.getResult()) != null && (closeableImage = result.get()) != null) {
                    CustomStickerExtractor customStickerExtractor2 = customStickerExtractor;
                    ObservableEmitter<Void> observableEmitter = emitter;
                    String str2 = str;
                    if (closeableImage instanceof CloseableAnimatedImage) {
                        CloseableAnimatedImage closeableAnimatedImage = (CloseableAnimatedImage) closeableImage;
                        if (closeableAnimatedImage.getImageResult().getImage().getDuration() <= 0) {
                            duration = 1;
                        } else {
                            duration = closeableAnimatedImage.getImageResult().getImage().getDuration();
                        }
                        int frameCount = closeableAnimatedImage.getImageResult().getImage().getFrameCount();
                        int i = ((int) (frameCount / (duration / 1000))) * 2;
                        for (int i2 = 0; i2 < frameCount; i2 += i) {
                            C1889890zAe c1889890zAe = new C1889890zAe(new C1877610yqq(), new C1889860zAb(new C1890190zB8(), closeableAnimatedImage.getImageResult(), new Rect(0, 0, closeableAnimatedImage.getWidth(), closeableAnimatedImage.getHeight())));
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(closeableAnimatedImage.getWidth(), closeableAnimatedImage.getHeight(), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            c1889890zAe.LIZ(i2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            int width = closeableAnimatedImage.getWidth();
                            int height = closeableAnimatedImage.getHeight();
                            int i3 = ExtractFrameConfig.LIZ[1];
                            customStickerExtractor2.getClass();
                            if (width != 0 && height != 0) {
                                if (width > height) {
                                    iMin2 = Math.min(width, i3);
                                    iMin = (int) (((height * iMin2) * 1.0f) / width);
                                } else {
                                    iMin = Math.min(height, i3);
                                    iMin2 = (int) (((width * iMin) * 1.0f) / height);
                                }
                                pair = TuplesKt.to(Integer.valueOf(iMin2), Integer.valueOf(iMin));
                            } else {
                                pair = TuplesKt.to(Integer.valueOf(i3), Integer.valueOf(i3));
                            }
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), false);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(customStickerExtractor2.LJI);
                            sb.append("extract-frame-custom_sticker-");
                            sb.append(System.currentTimeMillis());
                            sb.append(".jpg");
                            C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, new File(StringBuilderCache.release(sb)));
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                        }
                        observableEmitter.onComplete();
                        return;
                    }
                    Intrinsics.checkNotNull(str2);
                    customStickerExtractor2.LJIIIIZZ(str2);
                    observableEmitter.onComplete();
                }
            }
        }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool());
    }

    public static final void subscribe$0(AOSubscribeS367S0200000_18 aOSubscribeS367S0200000_18, ObservableEmitter emitter) throws InterruptedException {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        for (InfiniPackData infiniPackData : CollectionsKt___CollectionsKt.take(((CreationData) aOSubscribeS367S0200000_18.l0).getEditorData().getPackData(), PublishDataCoverPrefetchParamsSwitch.LIZ().getMaxPackCount())) {
            C758240Thz c758240Thz = ((CoverPrefetchTask) aOSubscribeS367S0200000_18.l1).LJ.LIZ.get(infiniPackData.getUuid());
            if (c758240Thz == null) {
                c758240Thz = new C758240Thz(false, 3);
                ((CoverPrefetchTask) aOSubscribeS367S0200000_18.l1).LJ.LIZ.put(infiniPackData.getUuid(), c758240Thz);
                C758400TiF.LIZ(emitter, ((CoverPrefetchTask) aOSubscribeS367S0200000_18.l1).LJ);
            }
            C758370TiC c758370TiC = ((CoverPrefetchTask) aOSubscribeS367S0200000_18.l1).LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start extract pack cover, ");
            sb.append(infiniPackData.getUuid());
            c758370TiC.LIZ(StringBuilderCache.release(sb));
            String creationId = ((CreationData) aOSubscribeS367S0200000_18.l0).getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
            }
            Pair pairLIZ = C428620Gkb.LIZ(infiniPackData, creationId);
            C758370TiC c758370TiC2 = ((CoverPrefetchTask) aOSubscribeS367S0200000_18.l1).LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("extract pack cover ");
            sb2.append(((Boolean) pairLIZ.getFirst()).booleanValue());
            sb2.append(", ");
            sb2.append(infiniPackData.getUuid());
            sb2.append(", ");
            sb2.append((String) pairLIZ.getSecond());
            c758370TiC2.LIZ(StringBuilderCache.release(sb2));
            c758240Thz.LIZ.LIZIZ(pairLIZ);
            C758400TiF.LIZ(emitter, ((CoverPrefetchTask) aOSubscribeS367S0200000_18.l1).LJ);
            if (emitter.isDisposed()) {
                break;
            }
        }
        if (!emitter.isDisposed()) {
            emitter.onComplete();
        }
    }

    public static final void subscribe$2(AOSubscribeS367S0200000_18 aOSubscribeS367S0200000_18, final ObservableEmitter source) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag try zip", false);
        C0TVZ c0tvz = (C0TVZ) aOSubscribeS367S0200000_18.l0;
        if (c0tvz == null) {
            UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag zipping model == null", false);
            source.onError(new InfiniUploadException(10006, "the upload model is null"));
            return;
        }
        List<FrameItem> allFrames = c0tvz.LJ.getAllFrames();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slides_upload_task_tag zipping frames = ");
        sb.append(GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), allFrames));
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
        if (allFrames.isEmpty()) {
            source.onError(new InfiniUploadException(10007, "zipping the upload frame is empty"));
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (FrameItem frameItem : allFrames) {
            if (!FileUtils.LIZJ(frameItem.getPath())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("failed on InfiniSlidesUploadTask with extract file not exist videoId=");
                sb2.append(((C0TVZ) aOSubscribeS367S0200000_18.l0).LIZIZ);
                sb2.append(", dir:");
                sb2.append(frameItem.getPath());
                StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("file not exist ");
                sb3.append(frameItem.getPath());
                source.onError(new InfiniUploadException(10007, StringBuilderCache.release(sb3)));
            }
            arrayList.add(frameItem.getPath());
        }
        final C0TVZ c0tvz2 = (C0TVZ) aOSubscribeS367S0200000_18.l0;
        if (c0tvz2.LJII == 0) {
            if (!TextUtils.isEmpty(c0tvz2.LIZLLL)) {
                C0TVZ c0tvz3 = (C0TVZ) aOSubscribeS367S0200000_18.l0;
                String str2 = null;
                if (c0tvz3 != null) {
                    str = c0tvz3.LIZLLL;
                } else {
                    str = null;
                }
                if (new File(str).exists()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("slides_upload_task_tag zipping model.zipPath=");
                    C0TVZ c0tvz4 = (C0TVZ) aOSubscribeS367S0200000_18.l0;
                    if (c0tvz4 != null) {
                        str2 = c0tvz4.LIZLLL;
                    }
                    sb4.append(str2);
                    sb4.append(" file exists and upload directly");
                    UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb4), false);
                    C0TVZ c0tvz5 = (C0TVZ) aOSubscribeS367S0200000_18.l0;
                    Intrinsics.checkNotNull(c0tvz5);
                    source.onNext(c0tvz5);
                    return;
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("slides_upload_task_tag zipping size=");
            sb5.append(arrayList.size());
            sb5.append(" targetFiles=");
            sb5.append(arrayList);
            UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb5), false);
            C0TVZ c0tvz6 = (C0TVZ) aOSubscribeS367S0200000_18.l0;
            c0tvz6.LIZLLL = C0HQ2.LIZ(c0tvz6.LJ.getExtractFramesDir(), arrayList);
            String str3 = ((C0TVZ) aOSubscribeS367S0200000_18.l0).LIZLLL;
            if (str3 != null && FileUtils.LIZJ(str3)) {
                long length = new File(((C0TVZ) aOSubscribeS367S0200000_18.l0).LIZLLL).length();
                if (length < 100) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("failed on InfiniSlidesUploadTask with upload zip size==");
                    sb6.append(length);
                    sb6.append(" videoId=");
                    sb6.append(((C0TVZ) aOSubscribeS367S0200000_18.l0).LIZIZ);
                    StringBuilderCache.release(sb6);
                }
                UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag end zip", false);
                final C0TVZ c0tvz7 = (C0TVZ) aOSubscribeS367S0200000_18.l0;
                final UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) aOSubscribeS367S0200000_18.l1;
                if (!TextUtils.isEmpty(c0tvz7.LIZJ)) {
                    source.onNext(c0tvz7);
                    UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag post complete 2", false);
                    source.onComplete();
                    return;
                }
                try {
                    UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag try upload", false);
                    UploadImageConfig frameUploadConfig = uploadAuthKeyConfig.d;
                    Intrinsics.checkNotNullExpressionValue(frameUploadConfig, "frameUploadConfig");
                    UploadSettingConfig uploadSettingConfig = uploadAuthKeyConfig.b;
                    Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
                    final BDImageUploader bDImageUploaderLJ = C21442218oz.LJ(frameUploadConfig, uploadSettingConfig, "FramesUpload");
                    bDImageUploaderLJ.setListener(new BDImageUploaderListener() { // from class: X.0TbJ
                        @Override // com.ss.bduploader.BDImageUploaderListener
                        public final int imageUploadCheckNetState(int i, int i2) {
                            return C532740Ko9.LIZIZ("VideoFramesUploadService");
                        }

                        @Override // com.ss.bduploader.BDImageUploaderListener
                        public final void onLog(int i, int i2, String info) {
                            Intrinsics.checkNotNullParameter(info, "info");
                            C1G59.LJIILJJIL(C0GHI.LIZIZ, "ttmn", info);
                        }

                        @Override // com.ss.bduploader.BDImageUploaderListener
                        public final void onNotify(int i, long j, BDImageInfo info) {
                            Intrinsics.checkNotNullParameter(info, "info");
                            if (i != 0) {
                                if (i != 6) {
                                    if (i == 7) {
                                        long length2 = new File(c0tvz7.LIZLLL).length();
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("failed on InfiniSlidesUploadTask with upload zip file failed videoid=");
                                        sb7.append(c0tvz7.LIZIZ);
                                        sb7.append(", msg:");
                                        sb7.append(info.mErrorMsg);
                                        sb7.append(", code:");
                                        sb7.append(info.mErrorCode);
                                        sb7.append(", zip file size:");
                                        sb7.append(length2);
                                        StringBuilderCache.release(sb7);
                                        bDImageUploaderLJ.close();
                                        source.onError(new InfiniUploadException(10009, "upload zip file failed"));
                                        C1374160lkp.LIZJ();
                                        return;
                                    }
                                    return;
                                }
                                bDImageUploaderLJ.close();
                                UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag upload success", false);
                                C0TVZ c0tvz8 = c0tvz7;
                                c0tvz8.LIZJ = info.mImageTosKey;
                                source.onNext(c0tvz8);
                                UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag post complete 3", false);
                                source.onComplete();
                                C1374160lkp.LIZJ();
                                return;
                            }
                            UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag upload complete", false);
                            C1374160lkp.LIZJ();
                        }
                    });
                    bDImageUploaderLJ.setFilePath(1, new String[]{c0tvz7.LIZLLL});
                    bDImageUploaderLJ.setSliceThreshold(1073741824);
                    try {
                        bDImageUploaderLJ.start();
                        UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag start upload", false);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.inf57", "cviupta", "java/lang/Exception", ProfileManager.VERSION);
                        bDImageUploaderLJ.close();
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("failed on InfiniSlidesUploadTask with upload zip file exception step 1 videoId=");
                        sb7.append(c0tvz7.LIZIZ);
                        sb7.append(", msg:");
                        sb7.append(Log.getStackTraceString(e));
                        StringBuilderCache.release(sb7);
                        throw e;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.inf57", "cviupta", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("failed on InfiniSlidesUploadTask with upload zip file exception step 2 videoId=");
                    sb8.append(c0tvz7.LIZIZ);
                    sb8.append(", msg:");
                    sb8.append(Log.getStackTraceString(th));
                    StringBuilderCache.release(sb8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    source.onError(new Exception(th));
                    return;
                }
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("slides_upload_task_tag zipping the upload zipPath is empty ");
            sb9.append(((C0TVZ) aOSubscribeS367S0200000_18.l0).LIZLLL);
            sb9.append(", dir ");
            sb9.append(((C0TVZ) aOSubscribeS367S0200000_18.l0).LJ.getExtractFramesDir());
            UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb9), false);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("failed on InfiniSlidesUploadTask with upload zipPath is empty videoId=");
            sb10.append(((C0TVZ) aOSubscribeS367S0200000_18.l0).LIZIZ);
            sb10.append(", zipPath:");
            sb10.append(((C0TVZ) aOSubscribeS367S0200000_18.l0).LIZLLL);
            StringBuilderCache.release(sb10);
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("zip fail path ");
            sb11.append(((C0TVZ) aOSubscribeS367S0200000_18.l0).LIZLLL);
            sb11.append(" , dir ");
            sb11.append(((C0TVZ) aOSubscribeS367S0200000_18.l0).LJ.getExtractFramesDir());
            source.onError(new InfiniUploadException(10008, StringBuilderCache.release(sb11)));
            return;
        }
        UploadAuthKeyConfig uploadAuthKeyConfig2 = (UploadAuthKeyConfig) aOSubscribeS367S0200000_18.l1;
        List<FrameItem> allFrames2 = c0tvz2.LJ.getAllFrames();
        final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allFrames2, 10));
        for (FrameItem frameItem2 : allFrames2) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(frameItem2.getPath(), options);
            arrayList2.add(new C754190TbS(frameItem2.getPath(), options.outHeight, options.outWidth, frameItem2.getType(), frameItem2.getIndex(), frameItem2.isCropped(), frameItem2.getCropInfo(), frameItem2.getRotate()));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C754190TbS) it.next()).LIZ);
        }
        UploadImageConfig frameUploadConfig2 = uploadAuthKeyConfig2.d;
        Intrinsics.checkNotNullExpressionValue(frameUploadConfig2, "frameUploadConfig");
        UploadSettingConfig uploadSettingConfig2 = uploadAuthKeyConfig2.b;
        Intrinsics.checkNotNullExpressionValue(uploadSettingConfig2, "uploadSettingConfig");
        new C754230TbW(arrayList3, frameUploadConfig2, uploadSettingConfig2, "InfiniImageUpload", new InterfaceC754260TbZ() { // from class: X.0TbQ
            @Override // X.InterfaceC754260TbZ
            public final void onProgress(int i) {
            }

            @Override // X.InterfaceC754260TbZ
            public final void LIZ(AbstractC754200TbT result) {
                String str4;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result instanceof C754210TbU) {
                    for (C754190TbS c754190TbS : arrayList2) {
                        BDImageInfo bDImageInfo = ((C754210TbU) result).LIZ.get(c754190TbS.LIZ);
                        Intrinsics.checkNotNull(bDImageInfo);
                        c754190TbS.LJIIIIZZ = bDImageInfo.mImageTosKey;
                    }
                    Gson gson = C2317371Fga.LIZIZ;
                    List<C754190TbS> list = arrayList2;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (C754190TbS c754190TbS2 : list) {
                        String str5 = c754190TbS2.LJIIIIZZ;
                        Intrinsics.checkNotNull(str5);
                        int i = c754190TbS2.LIZIZ;
                        int i2 = c754190TbS2.LIZJ;
                        C754270Tba c754270Tba = ImageGroupFrameBean.Companion;
                        int i3 = c754190TbS2.LIZLLL;
                        c754270Tba.getClass();
                        if (i3 != 1) {
                            if (i3 != 2) {
                                str4 = "";
                            } else {
                                str4 = "sticker";
                            }
                        } else {
                            str4 = "image";
                        }
                        arrayList4.add(new ImageGroupFrameBean(str5, i, i2, str4, c754190TbS2.LJ, c754190TbS2.LJFF, c754190TbS2.LJI, c754190TbS2.LJII));
                    }
                    String json = GsonProtectorUtils.toJson(gson, arrayList4);
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("InfiniImageUpload Upload success imageGroupJson:");
                    sb12.append(json);
                    C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb12));
                    C0TVZ c0tvz8 = c0tvz2;
                    c0tvz8.LIZJ = json;
                    source.onNext(c0tvz8);
                    source.onComplete();
                    return;
                }
                if (result instanceof C754220TbV) {
                    source.onError(((C754220TbV) result).LIZ);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }).LIZJ();
    }

    public AOSubscribeS367S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
