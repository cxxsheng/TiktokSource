package Y;

import X.C0KW4;
import X.C0L93;
import X.C0L94;
import X.C0L96;
import X.C0LLN;
import X.C1743760vMx;
import X.C1886380z4z;
import X.C2226908hE;
import X.C2325508x8;
import X.C530810Kl2;
import X.C536980Kuz;
import X.C540660L2f;
import X.C542750LAg;
import X.C545510LKw;
import X.C545540LKz;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECUncommonImageFormatSetting;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.util.BooleanAsIntTypeAdapter;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContext;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasBackground;
import com.ss.android.ugc.aweme.familiar.canvas.UploadContext;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.KeyModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.infoSticker.customsticker.scene.EditPreviewStickerSceneV2;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.services.social.ISocialVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.StickerTextConfig;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.social.util.ImageBitmapUtils;
import com.ss.android.ugc.aweme.specact.pendant.view.AlphaVideoPendant;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosSharePresenter;
import com.ss.android.ugc.aweme.video.FileHelper;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AOSubscribeS362S0200000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Bitmap> observableEmitter) throws Throwable {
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
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
            case 8:
                subscribe$8(this, observableEmitter);
                break;
            case 9:
                subscribe$9(this, observableEmitter);
                break;
            case 10:
                subscribe$10(this, observableEmitter);
                break;
            case 11:
                subscribe$11(this, observableEmitter);
                break;
            case 12:
                subscribe$12(this, observableEmitter);
                break;
            case 13:
                subscribe$13(this, observableEmitter);
                break;
            case 14:
                subscribe$14(this, observableEmitter);
                break;
            case 15:
                subscribe$15(this, observableEmitter);
                break;
            case 16:
                subscribe$16(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageExtensionsKt.LIZLLL((List) aOSubscribeS362S0200000_12.l0, 0, (C1886380z4z) aOSubscribeS362S0200000_12.l1, it);
    }

    public static final void subscribe$1(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageExtensionsKt.LJ((List) aOSubscribeS362S0200000_12.l0, 0, (C1886380z4z) aOSubscribeS362S0200000_12.l1, it);
    }

    public static final void subscribe$2(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, final ObservableEmitter subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        final IImageModel iImageModel = (IImageModel) aOSubscribeS362S0200000_12.l1;
        ((DataSource) aOSubscribeS362S0200000_12.l0).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L3y
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                if (!subscriber.isDisposed()) {
                    ObservableEmitter<Bitmap> observableEmitter = subscriber;
                    Throwable failureCause = dataSource.getFailureCause();
                    Intrinsics.checkNotNull(failureCause);
                    observableEmitter.onError(failureCause);
                }
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (!subscriber.isDisposed()) {
                    if (bitmap == null) {
                        ObservableEmitter<Bitmap> observableEmitter = subscriber;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("No bitmap loaded for imageModel: ");
                        sb.append(iImageModel);
                        observableEmitter.onError(new IllegalStateException(StringBuilderCache.release(sb)));
                        return;
                    }
                    subscriber.onNext(bitmap);
                    subscriber.onComplete();
                }
            }
        }, TTExecutors.getNormalExecutor());
    }

    public static final void subscribe$13(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter emitter) {
        boolean z;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        AlphaVideoPendant alphaVideoPendant = (AlphaVideoPendant) aOSubscribeS362S0200000_12.l0;
        AlphaVideoView alphaVideoView = alphaVideoPendant.B;
        C1743760vMx c1743760vMx = (C1743760vMx) aOSubscribeS362S0200000_12.l1;
        if (alphaVideoPendant.D != 0) {
            z = true;
        } else {
            z = false;
        }
        alphaVideoView.getClass();
        com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource dataSourceLIZ = AlphaVideoView.LIZ(c1743760vMx, z);
        if (dataSourceLIZ != null) {
            emitter.onNext(dataSourceLIZ);
        } else {
            emitter.tryOnError(new Exception("没有大挂件DataSource"));
        }
    }

    public static final void subscribe$14(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        AlphaVideoView alphaVideoView = ((AlphaVideoPendant) aOSubscribeS362S0200000_12.l0).C;
        C1743760vMx c1743760vMx = (C1743760vMx) aOSubscribeS362S0200000_12.l1;
        alphaVideoView.getClass();
        com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource dataSourceLIZ = AlphaVideoView.LIZ(c1743760vMx, true);
        if (dataSourceLIZ != null) {
            emitter.onNext(dataSourceLIZ);
        } else {
            emitter.tryOnError(new Exception("没有小挂件DataSource"));
        }
    }

    public static final void subscribe$5(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Context context = (Context) aOSubscribeS362S0200000_12.l0;
        UrlModel urlModel = new UrlModel();
        Map<String, String> ext = ((KeyModel) aOSubscribeS362S0200000_12.l1).getExt();
        String str = null;
        if (ext != null) {
            str = ext.get("avatarUrl");
        }
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str));
        final KeyModel keyModel = (KeyModel) aOSubscribeS362S0200000_12.l1;
        ImFrescoHelper.LJJIIZI(context, urlModel, new ImageLoadListener() { // from class: X.0Kmx
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                IMLog2.LIZJ(IMModuleTag.FORMAT_PLOG, "createBitmapTask onFailed");
                if (!emitter.isDisposed()) {
                    emitter.onError(new Throwable("load remote url fails"));
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                if (!emitter.isDisposed()) {
                    if (bitmap == null) {
                        emitter.onError(new Throwable("load remote url fails"));
                    } else {
                        emitter.onNext(new Pair<>(keyModel, bitmap));
                        emitter.onComplete();
                    }
                }
            }
        }, -1, -1, "ImFrescoHelper.loadBitmapLighten");
    }

    public static final void subscribe$6(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        File fileLJ = C542750LAg.LJ((Bitmap) aOSubscribeS362S0200000_12.l0, ((EditPreviewStickerSceneV2) aOSubscribeS362S0200000_12.l1).f, Bitmap.CompressFormat.PNG);
        if (fileLJ != null) {
            emitter.onNext(fileLJ.getAbsolutePath());
        } else {
            emitter.tryOnError(new IllegalStateException("Compress Error"));
        }
    }

    public static final void subscribe$7(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        File fileLJ = C542750LAg.LJ((Bitmap) aOSubscribeS362S0200000_12.l0, ((EditPreviewStickerSceneV2) aOSubscribeS362S0200000_12.l1).f, Bitmap.CompressFormat.PNG);
        if (fileLJ != null) {
            emitter.onNext(fileLJ.getAbsolutePath());
        } else {
            emitter.tryOnError(new IllegalStateException("Compress Error"));
        }
    }

    public static final void subscribe$8(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter emitter) throws Throwable {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Bitmap bitmap = (Bitmap) aOSubscribeS362S0200000_12.l0;
        String str = ((EditPreviewStickerSceneV2) aOSubscribeS362S0200000_12.l1).f;
        Bitmap.CompressFormat format = Bitmap.CompressFormat.PNG;
        Intrinsics.checkNotNullParameter(format, "format");
        if (bitmap != null) {
            File fileLIZ = C542750LAg.LIZ(format, str);
            C542750LAg.LJI(format, bitmap, fileLIZ);
            if (fileLIZ != null) {
                emitter.onNext(fileLIZ.getAbsolutePath());
                return;
            }
        }
        emitter.tryOnError(new IllegalStateException("Compress Error"));
    }

    public static final void subscribe$10(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter textEmitter) {
        Intrinsics.checkNotNullParameter(textEmitter, "textEmitter");
        ArrayList arrayList = new ArrayList();
        List list = (List) aOSubscribeS362S0200000_12.l0;
        Intrinsics.checkNotNull(list);
        StoryPublishInfo storyPublishInfo = (StoryPublishInfo) aOSubscribeS362S0200000_12.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GenerateStickerConfig generateStickerConfigLIZ = C545540LKz.LIZ((GenerateStickerConfig) it.next(), storyPublishInfo);
            String filePath = generateStickerConfigLIZ.getFilePath();
            Intrinsics.checkNotNull(filePath);
            StickerItemModel stickerItemModelLIZJ = C0LLN.LIZJ(filePath, generateStickerConfigLIZ.getWidth(), generateStickerConfigLIZ.getHeight(), generateStickerConfigLIZ.getLayerWeight(), 0, generateStickerConfigLIZ.getEndTime(), generateStickerConfigLIZ.getPosition().getOffsetX(), generateStickerConfigLIZ.getPosition().getOffsetY(), generateStickerConfigLIZ.getRotate());
            stickerItemModelLIZJ.isEnableInteraction = false;
            arrayList.add(stickerItemModelLIZJ);
        }
        textEmitter.onNext(arrayList);
        textEmitter.onComplete();
    }

    public static final void subscribe$11(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter textEmitter) {
        int i;
        Intrinsics.checkNotNullParameter(textEmitter, "textEmitter");
        ArrayList arrayList = new ArrayList();
        List<GenerateStickerConfig> list = (List) aOSubscribeS362S0200000_12.l0;
        Intrinsics.checkNotNull(list);
        StoryPublishInfo storyPublishInfo = (StoryPublishInfo) aOSubscribeS362S0200000_12.l1;
        for (GenerateStickerConfig generateStickerConfig : list) {
            if (!C0L93.LIZ(storyPublishInfo)) {
                TextStickerData textStickerDataLIZ = C545510LKw.LIZ(C545540LKz.LIZ(generateStickerConfig, storyPublishInfo), storyPublishInfo);
                StickerItemModel stickerItemModel = new StickerItemModel();
                if (textStickerDataLIZ.getUseVERender()) {
                    i = 20;
                } else {
                    i = 2;
                }
                stickerItemModel.type = i;
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.enableComplexMapKeySerialization();
                gsonBuilder.registerTypeAdapter(Integer.TYPE, new BooleanAsIntTypeAdapter());
                stickerItemModel.extra = GsonProtectorUtils.toJson(gsonBuilder.create(), textStickerDataLIZ);
                arrayList.add(stickerItemModel);
            }
        }
        textEmitter.onNext(arrayList);
        textEmitter.onComplete();
    }

    public static final void subscribe$15(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, final ObservableEmitter emmiter) {
        List<String> list;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad;
        String str;
        List<String> list2;
        List<String> list3;
        Intrinsics.checkNotNullParameter(emmiter, "emmiter");
        C2226908hE c2226908hE = (C2226908hE) aOSubscribeS362S0200000_12.l0;
        String str2 = null;
        if (c2226908hE != null) {
            list = c2226908hE.LIZIZ;
        } else {
            list = null;
        }
        if (C0KW4.LIZIZ(list)) {
            C2226908hE c2226908hE2 = (C2226908hE) aOSubscribeS362S0200000_12.l0;
            if (c2226908hE2 != null && (list3 = c2226908hE2.LIZIZ) != null) {
                str = (String) CollectionsKt___CollectionsKt.first((List) list3);
            } else {
                str = null;
            }
            File file = new File(str);
            if (file.exists()) {
                lightenImageRequestBuilderLoad = Lighten.load(file);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local file not exist : ");
                C2226908hE c2226908hE3 = (C2226908hE) aOSubscribeS362S0200000_12.l0;
                if (c2226908hE3 != null && (list2 = c2226908hE3.LIZIZ) != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.first((List) list2);
                }
                sb.append(str2);
                emmiter.onError(new Exception(StringBuilderCache.release(sb)));
                return;
            }
        } else {
            lightenImageRequestBuilderLoad = Lighten.load((C2226908hE) aOSubscribeS362S0200000_12.l0);
        }
        lightenImageRequestBuilderLoad.with(((PhotosSharePresenter) aOSubscribeS362S0200000_12.l1).LIZ);
        final PhotosSharePresenter photosSharePresenter = (PhotosSharePresenter) aOSubscribeS362S0200000_12.l1;
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0Jdp
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                if (th != null) {
                    emmiter.onError(th);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onCompleted(android.graphics.Bitmap r8) {
                /*
                    r7 = this;
                    r2 = 0
                    if (r8 != 0) goto L13
                    io.reactivex.ObservableEmitter<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r1 = r1
                    kotlin.Pair r0 = new kotlin.Pair
                    r0.<init>(r2, r2)
                    r1.onNext(r0)
                Ld:
                    io.reactivex.ObservableEmitter<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r0 = r1
                    r0.onComplete()
                    return
                L13:
                    com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                    r5 = 1
                    com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r2, r5, r2)
                    com.ss.android.ugc.aweme.services.external.ui.IStoryService r0 = r0.storyService()
                    r0.setPhotoShareBitmap(r8)
                    java.lang.String r0 = "#FFF8F8F8"
                    int r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
                    java.lang.String r0 = "#FF1F1F1F"
                    int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
                    com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosSharePresenter r0 = r2
                    kotlin.Lazy r0 = r0.LJIIIIZZ
                    java.lang.Object r0 = r0.getValue()
                    com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy r0 = (com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy) r0
                    r2 = 0
                    if (r0 == 0) goto L88
                    r0.LJFF()
                    X.1D8m r0 = X.C2255171D8m.LIZ
                    int[] r3 = r0.LJII(r8, r2)
                    if (r3 == 0) goto L88
                    int r1 = r3.length
                    r0 = 2
                    if (r1 != r0) goto L88
                    r1 = r3[r2]
                    if (r1 <= r6) goto L64
                    r0 = r3[r5]
                    if (r0 <= r6) goto L64
                    kotlin.Pair r2 = new kotlin.Pair
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                    r2.<init>(r1, r0)
                L5e:
                    io.reactivex.ObservableEmitter<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r0 = r1
                    r0.onNext(r2)
                    goto Ld
                L64:
                    if (r1 >= r4) goto L78
                    r0 = r3[r5]
                    if (r0 >= r4) goto L78
                    kotlin.Pair r2 = new kotlin.Pair
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    r2.<init>(r1, r0)
                    goto L5e
                L78:
                    kotlin.Pair r2 = new kotlin.Pair
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    r0 = r3[r5]
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r2.<init>(r1, r0)
                    goto L5e
                L88:
                    kotlin.Pair r2 = new kotlin.Pair
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    r2.<init>(r1, r0)
                    goto L5e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C500860Jdp.onCompleted(android.graphics.Bitmap):void");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$16(Y.AOSubscribeS362S0200000_12 r7, io.reactivex.ObservableEmitter r8) {
        /*
            java.lang.String r0 = "emmiter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r6 = 0
            r5 = 1
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r6, r5, r6)
            com.ss.android.ugc.aweme.services.external.ui.IStoryService r1 = r0.storyService()
            java.lang.Object r0 = r7.l0
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r1.setPhotoShareBitmap(r0)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosSharePresenter r0 = (com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosSharePresenter) r0
            kotlin.Lazy r0 = r0.LJIIIIZZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy r0 = (com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy) r0
            r4 = 0
            if (r0 == 0) goto L4e
            r0.LJFF()
            X.1D8m r1 = X.C2255171D8m.LIZ
            java.lang.Object r0 = r7.l0
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            int[] r3 = r1.LJII(r0, r4)
            if (r3 == 0) goto L4e
            kotlin.Pair r2 = new kotlin.Pair
            r0 = r3[r4]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = r3[r5]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
        L47:
            r8.onNext(r2)
            r8.onComplete()
            return
        L4e:
            kotlin.Pair r2 = new kotlin.Pair
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r0, r6)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS362S0200000_12.subscribe$16(Y.AOSubscribeS362S0200000_12, io.reactivex.ObservableEmitter):void");
    }

    public static final void subscribe$3(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter observableEmitter) {
        C536980Kuz c536980Kuz = (C536980Kuz) aOSubscribeS362S0200000_12.l0;
        List list = (List) aOSubscribeS362S0200000_12.l1;
        c536980Kuz.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            if (ECUncommonImageFormatSetting.LIZ(C530810Kl2.LIZJ(str))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C536980Kuz.LIZLLL(C536980Kuz.p1));
                sb.append(File.separator);
                sb.append(System.currentTimeMillis());
                sb.append(".png");
                String strRelease = StringBuilderCache.release(sb);
                if (FileHelper.LIZIZ(str, strRelease)) {
                    str = strRelease;
                }
            }
            arrayList.add(str);
        }
        observableEmitter.onNext(arrayList);
        observableEmitter.onComplete();
    }

    public static final void subscribe$9(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter challengeEmitter) {
        String text;
        Intrinsics.checkNotNullParameter(challengeEmitter, "challengeEmitter");
        ArrayList arrayList = new ArrayList();
        List list = (List) aOSubscribeS362S0200000_12.l0;
        Intrinsics.checkNotNull(list);
        StoryPublishInfo storyPublishInfo = (StoryPublishInfo) aOSubscribeS362S0200000_12.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GenerateStickerConfig generateStickerConfigLIZ = C545540LKz.LIZ((GenerateStickerConfig) it.next(), storyPublishInfo);
            AVChallenge aVChallenge = new AVChallenge();
            StickerTextConfig stickerText = generateStickerConfigLIZ.getStickerText();
            if (stickerText != null) {
                text = stickerText.getText();
            } else {
                text = null;
            }
            aVChallenge.challengeName = text;
            aVChallenge.setWithStickerOnEditPage(1);
            aVChallenge.initOffsetX = generateStickerConfigLIZ.getPosition().getOffsetX();
            aVChallenge.initOffsetY = generateStickerConfigLIZ.getPosition().getOffsetY();
            arrayList.add(aVChallenge);
        }
        challengeEmitter.onNext(arrayList);
        challengeEmitter.onComplete();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$4(Y.AOSubscribeS362S0200000_12 r12, final io.reactivex.ObservableEmitter r13) {
        /*
            java.lang.String r0 = "emmiter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.Object r0 = r12.l0
            X.0L46 r0 = (X.C0L46) r0
            boolean r0 = r0.LIZIZ
            r4 = 1
            r10 = 0
            r5 = 0
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r5, r4, r5)
            com.ss.android.ugc.aweme.services.external.ability.IAbilityService r0 = r2.abilityService()
            com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService r5 = r0.veSdkService()
            java.lang.Object r0 = r12.l0
            X.0L46 r0 = (X.C0L46) r0
            java.lang.String r6 = r0.LIZJ
            java.lang.Integer[] r1 = new java.lang.Integer[r4]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r1[r10] = r0
            int[] r7 = kotlin.collections.ArraysKt.toIntArray(r1)
            r8 = 256(0x100, float:3.59E-43)
            X.0K3e r11 = new X.0K3e
            java.lang.Object r0 = r12.l1
            com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper r0 = (com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper) r0
            r11.<init>()
            r9 = r8
            r5.getVideoFrames(r6, r7, r8, r9, r10, r11)
            return
        L40:
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
            r2.<init>()
            java.lang.Object r0 = r12.l0
            X.0L46 r0 = (X.C0L46) r0
            int r1 = r0.LIZLLL
            X.0L47 r0 = r0.LJFF
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r0.LIZJ
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r1 = r1 / r0
            r2.inSampleSize = r1
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r2.inPreferredConfig = r0
            java.lang.Object r0 = r12.l0
            X.0L46 r0 = (X.C0L46) r0
            java.lang.String r0 = r0.LIZJ
            android.graphics.Bitmap r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r2)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.external.ecom.CommodityShareVideoComposerKt.LIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy r0 = (com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy) r0
            if (r0 == 0) goto L9a
            r0.LJFF()
            X.1D8m r0 = X.C2255171D8m.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int[] r3 = r0.LJII(r1, r10)
            if (r3 == 0) goto L9a
            kotlin.Pair r2 = new kotlin.Pair
            r0 = r3[r10]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = r3[r4]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
        L93:
            r13.onNext(r2)
            r13.onComplete()
            return
        L9a:
            kotlin.Pair r2 = new kotlin.Pair
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r0, r5)
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS362S0200000_12.subscribe$4(Y.AOSubscribeS362S0200000_12, io.reactivex.ObservableEmitter):void");
    }

    public static final void subscribe$12(AOSubscribeS362S0200000_12 aOSubscribeS362S0200000_12, ObservableEmitter it) {
        Bitmap originImg;
        PhotoCanvasBackground photoCanvasBackgroundLIZIZ;
        Pair pair;
        float videoRectTopPixel;
        String animPath;
        Intrinsics.checkNotNullParameter(it, "it");
        Bitmap originImg2 = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getOriginImg();
        int i = ViewCompat.MEASURED_STATE_MASK;
        if (originImg2 == null) {
            PhotoCanvasBackground.Companion.getClass();
            photoCanvasBackgroundLIZIZ = C0L96.LIZ(ViewCompat.MEASURED_STATE_MASK);
        } else {
            int canvasBgColorType = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasBgColorType();
            if (canvasBgColorType != 1) {
                if (canvasBgColorType != 2) {
                    PhotoCanvasBackground.Companion.getClass();
                    photoCanvasBackgroundLIZIZ = C0L96.LIZ(ViewCompat.MEASURED_STATE_MASK);
                } else {
                    C0L96 c0l96 = PhotoCanvasBackground.Companion;
                    Bitmap originImg3 = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getOriginImg();
                    if (originImg3 != null) {
                        int[] iArrLIZJ = ImageBitmapUtils.LIZJ(originImg3);
                        if (iArrLIZJ.length != 0) {
                            i = iArrLIZJ[0];
                        }
                    }
                    c0l96.getClass();
                    photoCanvasBackgroundLIZIZ = C0L96.LIZ(i);
                }
            } else {
                BlackAreaDetectResultWrapper blackAreaDetectResult = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getBlackAreaDetectResult();
                if (blackAreaDetectResult != null && blackAreaDetectResult.getValid()) {
                    originImg = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getOriginImg();
                    BlackAreaDetectResultWrapper blackAreaDetectResult2 = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getBlackAreaDetectResult();
                    if (originImg != null && blackAreaDetectResult2 != null) {
                        originImg = C540660L2f.LIZJ(originImg, blackAreaDetectResult2.getX1(), blackAreaDetectResult2.getY1(), blackAreaDetectResult2.getX2(), blackAreaDetectResult2.getY2());
                    }
                } else {
                    originImg = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getOriginImg();
                }
                int[] iArrLIZJ2 = ImageBitmapUtils.LIZJ(originImg);
                C0L96 c0l962 = PhotoCanvasBackground.Companion;
                int i2 = iArrLIZJ2[0];
                int i3 = iArrLIZJ2[1];
                c0l962.getClass();
                photoCanvasBackgroundLIZIZ = C0L96.LIZIZ(i2, i3);
            }
        }
        Pair<Integer, Integer> canvasSize = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasSize();
        StoryPublishInfo storyPublishInfo = (StoryPublishInfo) aOSubscribeS362S0200000_12.l0;
        float fFloatValue = storyPublishInfo.getScreenSize().getFirst().floatValue() / storyPublishInfo.getScreenSize().getSecond().intValue();
        float fFloatValue2 = storyPublishInfo.getCanvasSize().getFirst().floatValue() / storyPublishInfo.getCanvasSize().getSecond().intValue();
        if (fFloatValue2 > fFloatValue) {
            pair = TuplesKt.to(Float.valueOf(storyPublishInfo.getScreenSize().getFirst().intValue()), Float.valueOf(storyPublishInfo.getScreenSize().getFirst().floatValue() / fFloatValue2));
        } else {
            pair = TuplesKt.to(Float.valueOf(storyPublishInfo.getScreenSize().getSecond().floatValue() * fFloatValue2), Float.valueOf(storyPublishInfo.getScreenSize().getSecond().intValue()));
        }
        int canvasBorderWidth = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasBorderWidth();
        int socialExpressType = ((ISocialVideoEditGenerator) aOSubscribeS362S0200000_12.l1).getVideoType().getSocialExpressType();
        int iFloatValue = (int) ((Number) pair.getFirst()).floatValue();
        int iFloatValue2 = (int) ((Number) pair.getSecond()).floatValue();
        int videoDuration = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getVideoDuration();
        float fFloatValue3 = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasScaleRange().getFirst().floatValue();
        float fMin = Math.min(((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasScaleRange().getSecond().floatValue(), 1.0f);
        boolean enableInteract = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getEnableInteract();
        CanvasInteractContext canvasInteractContext = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasInteractContext();
        String animationJson = null;
        UploadContext uploadContext = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getUploadContext();
        CanvasGesture canvasGesture = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasGesture();
        if (canvasGesture == null) {
            canvasGesture = new CanvasGesture(true, true, true, true, 2);
        }
        CanvasExtra canvasExtra = new CanvasExtra(socialExpressType, 0, iFloatValue, iFloatValue2, videoDuration, fFloatValue3, fMin, enableInteract, canvasInteractContext, null, uploadContext, canvasGesture, ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getExtraUploadFrames(), ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getExtraUploadMedia(), ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getExtraUploadText());
        canvasExtra.setSupportCut(((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getSupportCut());
        canvasExtra.setSupportRecognizeSubtitle(((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getSupportRecognizeSubtitle());
        canvasExtra.setSupportMaxCutTimeMs(((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getSupportMaxCutTimeMs());
        canvasExtra.setCanExceedMaxCutTime(((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanExceedMaxCutTime());
        canvasExtra.setSubtitleOffsetY(((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getSubtitleOffsetY());
        CanvasNewStyleConfig canvasNewStyleConfig = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasNewStyleConfig();
        if (canvasNewStyleConfig != null) {
            videoRectTopPixel = canvasNewStyleConfig.getVideoRectTopPixel();
        } else {
            videoRectTopPixel = 0.0f;
        }
        canvasExtra.setVideoRectTopPixel(videoRectTopPixel);
        if (C0L93.LIZ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0)) {
            canvasExtra.setCanvasNewStyleArray(C2325508x8.LIZJ(C0L94.LIZ));
            canvasExtra.setCanvasNewStyle(true);
            canvasExtra.setCanvasNewStyleNick(((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getAuthorName());
            canvasExtra.setCanvasNewStyleTitle(((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getAwemeTitle());
        }
        if (((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getBlackAreaDetectResult() != null) {
            canvasBorderWidth = Math.max((int) ((r7.getCanvasBorderWidth() * Math.min((canvasSize.getFirst().floatValue() * 1.0f) / ((Number) pair.getFirst()).floatValue(), (canvasSize.getSecond().floatValue() * 1.0f) / ((Number) pair.getSecond()).floatValue())) / ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasScale()), 3);
        }
        String canvasUri = ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0).getCanvasUri();
        if (canvasUri == null) {
            canvasUri = "";
        }
        CanvasVideoData canvasVideoData = new CanvasVideoData(CollectionsKt__CollectionsJVMKt.listOf(new CanvasSegment(canvasUri, 0L, -1L)), photoCanvasBackgroundLIZIZ, canvasExtra, null, false, null);
        CanvasFilterParam canvasFilterParam = new CanvasFilterParam();
        StoryPublishInfo storyPublishInfo2 = (StoryPublishInfo) aOSubscribeS362S0200000_12.l0;
        canvasFilterParam.setScaleFactor(storyPublishInfo2.getCanvasScale());
        canvasFilterParam.setClipIndex(0);
        canvasFilterParam.setTransX(storyPublishInfo2.getCanvasMove().getFirst().intValue() / storyPublishInfo2.getScreenSize().getFirst().floatValue());
        canvasFilterParam.setTransY(storyPublishInfo2.getCanvasMove().getSecond().intValue() / storyPublishInfo2.getScreenSize().getSecond().floatValue());
        BlackAreaDetectResultWrapper blackAreaDetectResult3 = storyPublishInfo2.getBlackAreaDetectResult();
        if (blackAreaDetectResult3 != null) {
            canvasFilterParam.setLeftTopPoint(TuplesKt.to(Float.valueOf(blackAreaDetectResult3.getX1()), Float.valueOf(blackAreaDetectResult3.getY1())));
            canvasFilterParam.setRightBottomPoint(TuplesKt.to(Float.valueOf(blackAreaDetectResult3.getX2()), Float.valueOf(blackAreaDetectResult3.getY2())));
        }
        if (C0L93.LIZ(storyPublishInfo2)) {
            CanvasNewStyleConfig canvasNewStyleConfig2 = storyPublishInfo2.getCanvasNewStyleConfig();
            String effectId = null;
            if (canvasNewStyleConfig2 != null) {
                animPath = canvasNewStyleConfig2.getAnimPath();
            } else {
                animPath = null;
            }
            canvasFilterParam.setAnimPath(animPath);
            boolean styleHasTitle = false;
            canvasFilterParam.setAnimStartTime(0);
            canvasFilterParam.setAnimEndTime(UserPublishActiveness.INVALID_VALUE);
            CanvasNewStyleConfig canvasNewStyleConfig3 = storyPublishInfo2.getCanvasNewStyleConfig();
            if (canvasNewStyleConfig3 != null) {
                animationJson = canvasNewStyleConfig3.getAnimationJson();
            }
            canvasFilterParam.setAnimJsonParam(animationJson);
            CanvasNewStyleConfig canvasNewStyleConfig4 = storyPublishInfo2.getCanvasNewStyleConfig();
            if (canvasNewStyleConfig4 != null) {
                styleHasTitle = canvasNewStyleConfig4.getStyleHasTitle();
            }
            canvasFilterParam.setStyleHasTitle(styleHasTitle);
            CanvasNewStyleConfig canvasNewStyleConfig5 = storyPublishInfo2.getCanvasNewStyleConfig();
            if (canvasNewStyleConfig5 != null) {
                effectId = canvasNewStyleConfig5.getEffectId();
            }
            canvasFilterParam.setEffectId(effectId);
        }
        canvasVideoData.putTransform(canvasFilterParam);
        if (!C0L93.LIZ((StoryPublishInfo) aOSubscribeS362S0200000_12.l0)) {
            canvasFilterParam.setBorderColor(-1);
            canvasFilterParam.setBorderWidthPx(canvasBorderWidth);
        }
        it.onNext(canvasVideoData);
        it.onComplete();
    }

    public AOSubscribeS362S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
