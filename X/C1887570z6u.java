package X;

import bolts.Continuation;
import bolts.Task;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0z6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887570z6u implements InterfaceC1887230z6M<EncodedImage> {
    public final BufferedDiskCache LIZ;
    public final CacheKeyFactory LIZIZ;
    public final InterfaceC1888230z7y LIZJ;
    public final InterfaceC1889000z9D LIZLLL;
    public final InterfaceC1887230z6M<EncodedImage> LJ;

    public static boolean isTaskCancelled(Task<?> task) {
        if (!task.isCancelled()) {
            if (task.isFaulted() && (task.getError() instanceof CancellationException)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<EncodedImage> consumer, final ProducerContext producerContext) {
        ImageRequest imageRequest = producerContext.getImageRequest();
        if (!imageRequest.isDiskCacheEnabled()) {
            this.LJ.produceResults(consumer, producerContext);
            return;
        }
        producerContext.getListener().onProducerStart(producerContext.getId(), "PartialDiskCacheProducer");
        final CacheKey encodedCacheKey = this.LIZIZ.getEncodedCacheKey(imageRequest, imageRequest.getSourceUri().buildUpon().appendQueryParameter("fresco_partial", "true").build(), producerContext.getCallerContext());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Task<EncodedImage> task = this.LIZ.get(encodedCacheKey, atomicBoolean);
        final String id = producerContext.getId();
        final ProducerListener listener = producerContext.getListener();
        task.continueWith(new Continuation<EncodedImage, Void>() { // from class: X.0z6v
            @Override // bolts.Continuation
            public Void then(Task<EncodedImage> task2) {
                if (C1887570z6u.isTaskCancelled(task2)) {
                    listener.onProducerFinishWithCancellation(id, "PartialDiskCacheProducer", null);
                    consumer.onCancellation();
                    return null;
                }
                if (task2.isFaulted()) {
                    listener.onProducerFinishWithFailure(id, "PartialDiskCacheProducer", task2.getError(), null);
                    this.f.startInputProducer(consumer, producerContext, encodedCacheKey, null);
                    return null;
                }
                EncodedImage result = task2.getResult();
                if (result != null) {
                    ProducerListener producerListener = listener;
                    String str = id;
                    producerListener.onProducerFinishWithSuccess(str, "PartialDiskCacheProducer", C1887570z6u.LIZ(producerListener, str, true, result.getSize()));
                    C1791730wcK max = C1791730wcK.toMax(result.getSize() - 1);
                    result.setBytesRange(max);
                    int size = result.getSize();
                    ImageRequest imageRequest2 = producerContext.getImageRequest();
                    if (max.contains(imageRequest2.getBytesRange())) {
                        listener.onUltimateProducerReached(id, "PartialDiskCacheProducer", true);
                        consumer.onNewResult(result, 9);
                        return null;
                    }
                    consumer.onNewResult(result, 8);
                    ImageRequestBuilder imageRequestBuilderFromRequest = ImageRequestBuilder.fromRequest(imageRequest2);
                    imageRequestBuilderFromRequest.setBytesRange(C1791730wcK.from(size - 1));
                    this.f.startInputProducer(consumer, new C1887420z6f(imageRequestBuilderFromRequest.build(), producerContext), encodedCacheKey, result);
                    return null;
                }
                ProducerListener producerListener2 = listener;
                String str2 = id;
                producerListener2.onProducerFinishWithSuccess(str2, "PartialDiskCacheProducer", C1887570z6u.LIZ(producerListener2, str2, false, 0));
                this.f.startInputProducer(consumer, producerContext, encodedCacheKey, result);
                return null;
            }
        });
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z6w
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                atomicBoolean.set(true);
            }
        });
    }

    public void startInputProducer(final Consumer<EncodedImage> consumer, ProducerContext producerContext, final CacheKey cacheKey, final EncodedImage encodedImage) {
        final BufferedDiskCache bufferedDiskCache = this.LIZ;
        final InterfaceC1888230z7y interfaceC1888230z7y = this.LIZJ;
        final InterfaceC1889000z9D interfaceC1889000z9D = this.LIZLLL;
        this.LJ.produceResults(new AbstractC1887910z7S<EncodedImage, EncodedImage>(consumer, bufferedDiskCache, cacheKey, interfaceC1888230z7y, interfaceC1889000z9D, encodedImage) { // from class: X.0z6x
            public final BufferedDiskCache LIZJ;
            public final CacheKey LIZLLL;
            public final InterfaceC1888230z7y LJ;
            public final InterfaceC1889000z9D LJFF;
            public final EncodedImage LJI;

            public final void LIZLLL(AbstractC1888620z8b abstractC1888620z8b) throws Throwable {
                EncodedImage encodedImage2;
                CloseableReference closeableReferenceOf = CloseableReference.of(abstractC1888620z8b.toByteBuffer());
                try {
                    encodedImage2 = new EncodedImage((CloseableReference<PooledByteBuffer>) closeableReferenceOf);
                } catch (Throwable th) {
                    th = th;
                    encodedImage2 = null;
                }
                try {
                    encodedImage2.parseMetaData();
                    getConsumer().onNewResult(encodedImage2, 1);
                    EncodedImage.closeSafely(encodedImage2);
                    CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
                } catch (Throwable th2) {
                    th = th2;
                    EncodedImage.closeSafely(encodedImage2);
                    CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
                    throw th;
                }
            }

            public final AbstractC1888620z8b LIZJ(EncodedImage encodedImage2, EncodedImage encodedImage3) throws IOException {
                AbstractC1888620z8b abstractC1888620z8bNewOutputStream = this.LJ.newOutputStream(encodedImage3.getSize() + encodedImage3.getBytesRange().from);
                LIZIZ(encodedImage2.getInputStream(), abstractC1888620z8bNewOutputStream, encodedImage3.getBytesRange().from);
                LIZIZ(encodedImage3.getInputStream(), abstractC1888620z8bNewOutputStream, encodedImage3.getSize());
                return abstractC1888620z8bNewOutputStream;
            }

            @Override // X.AbstractC1887410z6e
            public void onNewResultImpl(EncodedImage encodedImage2, int i) {
                if (AbstractC1887410z6e.isNotLast(i)) {
                    return;
                }
                if (this.LJI != null) {
                    try {
                        if (encodedImage2.getBytesRange() != null) {
                            try {
                                LIZLLL(LIZJ(this.LJI, encodedImage2));
                            } catch (IOException e) {
                                FLog.e("PartialDiskCacheProducer", "Error while merging image data", e);
                                getConsumer().onFailure(e);
                            }
                            encodedImage2.close();
                            this.LJI.close();
                            this.LIZJ.remove(this.LIZLLL);
                            return;
                        }
                    } catch (Throwable th) {
                        encodedImage2.close();
                        this.LJI.close();
                        throw th;
                    }
                }
                if (AbstractC1887410z6e.statusHasFlag(i, 8) && AbstractC1887410z6e.isLast(i) && encodedImage2.getImageFormat() != ImageFormat.UNKNOWN) {
                    this.LIZJ.put(this.LIZLLL, encodedImage2);
                    getConsumer().onNewResult(encodedImage2, i);
                } else {
                    getConsumer().onNewResult(encodedImage2, i);
                }
            }

            public final void LIZIZ(InputStream inputStream, AbstractC1888620z8b abstractC1888620z8b, int i) throws IOException {
                byte[] bArr = this.LJFF.get(16384);
                int i2 = i;
                while (i2 > 0) {
                    try {
                        int i3 = inputStream.read(bArr, 0, Math.min(16384, i2));
                        if (i3 < 0) {
                            break;
                        } else if (i3 > 0) {
                            abstractC1888620z8b.write(bArr, 0, i3);
                            i2 -= i3;
                        }
                    } finally {
                        this.LJFF.release(bArr);
                    }
                }
                if (i2 <= 0) {
                } else {
                    throw new IOException(String.format(null, "Failed to read %d bytes - finished %d short", Integer.valueOf(i), Integer.valueOf(i2)));
                }
            }

            {
                this.LIZJ = bufferedDiskCache;
                this.LIZLLL = cacheKey;
                this.LJ = interfaceC1888230z7y;
                this.LJFF = interfaceC1889000z9D;
                this.LJI = encodedImage;
            }
        }, producerContext);
    }

    public static Map<String, String> LIZ(ProducerListener producerListener, String str, boolean z, int i) {
        if (!producerListener.requiresExtraMap(str)) {
            return null;
        }
        if (z) {
            return ImmutableMap.of("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i));
        }
        return ImmutableMap.of("cached_value_found", String.valueOf(z));
    }

    public C1887570z6u(BufferedDiskCache bufferedDiskCache, CacheKeyFactory cacheKeyFactory, InterfaceC1888230z7y interfaceC1888230z7y, InterfaceC1889000z9D interfaceC1889000z9D, InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M) {
        this.LIZ = bufferedDiskCache;
        this.LIZIZ = cacheKeyFactory;
        this.LIZJ = interfaceC1888230z7y;
        this.LIZLLL = interfaceC1889000z9D;
        this.LJ = interfaceC1887230z6M;
    }
}
