package X;

import bolts.Continuation;
import bolts.Task;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0z6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1887540z6r implements InterfaceC1887230z6M<EncodedImage> {
    public final BufferedDiskCache LIZ;
    public final BufferedDiskCache LIZIZ;
    public final HashMap<String, BufferedDiskCache> LIZJ;
    public final CacheKeyFactory LIZLLL;
    public final InterfaceC1887230z6M<EncodedImage> mInputProducer;
    public final InterfaceC1888230z7y mPooledByteBufferFactory;

    public boolean LIZJ(ProducerContext producerContext) {
        return producerContext.getImageRequest().isDiskCacheEnabled();
    }

    public static boolean isTaskCancelled(Task<?> task) {
        if (!task.isCancelled()) {
            if (task.isFaulted() && (task.getError() instanceof CancellationException)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public CacheKey LIZIZ(CacheKeyFactory cacheKeyFactory, ProducerContext producerContext) {
        return cacheKeyFactory.getEncodedCacheKey(producerContext.getImageRequest(), producerContext.getCallerContext());
    }

    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<EncodedImage> consumer, final ProducerContext producerContext) {
        boolean z;
        BufferedDiskCache bufferedDiskCache;
        ImageRequest imageRequest = producerContext.getImageRequest();
        if (!LIZJ(producerContext)) {
            if (producerContext.getLowestPermittedRequestLevel().getValue() >= ImageRequest.RequestLevel.DISK_CACHE.getValue()) {
                consumer.onNewResult(null, 1);
                return;
            } else {
                this.mInputProducer.produceResults(consumer, producerContext);
                return;
            }
        }
        producerContext.getListener().onProducerStart(producerContext.getId(), "DiskCacheProducer");
        CacheKey cacheKeyLIZIZ = LIZIZ(this.LIZLLL, producerContext);
        if (imageRequest.getCacheChoice() == ImageRequest.CacheChoice.SMALL) {
            z = true;
        } else {
            z = false;
        }
        if (imageRequest.getCacheChoice() != ImageRequest.CacheChoice.CUSTOM || (bufferedDiskCache = this.LIZJ.get(imageRequest.getCustomCacheName())) == null) {
            if (z) {
                bufferedDiskCache = this.LIZIZ;
            } else {
                bufferedDiskCache = this.LIZ;
            }
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Task<EncodedImage> task = bufferedDiskCache.get(cacheKeyLIZIZ, atomicBoolean);
        final String id = producerContext.getId();
        final ProducerListener listener = producerContext.getListener();
        task.continueWith(new Continuation<EncodedImage, Void>() { // from class: X.0z6q
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
            @Override // bolts.Continuation
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Void then(bolts.Task<com.facebook.imagepipeline.image.EncodedImage> r9) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 295
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1887530z6q.then(bolts.Task):java.lang.Void");
            }
        });
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z6s
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                atomicBoolean.set(true);
            }
        });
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

    public C1887540z6r(BufferedDiskCache bufferedDiskCache, BufferedDiskCache bufferedDiskCache2, HashMap<String, BufferedDiskCache> map, CacheKeyFactory cacheKeyFactory, InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M, InterfaceC1888230z7y interfaceC1888230z7y) {
        this.LIZ = bufferedDiskCache;
        this.LIZIZ = bufferedDiskCache2;
        this.LIZJ = map;
        this.LIZLLL = cacheKeyFactory;
        this.mInputProducer = interfaceC1887230z6M;
        this.mPooledByteBufferFactory = interfaceC1888230z7y;
    }
}
