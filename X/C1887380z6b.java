package X;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.BitmapCacheUtil;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;

/* renamed from: X.0z6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1887380z6b implements InterfaceC1887230z6M<CloseableReference<CloseableImage>> {
    public final CacheKeyFactory LIZ;
    public final InterfaceC1887230z6M<CloseableReference<CloseableImage>> LIZIZ;
    public boolean isFallBackToMainMemory;
    public boolean isPrefetch;
    public boolean isSrPost;
    public final MemoryCache<CacheKey, CloseableImage> mBigImgMemoryCache;
    public final MemoryCache<CacheKey, CloseableImage> mMemoryCache;
    public final MemoryCache<CacheKey, CloseableImage> mPrefetchImgMemoryCache;

    public String LIZ() {
        return "BitmapMemoryCacheProducer";
    }

    @Override // X.InterfaceC1887230z6M
    public void produceResults(Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext) {
        boolean z;
        boolean z2;
        MemoryCache<CacheKey, CloseableImage> memoryCache;
        CloseableReference<CloseableImage> closeableReference;
        Map<String, String> mapOf;
        boolean z3;
        boolean zIsTracing;
        Map<String, String> mapOf2;
        MemoryCache<CacheKey, CloseableImage> memoryCache2;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("BitmapMemoryCacheProducer#produceResults");
            }
            ProducerListener listener = producerContext.getListener();
            String id = producerContext.getId();
            listener.onProducerStart(id, LIZ());
            ImageRequest imageRequest = producerContext.getImageRequest();
            Object callerContext = producerContext.getCallerContext();
            if (producerContext.getImageRequest() != null && producerContext.getImageRequest().isOptPrefetch()) {
                z = true;
            } else {
                z = false;
            }
            this.isPrefetch = z;
            if (producerContext.getImageRequest() != null && producerContext.getImageRequest().isFallBackToMainMemory()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.isFallBackToMainMemory = z2;
            if (imageRequest.getPostprocessor() != null) {
                this.isSrPost = "SRPostProcessor".equalsIgnoreCase(imageRequest.getPostprocessor().getName());
            } else {
                this.isSrPost = false;
            }
            CacheKey reuseOptCacheKey = C1888460z8L.getReuseOptCacheKey(this.LIZ.getBitmapCacheKey(imageRequest, callerContext));
            Map<String, String> mapOf3 = null;
            if (((!ImagePipelineFactory.getInstance().isEnableBigImgCache() && !ImagePipelineConfig.getInstance().isEnableBigImgCache()) || (memoryCache = this.mBigImgMemoryCache) == null || (closeableReference = memoryCache.get(reuseOptCacheKey)) == null) && (closeableReference = this.mMemoryCache.get(reuseOptCacheKey)) == null && ((ImagePipelineFactory.getInstance().isSplitPrefetchCache() || ImagePipelineConfig.getInstance().isEnablePrefetchImgCache()) && (memoryCache2 = this.mPrefetchImgMemoryCache) != null)) {
                closeableReference = memoryCache2.get(reuseOptCacheKey);
            }
            if (closeableReference != null) {
                if (closeableReference.get().getQualityInfo().isOfFullQuality() && !closeableReference.get().isThumbCache()) {
                    z3 = true;
                    String strLIZ = LIZ();
                    if (listener.requiresExtraMap(id)) {
                        mapOf2 = ImmutableMap.of("cached_value_found", "true");
                    } else {
                        mapOf2 = null;
                    }
                    listener.onProducerFinishWithSuccess(id, strLIZ, mapOf2);
                    listener.onUltimateProducerReached(id, LIZ(), true);
                    consumer.onProgressUpdate(1.0f);
                } else {
                    z3 = false;
                }
                consumer.onNewResult(closeableReference, AbstractC1887410z6e.simpleStatusForIsLast(z3));
                closeableReference.close();
                if (z3) {
                    if (zIsTracing) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (producerContext.getLowestPermittedRequestLevel().getValue() >= ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE.getValue()) {
                String strLIZ2 = LIZ();
                if (listener.requiresExtraMap(id)) {
                    mapOf = ImmutableMap.of("cached_value_found", "false");
                } else {
                    mapOf = null;
                }
                listener.onProducerFinishWithSuccess(id, strLIZ2, mapOf);
                listener.onUltimateProducerReached(id, LIZ(), false);
                consumer.onNewResult(null, 1);
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                    return;
                }
                return;
            }
            Consumer<CloseableReference<CloseableImage>> consumerLIZIZ = LIZIZ(consumer, reuseOptCacheKey, producerContext.getImageRequest().isMemoryCacheEnabled());
            String strLIZ3 = LIZ();
            if (listener.requiresExtraMap(id)) {
                mapOf3 = ImmutableMap.of("cached_value_found", "false");
            }
            listener.onProducerFinishWithSuccess(id, strLIZ3, mapOf3);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("mInputProducer.produceResult");
            }
            this.LIZIZ.produceResults(consumerLIZIZ, producerContext);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public Consumer<CloseableReference<CloseableImage>> LIZIZ(final Consumer<CloseableReference<CloseableImage>> consumer, final CacheKey cacheKey, final boolean z) {
        return new AbstractC1887910z7S<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>>(consumer) { // from class: X.0z6c
            @Override // X.AbstractC1887410z6e
            public void onNewResultImpl(CloseableReference<CloseableImage> closeableReference, int i) {
                MemoryCache<CacheKey, CloseableImage> memoryCache;
                MemoryCache<CacheKey, CloseableImage> memoryCache2;
                MemoryCache<CacheKey, CloseableImage> memoryCache3;
                CloseableReference<CloseableImage> closeableReference2;
                MemoryCache<CacheKey, CloseableImage> memoryCache4;
                boolean zIsTracing;
                try {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.beginSection("BitmapMemoryCacheProducer#onNewResultImpl");
                    }
                    boolean zIsLast = AbstractC1887410z6e.isLast(i);
                    CloseableReference<CloseableImage> closeableReferenceCache = null;
                    if (closeableReference == null) {
                        if (zIsLast) {
                            getConsumer().onNewResult(null, i);
                        }
                        if (zIsTracing) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (!closeableReference.get().isStateful() && !AbstractC1887410z6e.statusHasFlag(i, 8)) {
                        if (!zIsLast) {
                            CacheKey reuseOptCacheKey = C1888460z8L.getReuseOptCacheKey(cacheKey);
                            if (((ImagePipelineFactory.getInstance().isEnableBigImgCache() || ImagePipelineConfig.getInstance().isEnableBigImgCache()) && (memoryCache3 = this.LJ.mBigImgMemoryCache) != null && (closeableReference2 = memoryCache3.get(reuseOptCacheKey)) != null) || (closeableReference2 = this.LJ.mMemoryCache.get(reuseOptCacheKey)) != null || ((ImagePipelineFactory.getInstance().isSplitPrefetchCache() || ImagePipelineConfig.getInstance().isEnablePrefetchImgCache()) && (memoryCache4 = this.LJ.mPrefetchImgMemoryCache) != null && (closeableReference2 = memoryCache4.get(reuseOptCacheKey)) != null)) {
                                try {
                                    QualityInfo qualityInfo = closeableReference.get().getQualityInfo();
                                    QualityInfo qualityInfo2 = closeableReference2.get().getQualityInfo();
                                    if (qualityInfo2.isOfFullQuality() || qualityInfo2.getQuality() >= qualityInfo.getQuality()) {
                                        getConsumer().onNewResult(closeableReference2, i);
                                        if (C2399681Iq3.isTracing()) {
                                            C2399681Iq3.endSection();
                                            return;
                                        }
                                        return;
                                    }
                                } finally {
                                    CloseableReference.closeSafely(closeableReference2);
                                }
                            }
                        }
                        if (z && (!this.LJ.isSrPost || C1889150z9S.isSavePrePostBitmap())) {
                            BitmapCacheUtil.insertReuseBitmapCacheMap(cacheKey);
                            if (this.LJ.isPrefetch && ((ImagePipelineFactory.getInstance().isSplitPrefetchCache() || ImagePipelineConfig.getInstance().isEnablePrefetchImgCache()) && (memoryCache2 = this.LJ.mPrefetchImgMemoryCache) != null)) {
                                closeableReferenceCache = memoryCache2.cache(cacheKey, closeableReference);
                            } else if ((ImagePipelineFactory.getInstance().isEnableBigImgCache() || ImagePipelineConfig.getInstance().isEnableBigImgCache()) && closeableReference.get() != null && closeableReference.get().getSizeInBytes() > ImagePipelineFactory.getInstance().getBigImgSizeLimit() && (memoryCache = this.LJ.mBigImgMemoryCache) != null) {
                                closeableReferenceCache = memoryCache.cache(cacheKey, closeableReference);
                                if (closeableReferenceCache == null) {
                                    C1887380z6b c1887380z6b = this.LJ;
                                    if (c1887380z6b.isFallBackToMainMemory) {
                                        closeableReferenceCache = c1887380z6b.mMemoryCache.cache(cacheKey, closeableReference);
                                    }
                                }
                            } else {
                                closeableReferenceCache = this.LJ.mMemoryCache.cache(cacheKey, closeableReference);
                            }
                        }
                        if (zIsLast) {
                            try {
                                getConsumer().onProgressUpdate(1.0f);
                            } finally {
                                CloseableReference.closeSafely(closeableReferenceCache);
                            }
                        }
                        Consumer<CloseableReference<CloseableImage>> consumer2 = getConsumer();
                        if (closeableReferenceCache != null) {
                            closeableReference = closeableReferenceCache;
                        }
                        consumer2.onNewResult(closeableReference, i);
                        if (C2399681Iq3.isTracing()) {
                            C2399681Iq3.endSection();
                            return;
                        }
                        return;
                    }
                    getConsumer().onNewResult(closeableReference, i);
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                } finally {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                }
            }
        };
    }

    public C1887380z6b(MemoryCache<CacheKey, CloseableImage> memoryCache, CacheKeyFactory cacheKeyFactory, InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6M) {
        InstrumentedMemoryCache<CacheKey, CloseableImage> bigImgBitmapMemoryCache;
        this.mMemoryCache = memoryCache;
        if (!ImagePipelineFactory.getInstance().isEnableBigImgCache() && !ImagePipelineConfig.getInstance().isEnableBigImgCache()) {
            bigImgBitmapMemoryCache = null;
        } else {
            bigImgBitmapMemoryCache = ImagePipelineFactory.getInstance().getBigImgBitmapMemoryCache();
        }
        this.mBigImgMemoryCache = bigImgBitmapMemoryCache;
        this.mPrefetchImgMemoryCache = (ImagePipelineFactory.getInstance().isSplitPrefetchCache() || ImagePipelineConfig.getInstance().isEnablePrefetchImgCache()) ? ImagePipelineFactory.getInstance().getPrefetchImgBitmapMemoryCache() : null;
        this.LIZ = cacheKeyFactory;
        this.LIZIZ = interfaceC1887230z6M;
    }
}
