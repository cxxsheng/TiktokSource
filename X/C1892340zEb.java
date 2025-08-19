package X;

import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.core.utils.TagCompat;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.memory.MemoryTrimType;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.UriUtil;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.FirstAvailableDataSourceSupplier;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0zEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892340zEb implements InterfaceC1891700zDZ {
    public final InterfaceC1214770hbk LIZ;
    public final ExecutorService LIZIZ;

    public static Executor LJIIIIZZ(C1892360zEd c1892360zEd) {
        ExecutorC438800H2l executorC438800H2l = C438810H2m.LIZ;
        Executor executor = c1892360zEd.LJJIIJZLJL;
        if (executor != null) {
            return executor;
        }
        return executorC438800H2l;
    }

    @Override // X.InterfaceC1891700zDZ
    public final void prefetchToBitmapCache(C1892360zEd c1892360zEd) {
        LJIIJJI(c1892360zEd, false);
    }

    @Override // X.InterfaceC1891700zDZ
    public final void prefetchToDiskCache(C1892360zEd c1892360zEd) {
        LJIIJJI(c1892360zEd, true);
    }

    @Override // X.InterfaceC1891700zDZ
    public final void trimDisk(final int i) {
        this.LIZIZ.submit(new Runnable() { // from class: X.0z9b
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                if (i2 != 1) {
                    if (i2 == 2) {
                        Fresco.getImagePipelineFactory().getMainFileCache().trimToNothing();
                        Fresco.getImagePipelineFactory().getSmallImageFileCache().trimToNothing();
                        return;
                    }
                    return;
                }
                Fresco.getImagePipelineFactory().getMainFileCache().trimToMinimum();
                Fresco.getImagePipelineFactory().getSmallImageFileCache().trimToMinimum();
            }
        });
    }

    public C1892340zEb(InterfaceC1214770hbk interfaceC1214770hbk) {
        this.LIZ = interfaceC1214770hbk;
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "fresco-loader-io";
        builderNewBuilder.nThread(2);
        this.LIZIZ = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static Priority LIZLLL(C1892360zEd c1892360zEd) {
        ImagePiplinePriority imagePiplinePriority = c1892360zEd.LJJIII;
        if (imagePiplinePriority == ImagePiplinePriority.LOW) {
            return Priority.LOW;
        }
        if (imagePiplinePriority == ImagePiplinePriority.HIGH) {
            return Priority.HIGH;
        }
        if (imagePiplinePriority == ImagePiplinePriority.IMMEDIATE) {
            return Priority.IMMEDIATE;
        }
        return Priority.MEDIUM;
    }

    public static List<String> LJIIIZ(C1892360zEd c1892360zEd) {
        BaseImageUrlModel baseImageUrlModel = c1892360zEd.LJJIZ;
        if (baseImageUrlModel != null && !baseImageUrlModel.LIZ()) {
            return c1892360zEd.LJJIZ.LIZ;
        }
        return Collections.emptyList();
    }

    @Override // X.InterfaceC1891700zDZ
    public final void download(final C1892360zEd c1892360zEd) {
        if (c1892360zEd == null) {
            return;
        }
        if (C1891750zDe.LIZLLL()) {
            this.LIZIZ.execute(new Runnable() { // from class: X.0zEp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (c1892360zEd.LJJJJLL) {
                        this.b.LJII(c1892360zEd);
                    } else {
                        this.b.LJI(c1892360zEd);
                    }
                }
            });
        } else if (c1892360zEd.LJJJJLL) {
            LJII(c1892360zEd);
        } else {
            LJI(c1892360zEd);
        }
    }

    @Override // X.InterfaceC1891700zDZ
    public final void trimMemory(int i) {
        if (i != 5) {
            if (i != 10) {
                if (i == 40) {
                    C1278410jGO.LIZ.LIZ(MemoryTrimType.OnSystemLowMemoryWhileAppInBackground);
                    return;
                }
                return;
            }
            C1278410jGO.LIZ.LIZ(MemoryTrimType.OnCloseToDalvikHeapLimit);
            return;
        }
        C1278410jGO.LIZ.LIZ(MemoryTrimType.OnSystemLowMemoryWhileAppInForeground);
    }

    public static ImageRequest[] LIZJ(C1892360zEd c1892360zEd) {
        List<String> listLJIIIZ = LJIIIZ(c1892360zEd);
        ArrayList arrayList = new ArrayList();
        for (String str : listLJIIIZ) {
            if (str != null) {
                arrayList.add(LJIIJ(c1892360zEd, Uri.parse(str)).build());
            }
        }
        if (arrayList.size() == 0) {
            return new ImageRequest[0];
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
    }

    public static ImageRequest LJ(C1892360zEd c1892360zEd) {
        List<String> listLJIIIZ = LJIIIZ(c1892360zEd);
        if (listLJIIIZ == null || listLJIIIZ.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = listLJIIIZ.size();
        for (int i = 0; i < size; i++) {
            Uri uri = Uri.parse(listLJIIIZ.get(i));
            if (i == 0 && !UriUtil.isNetworkUri(uri)) {
                return null;
            }
            arrayList.add(uri);
        }
        ImageRequestBuilder imageRequestBuilderLJIIJ = LJIIJ(c1892360zEd, (Uri) arrayList.get(0));
        if (size > 1) {
            imageRequestBuilderLJIIJ.setBackup(arrayList.subList(1, size));
        }
        return imageRequestBuilderLJIIJ.build();
    }

    public final void LJI(C1892360zEd c1892360zEd) {
        final Uri uri;
        ImageRequest imageRequestBuild;
        Executor executorLJIIIIZZ;
        List<String> listLJIIIZ = LJIIIZ(c1892360zEd);
        if (listLJIIIZ.isEmpty()) {
            uri = c1892360zEd.LIZ;
        } else {
            uri = Uri.parse(listLJIIIZ.get(0));
        }
        boolean zLJ = C1891750zDe.LJ();
        final ImageDownloadListener imageDownloadListener = c1892360zEd.LJJIJIIJIL;
        if (this.LIZ.LJIIIIZZ(uri)) {
            if (imageDownloadListener != null) {
                if (zLJ) {
                    final File fileLJII = this.LIZ.LJII(uri);
                    LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zEw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            imageDownloadListener.onCompleted(fileLJII);
                        }
                    });
                    return;
                } else {
                    LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zEn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            imageDownloadListener.onCompleted(this.c.LIZ.LJII(uri));
                        }
                    });
                    return;
                }
            }
            return;
        }
        if (uri != null) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            String str = c1892360zEd.LJJJI;
            if (c1892360zEd.LJJIIZ == CacheChoice.CUSTOM && !TextUtils.isEmpty(str)) {
                imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
                imageRequestBuilderNewBuilderWithSource.setCustomCacheName(str);
            }
            InterfaceC1892800zFL interfaceC1892800zFL = c1892360zEd.LJJJJ;
            if (interfaceC1892800zFL != null) {
                imageRequestBuilderNewBuilderWithSource.setRequestListener(LIZIZ(interfaceC1892800zFL, c1892360zEd));
            }
            imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        } else {
            imageRequestBuild = null;
        }
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        if (imageDownloadListener == null) {
            imagePipeline.prefetchToDiskCache(imageRequestBuild, c1892360zEd.LJJIIJ);
            return;
        }
        DataSource dataSourcePrefetchToDiskCache = imagePipeline.prefetchToDiskCache(imageRequestBuild, c1892360zEd.LJJIIJ);
        C1892430zEk c1892430zEk = new C1892430zEk(this, uri, zLJ, c1892360zEd, imageDownloadListener);
        if (zLJ) {
            executorLJIIIIZZ = this.LIZIZ;
        } else {
            executorLJIIIIZZ = LJIIIIZZ(c1892360zEd);
        }
        dataSourcePrefetchToDiskCache.subscribe(c1892430zEk, executorLJIIIIZZ);
    }

    public final void LJII(C1892360zEd c1892360zEd) {
        final Uri uri;
        boolean zLJIIIIZZ;
        Executor executorLJIIIIZZ;
        final File fileLJII;
        if (c1892360zEd == null) {
            return;
        }
        try {
            List<String> listLJIIIZ = LJIIIZ(c1892360zEd);
            final boolean z = false;
            if (listLJIIIZ != null && !listLJIIIZ.isEmpty()) {
                uri = Uri.parse(listLJIIIZ.get(0));
            } else {
                uri = c1892360zEd.LIZ;
            }
            if (uri == null) {
                return;
            }
            boolean zLJ = C1891750zDe.LJ();
            final ImageDownloadListener imageDownloadListener = c1892360zEd.LJJIJIIJIL;
            final String str = c1892360zEd.LJJJI;
            if (c1892360zEd.LJJIIZ == CacheChoice.CUSTOM && !TextUtils.isEmpty(str)) {
                z = true;
            }
            if (z) {
                zLJIIIIZZ = this.LIZ.LJI(uri, str);
            } else {
                zLJIIIIZZ = this.LIZ.LJIIIIZZ(uri);
            }
            if (zLJIIIIZZ) {
                if (imageDownloadListener != null) {
                    if (zLJ) {
                        if (!z) {
                            fileLJII = this.LIZ.LJII(uri);
                        } else {
                            fileLJII = this.LIZ.LIZIZ(uri, str);
                        }
                        LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zEx
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                imageDownloadListener.onCompleted(fileLJII);
                            }
                        });
                        return;
                    }
                    LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zEj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            File fileLJII2;
                            if (z) {
                                fileLJII2 = this.e.LIZ.LIZIZ(uri, str);
                            } else {
                                fileLJII2 = this.e.LIZ.LJII(uri);
                            }
                            imageDownloadListener.onCompleted(fileLJII2);
                        }
                    });
                    return;
                }
                return;
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            if (z) {
                imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
                imageRequestBuilderNewBuilderWithSource.setCustomCacheName(str);
            }
            InterfaceC1892800zFL interfaceC1892800zFL = c1892360zEd.LJJJJ;
            if (interfaceC1892800zFL != null) {
                imageRequestBuilderNewBuilderWithSource.setRequestListener(LIZIZ(interfaceC1892800zFL, c1892360zEd));
            }
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
            if (imageDownloadListener == null) {
                imagePipeline.prefetchToDiskCache(imageRequestBuild, c1892360zEd.LJJIIJ);
                return;
            }
            DataSource dataSourcePrefetchToDiskCache = imagePipeline.prefetchToDiskCache(imageRequestBuild, c1892360zEd.LJJIIJ);
            CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequestBuild, c1892360zEd.LJJIIJ);
            C1892370zEe c1892370zEe = C1892580zEz.LIZ;
            C1892470zEo c1892470zEo = new C1892470zEo(this, c1892360zEd, imageDownloadListener);
            List<SoftReference<InterfaceC1892570zEy>> linkedList = c1892370zEe.a.get(encodedCacheKey);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                c1892370zEe.a.put(encodedCacheKey, linkedList);
            }
            linkedList.add(new SoftReference<>(c1892470zEo));
            if (!TextUtils.isEmpty(str)) {
                c1892370zEe.b.put(encodedCacheKey, str);
            }
            C1892450zEm c1892450zEm = new C1892450zEm(this, zLJ, c1892360zEd, imageDownloadListener);
            if (!zLJ) {
                executorLJIIIIZZ = LJIIIIZZ(c1892360zEd);
            } else {
                executorLJIIIIZZ = this.LIZIZ;
            }
            dataSourcePrefetchToDiskCache.subscribe(c1892450zEm, executorLJIIIIZZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lig21.loa.FrescoImageLoaderImpl", "downloadInnerWithCustomCacheName", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1891700zDZ
    public final void display(C1892360zEd c1892360zEd) {
        DraweeHolder draweeHolderCreate;
        ISmartImageView iSmartImageView = c1892360zEd.LJJIIZI;
        if (iSmartImageView instanceof SmartCircleImageView) {
            ((SmartImageView) iSmartImageView).display(c1892360zEd);
            return;
        }
        if (iSmartImageView instanceof SmartImageView) {
            ((SmartImageView) iSmartImageView).display(c1892360zEd);
            return;
        }
        ImageView imageView = c1892360zEd.LJJIJ;
        if (imageView != 0) {
            Object objLIZ = TagCompat.LIZ(imageView);
            if (objLIZ instanceof DraweeHolder) {
                draweeHolderCreate = (DraweeHolder) objLIZ;
            } else {
                draweeHolderCreate = null;
            }
            C1892380zEf c1892380zEf = new C1892380zEf();
            c1892380zEf.LIZIZ(c1892360zEd);
            if (draweeHolderCreate == null) {
                draweeHolderCreate = DraweeHolder.create(null, imageView.getContext());
                ViewOnAttachStateChangeListenerC1892400zEh viewOnAttachStateChangeListenerC1892400zEh = new ViewOnAttachStateChangeListenerC1892400zEh(draweeHolderCreate);
                draweeHolderCreate.setHierarchy(C1892350zEc.LIZIZ(imageView, c1892360zEd));
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderLIZ = C1892350zEc.LIZ(c1892360zEd, c1892380zEf, draweeHolderCreate);
                if (pipelineDraweeControllerBuilderLIZ == null) {
                    return;
                }
                draweeHolderCreate.setController(pipelineDraweeControllerBuilderLIZ.build());
                if (imageView instanceof InterfaceC1892610zF2) {
                    ((InterfaceC1892610zF2) imageView).LIZ();
                }
                if (imageView.isAttachedToWindow()) {
                    viewOnAttachStateChangeListenerC1892400zEh.onViewAttachedToWindow(imageView);
                }
                imageView.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1892400zEh);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, viewOnAttachStateChangeListenerC1892400zEh);
                TagCompat.LIZIZ(imageView, draweeHolderCreate);
            } else {
                draweeHolderCreate.onDetach();
                draweeHolderCreate.setHierarchy(C1892350zEc.LIZIZ(imageView, c1892360zEd));
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderLIZ2 = C1892350zEc.LIZ(c1892360zEd, c1892380zEf, draweeHolderCreate);
                if (pipelineDraweeControllerBuilderLIZ2 == null) {
                    return;
                }
                draweeHolderCreate.setController(pipelineDraweeControllerBuilderLIZ2.build());
                draweeHolderCreate.onAttach();
            }
            imageView.setImageDrawable(draweeHolderCreate.getTopLevelDrawable());
            return;
        }
        throw new IllegalArgumentException("Lighten:needs SmartImageView or ImageView to display, use with(view)");
    }

    @Override // X.InterfaceC1891700zDZ
    public final void loadBitmap(C1892360zEd c1892360zEd) {
        ImageRequest imageRequestLJ;
        BaseImageUrlModel baseImageUrlModel = c1892360zEd.LJJIZ;
        if (baseImageUrlModel != null && !baseImageUrlModel.LIZ()) {
            if (C1891750zDe.LIZJ().intValue() > 0 && (imageRequestLJ = LJ(c1892360zEd)) != null) {
                DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(imageRequestLJ, c1892360zEd.LJJIIJ);
                ImageLoadListener imageLoadListener = c1892360zEd.LJJIJIL;
                if (imageLoadListener != null) {
                    dataSourceFetchDecodedImage.subscribe(new C1892180zEL(this, dataSourceFetchDecodedImage, c1892360zEd, imageLoadListener), this.LIZIZ);
                    return;
                }
                return;
            }
            ImageRequest[] imageRequestArrLIZJ = LIZJ(c1892360zEd);
            if (imageRequestArrLIZJ.length == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (ImageRequest imageRequest : imageRequestArrLIZJ) {
                if (imageRequest != null) {
                    arrayList.add(Fresco.getImagePipeline().getDataSourceSupplier(imageRequest, c1892360zEd.LJJIIJ, ImageRequest.RequestLevel.FULL_FETCH));
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            DataSource dataSource = FirstAvailableDataSourceSupplier.create(arrayList).get();
            ImageLoadListener imageLoadListener2 = c1892360zEd.LJJIJIL;
            if (imageLoadListener2 != null) {
                dataSource.subscribe(new C1892180zEL(this, dataSource, c1892360zEd, imageLoadListener2), this.LIZIZ);
                return;
            }
            return;
        }
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage2 = ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(LIZ(c1892360zEd, c1892360zEd.LIZ), c1892360zEd.LJJIIJ);
        ImageLoadListener imageLoadListener3 = c1892360zEd.LJJIJIL;
        if (imageLoadListener3 != null) {
            dataSourceFetchDecodedImage2.subscribe(new C1892180zEL(this, dataSourceFetchDecodedImage2, c1892360zEd, imageLoadListener3), this.LIZIZ);
        }
    }

    public static ImageRequest LIZ(C1892360zEd c1892360zEd, Uri uri) {
        if (uri == null) {
            return null;
        }
        return LJIIJ(c1892360zEd, uri).build();
    }

    public static BaseRequestListener LIZIZ(final InterfaceC1892800zFL interfaceC1892800zFL, final C1892360zEd c1892360zEd) {
        if (C1891750zDe.LIZLLL()) {
            final WeakReference weakReference = new WeakReference(c1892360zEd);
            final WeakReference weakReference2 = new WeakReference(interfaceC1892800zFL);
            return new BaseRequestListener() { // from class: X.0zFJ
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestCancellation(String str) {
                    InterfaceC1892800zFL interfaceC1892800zFL2 = (InterfaceC1892800zFL) weakReference2.get();
                    if (interfaceC1892800zFL2 != null) {
                        interfaceC1892800zFL2.onRequestCancellation(str);
                    }
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
                public final void onUltimateProducerReached(String str, String str2, boolean z) {
                    InterfaceC1892800zFL interfaceC1892800zFL2 = (InterfaceC1892800zFL) weakReference2.get();
                    if (interfaceC1892800zFL2 != null) {
                        interfaceC1892800zFL2.onUltimateProducerReached(str, str2, z);
                    }
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                    C1892360zEd c1892360zEd2 = (C1892360zEd) weakReference.get();
                    InterfaceC1892800zFL interfaceC1892800zFL2 = (InterfaceC1892800zFL) weakReference2.get();
                    if (interfaceC1892800zFL2 != null && c1892360zEd2 != null) {
                        if (imageRequest != null) {
                            interfaceC1892800zFL2.onRequestSuccess(imageRequest.getSourceUri(), c1892360zEd2, str, z);
                        } else {
                            interfaceC1892800zFL2.onRequestSuccess(null, c1892360zEd2, str, z);
                        }
                    }
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                    C1892360zEd c1892360zEd2 = (C1892360zEd) weakReference.get();
                    InterfaceC1892800zFL interfaceC1892800zFL2 = (InterfaceC1892800zFL) weakReference2.get();
                    if (interfaceC1892800zFL2 != null && c1892360zEd2 != null) {
                        if (imageRequest != null) {
                            interfaceC1892800zFL2.onRequestFailure(imageRequest.getSourceUri(), c1892360zEd2, str, th, z);
                        } else {
                            interfaceC1892800zFL2.onRequestFailure(null, c1892360zEd2, str, th, z);
                        }
                    }
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                    C1892360zEd c1892360zEd2 = (C1892360zEd) weakReference.get();
                    InterfaceC1892800zFL interfaceC1892800zFL2 = (InterfaceC1892800zFL) weakReference2.get();
                    if (interfaceC1892800zFL2 != null && c1892360zEd2 != null) {
                        if (imageRequest != null) {
                            interfaceC1892800zFL2.onRequestStart(imageRequest.getSourceUri(), c1892360zEd2, obj, str, z);
                        } else {
                            interfaceC1892800zFL2.onRequestStart(null, c1892360zEd2, obj, str, z);
                        }
                    }
                }
            };
        }
        return new BaseRequestListener() { // from class: X.0zFK
            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestCancellation(String str) {
                InterfaceC1892800zFL interfaceC1892800zFL2 = interfaceC1892800zFL;
                if (interfaceC1892800zFL2 != null) {
                    interfaceC1892800zFL2.onRequestCancellation(str);
                }
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
            public final void onUltimateProducerReached(String str, String str2, boolean z) {
                InterfaceC1892800zFL interfaceC1892800zFL2 = interfaceC1892800zFL;
                if (interfaceC1892800zFL2 != null) {
                    interfaceC1892800zFL2.onUltimateProducerReached(str, str2, z);
                }
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                InterfaceC1892800zFL interfaceC1892800zFL2 = interfaceC1892800zFL;
                if (interfaceC1892800zFL2 != null) {
                    if (imageRequest != null) {
                        interfaceC1892800zFL2.onRequestSuccess(imageRequest.getSourceUri(), c1892360zEd, str, z);
                    } else {
                        interfaceC1892800zFL2.onRequestSuccess(null, c1892360zEd, str, z);
                    }
                }
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                InterfaceC1892800zFL interfaceC1892800zFL2 = interfaceC1892800zFL;
                if (interfaceC1892800zFL2 != null) {
                    if (imageRequest != null) {
                        interfaceC1892800zFL2.onRequestFailure(imageRequest.getSourceUri(), c1892360zEd, str, th, z);
                    } else {
                        interfaceC1892800zFL2.onRequestFailure(null, c1892360zEd, str, th, z);
                    }
                }
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                InterfaceC1892800zFL interfaceC1892800zFL2 = interfaceC1892800zFL;
                if (interfaceC1892800zFL2 != null) {
                    if (imageRequest != null) {
                        interfaceC1892800zFL2.onRequestStart(imageRequest.getSourceUri(), c1892360zEd, obj, str, z);
                    } else {
                        interfaceC1892800zFL2.onRequestStart(null, c1892360zEd, obj, str, z);
                    }
                }
            }
        };
    }

    public static RoundingParams LJFF(RoundingParams roundingParams, CircleOptions circleOptions) {
        RoundingParams.RoundingMethod roundingMethod;
        if (circleOptions == null) {
            return roundingParams;
        }
        if (roundingParams == null) {
            roundingParams = new RoundingParams();
        }
        C1892540zEv c1892540zEv = circleOptions.LJFF;
        if (c1892540zEv != null) {
            roundingParams.setCornersRadii(c1892540zEv.LIZ, c1892540zEv.LIZIZ, c1892540zEv.LIZJ, c1892540zEv.LIZLLL);
        } else {
            float f = circleOptions.LIZLLL;
            if (f > 0.0f) {
                roundingParams.setCornersRadius(f);
            }
        }
        roundingParams.setRoundAsCircle(circleOptions.LIZJ);
        roundingParams.setBorderWidth(circleOptions.LIZ);
        roundingParams.setBorderColor(circleOptions.LIZIZ);
        roundingParams.setOverlayColor(0);
        roundingParams.setPadding(circleOptions.LJ);
        if (circleOptions.LJI == CircleOptions.RoundingMethod.OVERLAY_COLOR) {
            roundingMethod = RoundingParams.RoundingMethod.OVERLAY_COLOR;
        } else {
            roundingMethod = RoundingParams.RoundingMethod.BITMAP_ONLY;
        }
        roundingParams.setRoundingMethod(roundingMethod);
        return roundingParams;
    }

    public static void LJIIJJI(C1892360zEd c1892360zEd, boolean z) {
        ImageRequest imageRequestLJ;
        if (c1892360zEd == null) {
            return;
        }
        c1892360zEd.LJJIII = ImagePiplinePriority.LOW;
        BaseImageUrlModel baseImageUrlModel = c1892360zEd.LJJIZ;
        if (baseImageUrlModel != null && !baseImageUrlModel.LIZ()) {
            if (C1891750zDe.LIZJ().intValue() > 0 && (imageRequestLJ = LJ(c1892360zEd)) != null) {
                if (z) {
                    Fresco.getImagePipeline().prefetchToDiskCache(imageRequestLJ, c1892360zEd.LJJIIJ, LIZLLL(c1892360zEd));
                    return;
                } else {
                    Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestLJ, c1892360zEd.LJJIIJ);
                    return;
                }
            }
            ImageRequest[] imageRequestArrLIZJ = LIZJ(c1892360zEd);
            if (imageRequestArrLIZJ.length == 0) {
                return;
            }
            if (z) {
                Fresco.getImagePipeline().prefetchToDiskCache(imageRequestArrLIZJ[0], c1892360zEd.LJJIIJ, LIZLLL(c1892360zEd));
                return;
            } else {
                Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestArrLIZJ[0], c1892360zEd.LJJIIJ);
                return;
            }
        }
        ImageRequest imageRequestLIZ = LIZ(c1892360zEd, c1892360zEd.LIZ);
        if (z) {
            Fresco.getImagePipeline().prefetchToDiskCache(imageRequestLIZ, c1892360zEd.LJJIIJ, LIZLLL(c1892360zEd));
        } else {
            Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestLIZ, c1892360zEd.LJJIIJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.imagepipeline.request.ImageRequestBuilder LJIIJ(X.C1892360zEd r7, android.net.Uri r8) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1892340zEb.LJIIJ(X.0zEd, android.net.Uri):com.facebook.imagepipeline.request.ImageRequestBuilder");
    }
}
