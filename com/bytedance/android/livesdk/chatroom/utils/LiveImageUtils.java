package com.bytedance.android.livesdk.chatroom.utils;

import X.C1606800ro3;
import X.C1614270s06;
import X.C1615660s2L;
import X.C1615680s2N;
import X.C1621630sBy;
import X.C1885700z3t;
import X.C1889550zA6;
import X.C21248617yr;
import X.C669100Q6f;
import X.InterfaceC1606790ro2;
import X.InterfaceC1614280s07;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.FirstAvailableDataSourceSupplier;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Deprecated;

/* loaded from: classes27.dex */
public class LiveImageUtils {
    public static Observable<Bitmap> LJIIJ(IImageModel iImageModel) {
        return loadFirstAvailableImageBitmap(iImageModel, 0, 0, false, null);
    }

    public static boolean LJIIIZ(IImageModel iImageModel) {
        if (iImageModel != null && iImageModel.isValid()) {
            return true;
        }
        return false;
    }

    public static void LJJII(IImageModel iImageModel) {
        if (iImageModel != null) {
            LJIIJ(iImageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver());
        }
    }

    public static ImageRequest[] createImageRequests(String str) {
        ArrayList arrayList = new ArrayList();
        C1885700z3t c1885700z3t = new C1885700z3t();
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource);
        arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
        if (arrayList.size() == 0) {
            return null;
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
    }

    public static Rect LJIIIIZZ(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (byteBufferOrder.get() == 0) {
            return null;
        }
        byteBufferOrder.get();
        byteBufferOrder.get();
        byteBufferOrder.get();
        byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        Rect rect = new Rect();
        rect.left = byteBufferOrder.getInt();
        rect.right = byteBufferOrder.getInt();
        rect.top = byteBufferOrder.getInt();
        rect.bottom = byteBufferOrder.getInt();
        return rect;
    }

    public static void LJIILJJIL(HSImageView hSImageView, Uri uri) {
        if (hSImageView != null && uri != null) {
            hSImageView.setImageURI(uri);
        }
    }

    public static void LJIJ(HSImageView hSImageView, IImageModel iImageModel) {
        ImageLoader.LJIIL(hSImageView, iImageModel, null, 300, -1, -1, null, null, false, false, false);
    }

    public static void loadImage(HSImageView hSImageView, String str) {
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        iImageModel.setUrls(Collections.singletonList(str));
        ImageUtil.LJ(hSImageView, iImageModel, 0);
    }

    public static void LJIIJJI(ImageView imageView, int i) {
        if (imageView == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (ImageUtil.LIZIZ(imageView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
            c1615680s2NLJIIJJI.LJI(numValueOf.intValue());
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
            c1615680s2NLJIIJJI.LJFF(imageView);
        }
    }

    public static Drawable LJ(boolean z, IImageModel iImageModel) {
        if (iImageModel != null && iImageModel.getUrls() != null && iImageModel.getUrls().size() != 0) {
            ImageRequest[] imageRequestArrLIZIZ = LIZIZ(-1, iImageModel);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(C1621630sBy.LJIJI()).build();
            if (z) {
                genericDraweeHierarchyBuild.setFadeDuration(0);
            }
            DraweeHolder draweeHolderCreate = DraweeHolder.create(genericDraweeHierarchyBuild, C1621630sBy.LJI());
            draweeHolderCreate.setController(abstractDraweeControllerBuild);
            return draweeHolderCreate.getTopLevelDrawable();
        }
        return null;
    }

    @Deprecated(message = "新方案多端统一，不再使用.9图，需要UI给新png图，见ResizableImageLoader")
    public static void LJIJJ(IImageModel iImageModel, final InterfaceC1606790ro2 interfaceC1606790ro2) {
        if (iImageModel != null && iImageModel.getUrls() != null && iImageModel.getUrls().size() != 0) {
            Uri uri = Uri.parse(iImageModel.getUrls().get(0));
            C1885700z3t c1885700z3t = new C1885700z3t();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource);
            Fresco.getImagePipeline().fetchEncodedImage(imageRequestBuilderNewBuilderWithSource.build(), null).subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: X.0ro0
                public final /* synthetic */ boolean LIZ = true;

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    InterfaceC1606790ro2 interfaceC1606790ro22 = interfaceC1606790ro2;
                    if (interfaceC1606790ro22 != null) {
                        interfaceC1606790ro22.onFail(new RuntimeException());
                    }
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    if (dataSource != null && dataSource.isFinished() && dataSource.getResult() != null && dataSource.getResult().get() != null) {
                        Observable map = Observable.just(dataSource.getResult().get()).subscribeOn(Schedulers.io()).map(new Function() { // from class: X.0L6Z
                            @Override // io.reactivex.functions.Function
                            public final Object apply(Object obj) {
                                PooledByteBufferInputStream pooledByteBufferInputStream = new PooledByteBufferInputStream((PooledByteBuffer) obj);
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inDensity = C1621630sBy.LJIJJLI();
                                options.inTargetDensity = C1621630sBy.LJIJJLI();
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(pooledByteBufferInputStream, null, options);
                            }
                        });
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Observable observableCompose = map.compose(new C945080aal());
                        final boolean z = this.LIZ;
                        final InterfaceC1606790ro2 interfaceC1606790ro22 = interfaceC1606790ro2;
                        observableCompose.subscribe(new Consumer() { // from class: X.0ro1
                            @Override // io.reactivex.functions.Consumer
                            public final void accept(Object obj) {
                                boolean z2 = z;
                                InterfaceC1606790ro2 interfaceC1606790ro23 = interfaceC1606790ro22;
                                Bitmap bitmap = (Bitmap) obj;
                                if (bitmap != null) {
                                    if (!z2) {
                                        interfaceC1606790ro23.LIZ(bitmap);
                                    } else if (bitmap.getNinePatchChunk() != null) {
                                        interfaceC1606790ro23.LIZ(bitmap);
                                    } else {
                                        interfaceC1606790ro23.onFail(new RuntimeException());
                                    }
                                }
                            }
                        }, RxUtil.LIZIZ);
                    }
                }
            }, UiThreadImmediateExecutorService.getInstance());
        }
    }

    public static void loadImageIgnoreGif(HSImageView hSImageView, IImageModel iImageModel) {
        ImageRequest imageRequestBuild;
        if (iImageModel != null && iImageModel.getUrls() != null && iImageModel.getUrls().size() != 0) {
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
            imageDecodeOptionsBuilderNewBuilder.setForceStaticImage(true);
            imageDecodeOptionsBuilderNewBuilder.setDecodePreviewFrame(true);
            ImageDecodeOptions imageDecodeOptionsBuild = imageDecodeOptionsBuilderNewBuilder.build();
            C1885700z3t c1885700z3t = new C1885700z3t();
            for (String str : iImageModel.getUrls()) {
                if (!StringUtils.isEmpty(str)) {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuild);
                    c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource);
                    imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                    break;
                }
            }
            imageRequestBuild = null;
        } else {
            imageRequestBuild = null;
        }
        if (hSImageView != null && imageRequestBuild != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public static ImageRequest[] LIZIZ(int i, IImageModel iImageModel) {
        if (iImageModel == null || iImageModel.getUrls() == null || iImageModel.getUrls().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        C1885700z3t c1885700z3t = new C1885700z3t();
        for (String str : iImageModel.getUrls()) {
            if (!StringUtils.isEmpty(str)) {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource);
                if (i >= 0) {
                    CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = C1889550zA6.LIZ;
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                    imageDecodeOptionsBuilder.setBitmapConfig(config);
                    Method method = C1889550zA6.LIZIZ;
                    if (method != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, imageDecodeOptionsBuilder, new Object[]{Integer.valueOf(i)});
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.fre.fre17", "sepre1decfracou", "java/lang/Throwable", ProfileManager.VERSION);
                            ALogger.e("Fresco", "");
                        }
                    }
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
                }
                arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
    }

    public static NinePatchDrawable LJII(Bitmap bitmap, float f) {
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        byte[] bArrArray = null;
        if (bitmap.getNinePatchChunk() == null) {
            return null;
        }
        byte[] ninePatchChunk = bitmap.getNinePatchChunk();
        if (ninePatchChunk != null) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(ninePatchChunk.length).order(ByteOrder.nativeOrder());
            ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(ninePatchChunk).order(ByteOrder.nativeOrder());
            if (byteBufferOrder2.get() != 0) {
                byteBufferOrder.put((byte) 1);
                int i = byteBufferOrder2.get();
                int[] iArr = new int[i];
                int i2 = byteBufferOrder2.get();
                int[] iArr2 = new int[i2];
                byte b = byteBufferOrder2.get();
                byteBufferOrder.put((byte) i);
                byteBufferOrder.put((byte) i2);
                byteBufferOrder.put(b);
                byteBufferOrder.putInt(byteBufferOrder2.getInt());
                byteBufferOrder.putInt(byteBufferOrder2.getInt());
                byteBufferOrder.putInt((int) (byteBufferOrder2.getInt() * f));
                byteBufferOrder.putInt((int) (byteBufferOrder2.getInt() * f));
                byteBufferOrder.putInt((int) (byteBufferOrder2.getInt() * f));
                byteBufferOrder.putInt((int) (byteBufferOrder2.getInt() * f));
                byteBufferOrder.putInt(byteBufferOrder2.getInt());
                iArr[0] = byteBufferOrder2.getInt();
                int i3 = byteBufferOrder2.getInt();
                iArr[1] = i3;
                int i4 = (int) (iArr[0] * f);
                int i5 = (int) (i3 * f);
                if (i5 == i4 && i5 != 0) {
                    i5++;
                }
                byteBufferOrder.putInt(i4);
                byteBufferOrder.putInt(i5);
                iArr2[0] = byteBufferOrder2.getInt();
                int i6 = byteBufferOrder2.getInt();
                iArr2[1] = i6;
                int i7 = (int) (iArr2[0] * f);
                int i8 = (int) (i6 * f);
                if (i7 == i8 && i8 != 0) {
                    i8++;
                }
                byteBufferOrder.putInt(i7);
                byteBufferOrder.putInt(i8);
                for (int i9 = 0; i9 < b; i9++) {
                    byteBufferOrder.putInt(byteBufferOrder2.getInt());
                }
                bArrArray = byteBufferOrder.array();
            }
        }
        return new NinePatchDrawable(C1621630sBy.LJIJI(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bArrArray, LJIIIIZZ(bArrArray), null);
    }

    public static void LJJI(final HSImageView hSImageView, IImageModel iImageModel) {
        if (hSImageView != null && iImageModel != null && ImageUtil.LIZIZ(hSImageView.getContext())) {
            C669100Q6f c669100Q6f = C669100Q6f.LIZ;
            final boolean zLJ = c669100Q6f.getValue().LJ();
            long jLIZ = c669100Q6f.getValue().LIZ();
            if (zLJ) {
                Object tag = hSImageView.getTag(R.id._1ee_res_0x7f0ab272);
                if (tag instanceof Pair) {
                    Pair pair = (Pair) tag;
                    Object obj = pair.first;
                    Object obj2 = pair.second;
                    if ((obj instanceof IImageModel) && (obj2 instanceof Long)) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) obj2).longValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[loadAntiFlink] try load image ");
                        sb.append(iImageModel.getUri());
                        sb.append(" old ");
                        sb.append(((IImageModel) obj).getUri());
                        sb.append(" duration ");
                        sb.append(jCurrentTimeMillis);
                        ALogger.i("ImageUtil", StringBuilderCache.release(sb));
                        boolean zEqualsOnlyUri = iImageModel.equalsOnlyUri(obj);
                        if (jCurrentTimeMillis < jLIZ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[loadAntiFlink] try load image equals ");
                            sb2.append(zEqualsOnlyUri);
                            ALogger.i("ImageUtil", StringBuilderCache.release(sb2));
                            if (zEqualsOnlyUri) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[loadAntiFlink] skip load image ");
                                sb3.append(iImageModel.getUri());
                                ALogger.e("ImageUtil", StringBuilderCache.release(sb3));
                                return;
                            }
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[loadAntiFlink] try load image equals ");
                            sb4.append(zEqualsOnlyUri);
                            sb4.append(", duration = ");
                            sb4.append(jCurrentTimeMillis);
                            sb4.append(", stack = ");
                            sb4.append(Log.getStackTraceString(new Exception()));
                            ALogger.i("ImageUtil", StringBuilderCache.release(sb4));
                        }
                    }
                }
            }
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(hSImageView.getContext());
            c1615680s2NLJIIJJI.LJIIIZ = (int) 0;
            c1615680s2NLJIIJJI.LJI = iImageModel;
            c1615680s2NLJIIJJI.LJIIJ();
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(iImageModel, new ImageLoadListener() { // from class: X.0aOT
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onStarted(IImageModel iImageModel2) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[loadAntiFlink] load image stated ");
                    sb5.append(iImageModel2.getUri());
                    sb5.append(" time ");
                    sb5.append(System.currentTimeMillis());
                    ALogger.i("ImageUtil", StringBuilderCache.release(sb5));
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onFailed(IImageModel iImageModel2, Exception exc) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[loadAntiFlink] load image fail ");
                    sb5.append(iImageModel2.getUri());
                    sb5.append(" Exception info");
                    sb5.append(exc.getMessage());
                    ALogger.i("ImageUtil", StringBuilderCache.release(sb5));
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (zLJ) {
                        hSImageView.setTag(R.id._1ee_res_0x7f0ab272, new Pair(iImageModel2, Long.valueOf(jCurrentTimeMillis2)));
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[loadAntiFlink] load image success ");
                    sb5.append(iImageModel2.getUri());
                    sb5.append(" time ");
                    sb5.append(jCurrentTimeMillis2);
                    ALogger.i("ImageUtil", StringBuilderCache.release(sb5));
                }
            }, false);
            c1615680s2NLJIIJJI.LJFF(hSImageView);
        }
    }

    public static void LJIILIIL(ImageView imageView, IImageModel iImageModel, ImageLoadListener imageLoadListener) {
        ImageUtil.loadImage(imageView, iImageModel, -1, -1, 0, imageLoadListener);
    }

    public static void LJIILL(HSImageView hSImageView, IImageModel iImageModel, ImageView.ScaleType scaleType) {
        ImageUtil.LJFF(hSImageView, iImageModel, -1, -1, false, 0, scaleType, null);
    }

    public static void LJIJJLI(ImageView imageView, IImageModel iImageModel, int i) {
        ImageUtil.LJIILIIL(imageView, iImageModel, 0, 0, i, null);
    }

    public static void loadImageWithRadius(HSImageView hSImageView, String str, int i) {
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(hSImageView.getContext());
        c1615680s2NLJIIJJI.LJII(str);
        c1615680s2NLJIIJJI.LIZLLL(C1621630sBy.LIZJ(i));
        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
        c1615680s2NLJIIJJI.LJFF(hSImageView);
    }

    public static void LJIILLIIL(HSImageView hSImageView, String str, Postprocessor postprocessor) {
        TransmitHandler transmitHandler = ImageLoader.LIZ;
        if (hSImageView != null && !TextUtils.isEmpty(str)) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(hSImageView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(new ImageRequest[]{imageRequestBuild});
            hSImageView.setImageURI(imageRequestBuild.getSourceUri());
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public static void loadRoundImageWithRadius(ImageView imageView, IImageModel iImageModel, int i) {
        if (imageView != null && ImageUtil.LIZIZ(imageView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
            c1615680s2NLJIIJJI.LJI = iImageModel;
            c1615680s2NLJIIJJI.LIZLLL(i);
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
            c1615680s2NLJIIJJI.LJFF(imageView);
        }
    }

    @Deprecated(message = "新方案多端统一，不再使用.9图，需要UI给新png图，见ResizableImageLoader")
    public static void LIZLLL(IImageModel iImageModel, boolean z, InterfaceC1614280s07 interfaceC1614280s07) {
        if (iImageModel.getUrls() != null && iImageModel.getUrls().size() != 0) {
            Uri uri = Uri.parse(iImageModel.getUrls().get(0));
            C1885700z3t c1885700z3t = new C1885700z3t();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource);
            Fresco.getImagePipeline().fetchEncodedImage(imageRequestBuilderNewBuilderWithSource.build(), null).subscribe(new C1614270s06(z, interfaceC1614280s07), UiThreadImmediateExecutorService.getInstance());
        }
    }

    public static void LJIIZILJ(HSImageView hSImageView, String str, int i) {
        if (hSImageView != null && !TextUtils.isEmpty(str)) {
            C1885700z3t c1885700z3t = new C1885700z3t();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(hSImageView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(new ImageRequest[]{imageRequestBuild});
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            if (i != 0) {
                hSImageView.getHierarchy().setPlaceholderImage(i);
            }
            hSImageView.setController(abstractDraweeControllerBuild);
        }
    }

    public static void LJIL(ImageView imageView, IImageModel iImageModel, int i, int i2) {
        ImageUtil.LJIILIIL(imageView, iImageModel, i, i2, 0, null);
    }

    public static void LJIIL(ImageView imageView, IImageModel iImageModel, int i, int i2) {
        if (iImageModel != null && !CollectionUtils.isEmpty(iImageModel.getUrls()) && ImageUtil.LIZIZ(imageView.getContext())) {
            ImageUtil.loadImage(imageView, iImageModel, i, i2, -1, null);
        }
    }

    public static NinePatchDrawable LJI(Bitmap bitmap, float f, boolean z, boolean z2) {
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (bitmap.getNinePatchChunk() != null) {
            byte[] bArrLJFF = LJFF(bitmap.getNinePatchChunk(), f, z, z2);
            return new NinePatchDrawable(C1621630sBy.LJIJI(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bArrLJFF, LJIIIIZZ(bArrLJFF), null);
        }
        return null;
    }

    @Deprecated(message = "新方案多端统一，不再使用.9图，需要UI给新png图，见ResizableImageLoader")
    public static void LJIJI(View view, IImageModel iImageModel, boolean z, InterfaceC1606790ro2 interfaceC1606790ro2) {
        if (iImageModel != null && iImageModel.getUrls() != null && iImageModel.getUrls().size() != 0) {
            Uri uri = Uri.parse(iImageModel.getUrls().get(0));
            C1885700z3t c1885700z3t = new C1885700z3t();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource);
            Fresco.getImagePipeline().fetchEncodedImage(imageRequestBuilderNewBuilderWithSource.build(), null).subscribe(new C1606800ro3(view, z, interfaceC1606790ro2), UiThreadImmediateExecutorService.getInstance());
        }
    }

    public static byte[] LJFF(byte[] bArr, float f, boolean z, boolean z2) {
        if (bArr == null) {
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(bArr.length).order(ByteOrder.nativeOrder());
        ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (byteBufferOrder2.get() == 0) {
            return null;
        }
        byteBufferOrder.put((byte) 1);
        int i = byteBufferOrder2.get();
        int[] iArr = new int[i];
        int i2 = byteBufferOrder2.get();
        int[] iArr2 = new int[i2];
        byte b = byteBufferOrder2.get();
        byteBufferOrder.put((byte) i);
        byteBufferOrder.put((byte) i2);
        byteBufferOrder.put(b);
        byteBufferOrder.putInt(byteBufferOrder2.getInt());
        byteBufferOrder.putInt(byteBufferOrder2.getInt());
        byteBufferOrder.putInt((int) (byteBufferOrder2.getInt() * f));
        byteBufferOrder.putInt((int) (byteBufferOrder2.getInt() * f));
        byteBufferOrder.putInt((int) (byteBufferOrder2.getInt() * f));
        byteBufferOrder.putInt((int) (byteBufferOrder2.getInt() * f));
        byteBufferOrder.putInt(byteBufferOrder2.getInt());
        iArr[0] = byteBufferOrder2.getInt();
        int i3 = byteBufferOrder2.getInt();
        iArr[1] = i3;
        if (z) {
            int i4 = (int) (iArr[0] * f);
            int i5 = (int) (i3 * f);
            if (i5 == i4 && i5 != 0) {
                i5++;
            }
            byteBufferOrder.putInt(i4);
            byteBufferOrder.putInt(i5);
        } else {
            byteBufferOrder.putInt((int) (iArr[0] * f));
            byteBufferOrder.putInt((int) (iArr[1] * f));
        }
        iArr2[0] = byteBufferOrder2.getInt();
        int i6 = byteBufferOrder2.getInt();
        iArr2[1] = i6;
        if (z2) {
            int i7 = (int) (iArr2[0] * f);
            int i8 = (int) (i6 * f);
            if (i8 == i7 && i8 != 0) {
                i8++;
            }
            byteBufferOrder.putInt(i7);
            byteBufferOrder.putInt(i8);
        } else {
            byteBufferOrder.putInt((int) (iArr2[0] * f));
            byteBufferOrder.putInt((int) (iArr2[1] * f));
        }
        for (int i9 = 0; i9 < b; i9++) {
            byteBufferOrder.putInt(byteBufferOrder2.getInt());
        }
        return byteBufferOrder.array();
    }

    public static void LJJ(ImageView imageView, IImageModel iImageModel, int i, int i2, int i3) {
        ImageUtil.LJIILIIL(imageView, iImageModel, i, i2, i3, null);
    }

    public static void LJJIFFI(ImageView imageView, IImageModel iImageModel, int i, int i2, float f) {
        ImageUtil.LJIILJJIL(imageView, iImageModel, i, i2, f, false);
    }

    public static Observable<Bitmap> loadFirstAvailableImageBitmap(final IImageModel iImageModel, final int i, final int i2, final boolean z, final Postprocessor postprocessor) {
        return Observable.create(new ObservableOnSubscribe() { // from class: X.0L42
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter observableEmitter) {
                DataSource<CloseableReference<CloseableImage>> dataSourceLIZ;
                String string;
                String stackTraceString;
                boolean z2 = z;
                int i3 = i;
                int i4 = i2;
                Postprocessor postprocessor2 = postprocessor;
                final IImageModel iImageModel2 = iImageModel;
                if (!z2 && ((i3 <= 0 || i4 <= 0) && postprocessor2 == null)) {
                    dataSourceLIZ = LiveImageUtils.LIZ(iImageModel2, 0, 0, false, null);
                } else {
                    dataSourceLIZ = LiveImageUtils.LIZ(iImageModel2, i3, i4, z2, postprocessor2);
                }
                if (dataSourceLIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cannot build requests from imageModel: ");
                    if (iImageModel2 != null) {
                        string = iImageModel2.toString();
                    } else {
                        string = "";
                    }
                    sb.append(string);
                    sb.append(", throwable=");
                    sb.append((Object) null);
                    if (StringBuilderCache.release(sb) == null) {
                        stackTraceString = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                    } else {
                        stackTraceString = Log.getStackTraceString(null);
                    }
                    observableEmitter.onError(new IllegalArgumentException(stackTraceString));
                    return;
                }
                dataSourceLIZ.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L3z
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        if (!observableEmitter.isDisposed()) {
                            observableEmitter.onError(dataSource.getFailureCause());
                        }
                    }

                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                    public final void onNewResultImpl(Bitmap bitmap) {
                        if (!observableEmitter.isDisposed()) {
                            if (bitmap == null) {
                                ObservableEmitter observableEmitter2 = observableEmitter;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("No bitmap loaded for imageModel: ");
                                sb2.append(iImageModel2.toString());
                                observableEmitter2.onError(new IllegalStateException(StringBuilderCache.release(sb2)));
                                return;
                            }
                            Bitmap.Config config = bitmap.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            observableEmitter.onNext(bitmap.copy(config, false));
                            observableEmitter.onComplete();
                        }
                    }
                }, TTExecutors.getNormalExecutor());
            }
        });
    }

    public static DataSource<CloseableReference<CloseableImage>> LIZ(IImageModel iImageModel, int i, int i2, boolean z, Postprocessor postprocessor) {
        Bitmap.Config config;
        ImageRequest[] imageRequestArrLIZJ;
        if (!z) {
            if ((i <= 0 || i2 <= 0) && postprocessor == null) {
                imageRequestArrLIZJ = LIZIZ(-1, iImageModel);
                if (imageRequestArrLIZJ != null || imageRequestArrLIZJ.length == 0) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (ImageRequest imageRequest : imageRequestArrLIZJ) {
                    if (imageRequest != null) {
                        arrayList.add(Fresco.getImagePipeline().getDataSourceSupplier(imageRequest, null, ImageRequest.RequestLevel.FULL_FETCH));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return FirstAvailableDataSourceSupplier.create(arrayList).get();
            }
            config = null;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        imageRequestArrLIZJ = LIZJ(iImageModel, i, i2, config, postprocessor);
        if (imageRequestArrLIZJ != null) {
        }
        return null;
    }

    public static ImageRequest[] LIZJ(IImageModel iImageModel, int i, int i2, Bitmap.Config config, Postprocessor postprocessor) {
        if (iImageModel == null || iImageModel.getUrls() == null || iImageModel.getUrls().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        C1885700z3t c1885700z3t = new C1885700z3t();
        for (String str : iImageModel.getUrls()) {
            if (!StringUtils.isEmpty(str)) {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                if (i > 0 && i2 > 0) {
                    imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i, i2));
                }
                if (config != null) {
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                    imageDecodeOptionsBuilder.setBitmapConfig(config);
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
                }
                if (postprocessor != null) {
                    imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
                }
                c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource);
                arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
    }

    public static void loadImageWithRadii(HSImageView hSImageView, IImageModel iImageModel, int i, float f, float f2, float f3, float f4) {
        ImageUtil.LJIIJJI(hSImageView, iImageModel, i, f, f2, f3, f4);
    }
}
