package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.TriState;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.JobScheduler;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0z7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1888240z7z extends AbstractC1887910z7S<EncodedImage, EncodedImage> {
    public final BufferedDiskCache LIZJ;
    public final BufferedDiskCache LIZLLL;
    public final HashMap<String, BufferedDiskCache> LJ;
    public final CacheKeyFactory LJFF;
    public final /* synthetic */ C1888260z81 LJI;
    public final InterfaceC1888400z8F mImageTranscoderFactory;
    public boolean mIsCancelled;
    public final boolean mIsResizingEnabled;
    public final JobScheduler mJobScheduler;
    public final ProducerContext mProducerContext;

    public final void LIZJ(EncodedImage encodedImage, int i) {
        if (!AbstractC1887410z6e.isNotLast(i) && !AbstractC1887410z6e.statusHasAnyFlag(i, 10) && encodedImage.getImageFormat() != ImageFormat.UNKNOWN) {
            ImageRequest imageRequest = this.mProducerContext.getImageRequest();
            if (!imageRequest.isResizedImageDiskCacheActuallyEnabled()) {
                return;
            }
            CacheKey resizedImageCacheKey = this.LJFF.getResizedImageCacheKey(imageRequest, this.mProducerContext.getCallerContext());
            if (imageRequest.getCacheChoice() == ImageRequest.CacheChoice.SMALL) {
                this.LIZLLL.put(resizedImageCacheKey, encodedImage);
                return;
            }
            if (imageRequest.getCacheChoice() == ImageRequest.CacheChoice.CUSTOM) {
                BufferedDiskCache bufferedDiskCache = this.LJ.get(imageRequest.getCustomCacheName());
                if (bufferedDiskCache != null) {
                    bufferedDiskCache.put(resizedImageCacheKey, encodedImage);
                    return;
                }
                return;
            }
            this.LIZJ.put(resizedImageCacheKey, encodedImage);
        }
    }

    @Override // X.AbstractC1887410z6e
    public final void onNewResultImpl(Object obj, int i) {
        EncodedImage encodedImage = (EncodedImage) obj;
        if (!this.mIsCancelled) {
            boolean zIsLast = AbstractC1887410z6e.isLast(i);
            if (encodedImage == null) {
                if (zIsLast) {
                    getConsumer().onNewResult(null, 1);
                    return;
                }
                return;
            }
            ImageRequest imageRequest = this.mProducerContext.getImageRequest();
            InterfaceC1888340z89 interfaceC1888340z89CreateImageTranscoder = this.mImageTranscoderFactory.createImageTranscoder(encodedImage.getImageFormat(), this.mIsResizingEnabled);
            Preconditions.checkNotNull(interfaceC1888340z89CreateImageTranscoder);
            TriState triStateShouldTransform = C1888260z81.shouldTransform(imageRequest, encodedImage, interfaceC1888340z89CreateImageTranscoder);
            if (!zIsLast && triStateShouldTransform == TriState.UNSET) {
                return;
            }
            if (triStateShouldTransform != TriState.YES) {
                if (!this.mProducerContext.getImageRequest().getRotationOptions().canDeferUntilRendered() && encodedImage.getRotationAngle() != 0 && encodedImage.getRotationAngle() != -1) {
                    EncodedImage encodedImageCloneOrNull = EncodedImage.cloneOrNull(encodedImage);
                    encodedImage.close();
                    encodedImageCloneOrNull.setRotationAngle(0);
                    encodedImage = encodedImageCloneOrNull;
                }
                getConsumer().onNewResult(encodedImage, i);
                return;
            }
            if (!this.mJobScheduler.updateJob(encodedImage, i)) {
                return;
            }
            if (!zIsLast && !this.mProducerContext.isIntermediateResultExpected()) {
                return;
            }
            this.mJobScheduler.scheduleJob();
        }
    }

    public void doTransformAndCache(EncodedImage encodedImage, int i, InterfaceC1888340z89 interfaceC1888340z89) throws Throwable {
        this.mProducerContext.getListener().onProducerStart(this.mProducerContext.getId(), "ResizedImageDiskCacheWriteProducer");
        ImageRequest imageRequest = this.mProducerContext.getImageRequest();
        AbstractC1888620z8b abstractC1888620z8bNewOutputStream = this.LJI.mPooledByteBufferFactory.newOutputStream();
        try {
            C1888360z8B c1888360z8BTranscode = interfaceC1888340z89.transcode(encodedImage, abstractC1888620z8bNewOutputStream, imageRequest.getRotationOptions(), imageRequest.getResizeOptions(), null, 85);
            if (c1888360z8BTranscode.getTranscodeStatus() != 2) {
                ImmutableMap immutableMapLIZIZ = LIZIZ(encodedImage, imageRequest.getResizeOptions(), c1888360z8BTranscode, interfaceC1888340z89.getIdentifier());
                CloseableReference closeableReferenceOf = CloseableReference.of(abstractC1888620z8bNewOutputStream.toByteBuffer());
                try {
                    EncodedImage encodedImage2 = new EncodedImage((CloseableReference<PooledByteBuffer>) closeableReferenceOf);
                    encodedImage2.setImageFormat(DefaultImageFormats.JPEG);
                    try {
                        encodedImage2.parseMetaData();
                        LIZJ(encodedImage2, i);
                        this.mProducerContext.getListener().onProducerFinishWithSuccess(this.mProducerContext.getId(), "ResizedImageDiskCacheWriteProducer", immutableMapLIZIZ);
                        if (c1888360z8BTranscode.getTranscodeStatus() != 1) {
                            i |= 16;
                        }
                        getConsumer().onNewResult(encodedImage2, i);
                        return;
                    } finally {
                        EncodedImage.closeSafely(encodedImage2);
                    }
                } finally {
                    CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
                }
            }
            throw new RuntimeException("Error while transcoding the image");
        } catch (Exception e) {
            this.mProducerContext.getListener().onProducerFinishWithFailure(this.mProducerContext.getId(), "ResizedImageDiskCacheWriteProducer", e, null);
            if (AbstractC1887410z6e.isLast(i)) {
                getConsumer().onFailure(e);
            }
        } finally {
            abstractC1888620z8bNewOutputStream.close();
        }
    }

    public final ImmutableMap LIZIZ(EncodedImage encodedImage, ResizeOptions resizeOptions, C1888360z8B c1888360z8B, String str) {
        String strRelease;
        if (!this.mProducerContext.getListener().requiresExtraMap(this.mProducerContext.getId())) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(encodedImage.getWidth());
        sb.append("x");
        sb.append(encodedImage.getHeight());
        String strRelease2 = StringBuilderCache.release(sb);
        if (resizeOptions != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(resizeOptions.width);
            sb2.append("x");
            sb2.append(resizeOptions.height);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "Unspecified";
        }
        HashMap map = new HashMap();
        map.put("Image format", String.valueOf(encodedImage.getImageFormat()));
        map.put("Original size", strRelease2);
        map.put("Requested size", strRelease);
        map.put("queueTime", String.valueOf(this.mJobScheduler.getQueuedTime()));
        map.put("Transcoder id", str);
        map.put("Transcoding result", String.valueOf(c1888360z8B));
        return ImmutableMap.copyOf((Map) map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1888240z7z(C1888260z81 c1888260z81, final Consumer<EncodedImage> consumer, ProducerContext producerContext, boolean z, InterfaceC1888400z8F interfaceC1888400z8F, BufferedDiskCache bufferedDiskCache, BufferedDiskCache bufferedDiskCache2, HashMap<String, BufferedDiskCache> map, CacheKeyFactory cacheKeyFactory) {
        super(consumer);
        this.LJI = c1888260z81;
        this.mProducerContext = producerContext;
        this.mIsResizingEnabled = z;
        this.mImageTranscoderFactory = interfaceC1888400z8F;
        this.LIZJ = bufferedDiskCache;
        this.LIZLLL = bufferedDiskCache2;
        this.LJ = map;
        this.LJFF = cacheKeyFactory;
        final Priority priority = producerContext.getPriority();
        this.mJobScheduler = new JobScheduler(c1888260z81.mExecutor, new AbstractC1887700z77(priority) { // from class: X.0z86
            @Override // X.InterfaceC1887920z7T
            public void run(EncodedImage encodedImage, int i) throws Throwable {
                C1888240z7z c1888240z7z = this.LIZIZ;
                InterfaceC1888340z89 interfaceC1888340z89CreateImageTranscoder = c1888240z7z.mImageTranscoderFactory.createImageTranscoder(encodedImage.getImageFormat(), this.LIZIZ.mIsResizingEnabled);
                Preconditions.checkNotNull(interfaceC1888340z89CreateImageTranscoder);
                c1888240z7z.doTransformAndCache(encodedImage, i, interfaceC1888340z89CreateImageTranscoder);
            }
        }, 100);
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z88
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                this.LIZIZ.mJobScheduler.clearJob();
                this.LIZIZ.mIsCancelled = true;
                consumer.onCancellation();
            }

            @Override // X.C1887250z6O, X.InterfaceC1885640z3n
            public void onIsIntermediateResultExpectedChanged() {
                if (this.LIZIZ.mProducerContext.isIntermediateResultExpected()) {
                    this.LIZIZ.mJobScheduler.scheduleJob();
                }
            }
        });
    }
}
