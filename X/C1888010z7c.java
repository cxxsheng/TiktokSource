package X;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.media.MediaUtils;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.imagepipeline.producers.ThreadHandoffProducerQueue;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0z7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888010z7c {
    public final ContentResolver LIZ;
    public final C1888020z7d LIZIZ;
    public NetworkFetcher LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final ThreadHandoffProducerQueue LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final InterfaceC1888400z8F LJIIIZ;
    public NetworkFetcher LJIIJ;
    public C1887400z6d LJIIJJI;
    public C1888150z7q LJIIL;
    public C1888150z7q LJIILIIL;
    public C1888150z7q LJIILJJIL;
    public C1887870z7O LJIILL;
    public C1887870z7O LJIILLIIL;
    public C1887290z6S LJIIZILJ;
    public C1887290z6S LJIJ;
    public InterfaceC1887230z6M<EncodedImage> LJIJI;
    public C1887870z7O LJIJJ;
    public C1887400z6d LJIJJLI;
    public C1887400z6d LJIL;
    public C1887400z6d LJJ;
    public C1887400z6d LJJI;
    public C1887400z6d LJJIFFI;
    public C1887400z6d LJJII;
    public C1887400z6d LJJIII;
    public C1887400z6d LJJIIJ;
    public C1887400z6d LJJIIJZLJL;
    public final Map<InterfaceC1887230z6M<CloseableReference<CloseableImage>>, InterfaceC1887230z6M<CloseableReference<CloseableImage>>> LJJIIZ = new HashMap();
    public final Map<InterfaceC1887230z6M<CloseableReference<CloseableImage>>, InterfaceC1887230z6M<Void>> LJJIIZI = new HashMap();
    public final Map<InterfaceC1887230z6M<CloseableReference<CloseableImage>>, InterfaceC1887230z6M<CloseableReference<CloseableImage>>> LJJIJ = new HashMap();

    public final synchronized InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJII() {
        if (this.LJIL == null) {
            this.LJIL = LJIJJ(this.LIZIZ.newLocalFileFetchProducer());
        }
        return this.LJIL;
    }

    public final synchronized InterfaceC1887230z6M LJIIIIZZ() {
        if (this.LJJ == null) {
            this.LJJ = LJIJJ(this.LIZIZ.newLocalContentUriFetchProducer());
        }
        return this.LJJ;
    }

    public final synchronized C1887400z6d LJIIJ() {
        if (Build.VERSION.SDK_INT >= 29) {
        } else {
            throw new IllegalStateException("Unreachable exception. Just to make linter happy");
        }
        return LJIJ(this.LIZIZ.newLocalContentUriThumbnailProducer());
    }

    public final synchronized InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJIIL() {
        if (this.LJIJJLI == null) {
            this.LJIJJLI = LJIJJLI(this.LIZIZ.newLocalFileFetchProducer());
        }
        return this.LJIJJLI;
    }

    public final synchronized InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJIILIIL() {
        if (this.LJJII == null) {
            this.LJJII = LJIJJLI(this.LIZIZ.newLocalResourceFetchProducer());
        }
        return this.LJJII;
    }

    public final synchronized InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJIILJJIL() {
        if (this.LJJI == null) {
            this.LJJI = LJIJ(this.LIZIZ.newLocalVideoThumbnailProducer());
        }
        return this.LJJI;
    }

    public final synchronized InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJIILLIIL() {
        if (this.LJJIIJZLJL == null) {
            this.LJJIIJZLJL = LJIJJLI(this.LIZIZ.newQualifiedResourceFetchProducer());
        }
        return this.LJJIIJZLJL;
    }

    public final synchronized InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJI() {
        if (this.LJJIIJ == null) {
            this.LJJIIJ = LJIJI(this.LIZIZ.newResizeAndRotateProducer(C1888020z7d.newAddImageTransformMetaDataProducer(this.LIZIZ.newDataFetchProducer()), true, this.LJIIIZ));
        }
        return this.LJJIIJ;
    }

    public final synchronized InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJIIIZ() {
        if (this.LJJIFFI == null) {
            this.LJJIFFI = LJIL(this.LIZIZ.newLocalContentUriFetchProducer(), new InterfaceC1887850z7M[]{this.LIZIZ.newLocalContentUriThumbnailFetchProducer(), this.LIZIZ.newLocalExifThumbnailProducer()});
        }
        return this.LJJIFFI;
    }

    public final synchronized InterfaceC1887230z6M<Void> LJIIJJI() {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence");
        }
        if (this.LJIIZILJ == null) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence:init");
            }
            this.LJIIZILJ = C1888020z7d.newSwallowResultProducer(LIZIZ());
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return this.LJIIZILJ;
    }

    public InterfaceC1887230z6M<CloseableReference<PooledByteBuffer>> getLocalContentUriFetchEncodedImageProducerSequence() {
        synchronized (this) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getLocalContentUriFetchEncodedImageProducerSequence");
            }
            if (this.LJIJJ == null) {
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.beginSection("ProducerSequenceFactory#getLocalContentUriFetchEncodedImageProducerSequence:init");
                }
                this.LJIJJ = new C1887870z7O(LIZ());
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        return this.LJIJJ;
    }

    public InterfaceC1887230z6M<CloseableReference<PooledByteBuffer>> getLocalFileFetchEncodedImageProducerSequence() {
        synchronized (this) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence");
            }
            if (this.LJIILL == null) {
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.beginSection("ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence:init");
                }
                this.LJIILL = new C1887870z7O(LIZIZ());
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        return this.LJIILL;
    }

    public InterfaceC1887230z6M<CloseableReference<PooledByteBuffer>> getNetworkFetchEncodedImageProducerSequence() {
        synchronized (this) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence");
            }
            if (this.LJIILLIIL == null) {
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.beginSection("ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence:init");
                }
                this.LJIILLIIL = new C1887870z7O(LIZJ());
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        return this.LJIILLIIL;
    }

    public final synchronized InterfaceC1887230z6M<EncodedImage> LIZ() {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ProducerSequenceFactory#getBackgroundLocalContentUriFetchToEncodeMemorySequence");
        }
        if (this.LJIILJJIL == null) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getBackgroundLocalContentUriFetchToEncodeMemorySequence:init");
            }
            this.LJIILJJIL = this.LIZIZ.newBackgroundThreadHandoffProducer(LJJ(this.LIZIZ.newLocalContentUriFetchProducer()), this.LJFF);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return this.LJIILJJIL;
    }

    public final synchronized InterfaceC1887230z6M<EncodedImage> LIZIZ() {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence");
        }
        if (this.LJIIL == null) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence:init");
            }
            this.LJIIL = this.LIZIZ.newBackgroundThreadHandoffProducer(LJJ(this.LIZIZ.newLocalFileFetchProducer()), this.LJFF);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return this.LJIIL;
    }

    public final synchronized InterfaceC1887230z6M<EncodedImage> LIZJ() {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence");
        }
        if (this.LJIILIIL == null || this.LJIIJ != null) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence:init");
            }
            this.LJIILIIL = this.LIZIZ.newBackgroundThreadHandoffProducer(LJFF(), this.LJFF);
            this.LJIIJ = null;
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return this.LJIILIIL;
    }

    public final synchronized InterfaceC1887230z6M<EncodedImage> LJFF() {
        boolean z;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence");
        }
        if (this.LJIJI == null || this.LJIIJ != null) {
            NetworkFetcher networkFetcher = this.LJIIJ;
            if (networkFetcher != null) {
                this.LIZJ = networkFetcher;
                this.LJIIJ = null;
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence:init");
            }
            C1887900z7R c1887900z7RNewAddImageTransformMetaDataProducer = C1888020z7d.newAddImageTransformMetaDataProducer(LJJ(this.LIZIZ.newNetworkFetchProducer(this.LIZJ)));
            this.LJIJI = c1887900z7RNewAddImageTransformMetaDataProducer;
            C1888020z7d c1888020z7d = this.LIZIZ;
            if (this.LIZLLL && !this.LJI) {
                z = true;
            } else {
                z = false;
            }
            this.LJIJI = c1888020z7d.newResizeAndRotateProducer(c1887900z7RNewAddImageTransformMetaDataProducer, z, this.LJIIIZ);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return this.LJIJI;
    }

    public final synchronized InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJIILL() {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ProducerSequenceFactory#getNetworkFetchSequence");
        }
        if (this.LJIIJJI == null || this.LJIIJ != null) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getNetworkFetchSequence:init");
            }
            this.LJIIJJI = LJIJI(LJFF());
            this.LJIIJ = null;
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return this.LJIIJJI;
    }

    public void setNetworkFetcher(NetworkFetcher networkFetcher) {
        this.LJIIJ = networkFetcher;
    }

    public final synchronized InterfaceC1887230z6M<CloseableReference<CloseableImage>> LJ(InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6M) {
        InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MNewBitmapPrepareProducer;
        interfaceC1887230z6MNewBitmapPrepareProducer = (InterfaceC1887230z6M) ((HashMap) this.LJJIJ).get(interfaceC1887230z6M);
        if (interfaceC1887230z6MNewBitmapPrepareProducer == null) {
            interfaceC1887230z6MNewBitmapPrepareProducer = this.LIZIZ.newBitmapPrepareProducer(interfaceC1887230z6M);
            ((HashMap) this.LJJIJ).put(interfaceC1887230z6M, interfaceC1887230z6MNewBitmapPrepareProducer);
        }
        return interfaceC1887230z6MNewBitmapPrepareProducer;
    }

    public final C1887400z6d LJIJ(InterfaceC1887230z6M interfaceC1887230z6M) {
        return this.LIZIZ.newBitmapMemoryCacheGetProducer(this.LIZIZ.newBackgroundThreadHandoffProducer(this.LIZIZ.newBitmapMemoryCacheKeyMultiplexProducer(this.LIZIZ.newBitmapMemoryCacheProducer(interfaceC1887230z6M)), this.LJFF));
    }

    public final C1887400z6d LJIJI(InterfaceC1887230z6M interfaceC1887230z6M) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        }
        C1887400z6d c1887400z6dLJIJ = LJIJ(this.LIZIZ.newDecodeProducer(interfaceC1887230z6M));
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return c1887400z6dLJIJ;
    }

    public final C1887400z6d LJIJJLI(AbstractC1888200z7v abstractC1888200z7v) {
        return LJIL(abstractC1888200z7v, new InterfaceC1887850z7M[]{this.LIZIZ.newLocalExifThumbnailProducer()});
    }

    public static String LJIIZILJ(Uri uri) {
        String strValueOf = String.valueOf(uri);
        if (strValueOf.length() > 30) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf.substring(0, 30));
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return strValueOf;
    }

    public InterfaceC1887230z6M<Void> getDecodedImagePrefetchProducerSequence(ImageRequest imageRequest) {
        InterfaceC1887230z6M<Void> interfaceC1887230z6M;
        InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLIZLLL = LIZLLL(imageRequest);
        if (this.LJII) {
            interfaceC1887230z6MLIZLLL = LJ(interfaceC1887230z6MLIZLLL);
        }
        synchronized (this) {
            if (!((HashMap) this.LJJIIZI).containsKey(interfaceC1887230z6MLIZLLL)) {
                ((HashMap) this.LJJIIZI).put(interfaceC1887230z6MLIZLLL, C1888020z7d.newSwallowResultProducer(interfaceC1887230z6MLIZLLL));
            }
            interfaceC1887230z6M = (InterfaceC1887230z6M) ((HashMap) this.LJJIIZI).get(interfaceC1887230z6MLIZLLL);
        }
        return interfaceC1887230z6M;
    }

    public final C1887400z6d LJIJJ(AbstractC1888200z7v abstractC1888200z7v) {
        return LJIJI(this.LIZIZ.newResizedImageCacheKeyMultiplexProducer(this.LIZIZ.newResizedImageDiskCacheReadProducer(C1888020z7d.newBranchOnSeparateImagesProducer(this.LIZIZ.newResizedImageDiskCacheWriteProducer(this.LIZIZ.newThumbnailBranchProducer(new InterfaceC1887850z7M[]{this.LIZIZ.newLocalContentUriThumbnailFetchProducer(), this.LIZIZ.newLocalExifThumbnailProducer()}), true, this.LJIIIZ), this.LIZIZ.newThrottlingProducer(this.LIZIZ.newResizedImageDiskCacheWriteProducer(C1888020z7d.newAddImageTransformMetaDataProducer(LJJ(abstractC1888200z7v)), true, this.LJIIIZ))))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1887460z6j LJJ(InterfaceC1887230z6M interfaceC1887230z6M) {
        C1887520z6p c1887520z6pNewDiskCacheWriteProducer;
        if (this.LJIIIIZZ) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#newDiskCacheSequence");
            }
            if (this.LJ) {
                c1887520z6pNewDiskCacheWriteProducer = this.LIZIZ.newDiskCacheWriteProducer(this.LIZIZ.newPartialDiskCacheProducer(interfaceC1887230z6M));
            } else {
                c1887520z6pNewDiskCacheWriteProducer = this.LIZIZ.newDiskCacheWriteProducer(interfaceC1887230z6M);
            }
            interfaceC1887230z6M = this.LIZIZ.newDiskCacheReadProducer(c1887520z6pNewDiskCacheWriteProducer);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        return this.LIZIZ.newEncodedCacheKeyMultiplexProducer(this.LIZIZ.newEncodedMemoryCacheProducer(interfaceC1887230z6M));
    }

    public InterfaceC1887230z6M<CloseableReference<CloseableImage>> getDecodedImageProducerSequence(ImageRequest imageRequest) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ProducerSequenceFactory#getDecodedImageProducerSequence");
        }
        InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLIZLLL = LIZLLL(imageRequest);
        if (imageRequest.getPostprocessor() != null) {
            synchronized (this) {
                if (!((HashMap) this.LJJIIZ).containsKey(interfaceC1887230z6MLIZLLL)) {
                    ((HashMap) this.LJJIIZ).put(interfaceC1887230z6MLIZLLL, this.LIZIZ.newPostprocessorBitmapMemoryCacheProducer(this.LIZIZ.newPostprocessorProducer(interfaceC1887230z6MLIZLLL)));
                }
                interfaceC1887230z6MLIZLLL = (InterfaceC1887230z6M) ((HashMap) this.LJJIIZ).get(interfaceC1887230z6MLIZLLL);
            }
        }
        if (this.LJII) {
            interfaceC1887230z6MLIZLLL = LJ(interfaceC1887230z6MLIZLLL);
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return interfaceC1887230z6MLIZLLL;
    }

    public InterfaceC1887230z6M<Void> getEncodedImagePrefetchProducerSequence(ImageRequest imageRequest) {
        boolean z;
        C1887290z6S c1887290z6S;
        Preconditions.checkNotNull(imageRequest);
        if (imageRequest.getLowestPermittedRequestLevel().getValue() <= ImageRequest.RequestLevel.ENCODED_MEMORY_CACHE.getValue()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        int sourceUriType = imageRequest.getSourceUriType();
        if (sourceUriType != 0) {
            if (sourceUriType != 2 && sourceUriType != 3) {
                Uri sourceUri = imageRequest.getSourceUri();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unsupported uri scheme for encoded image fetch! Uri is: ");
                sb.append(LJIIZILJ(sourceUri));
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return LJIIJJI();
        }
        synchronized (this) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence");
            }
            if (this.LJIJ == null) {
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.beginSection("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence:init");
                }
                this.LJIJ = C1888020z7d.newSwallowResultProducer(LIZJ());
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            c1887290z6S = this.LJIJ;
        }
        return c1887290z6S;
    }

    public InterfaceC1887230z6M<CloseableReference<PooledByteBuffer>> getEncodedImageProducerSequence(ImageRequest imageRequest) {
        boolean z;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getEncodedImageProducerSequence");
            }
            Preconditions.checkNotNull(imageRequest);
            if (imageRequest.getLowestPermittedRequestLevel().getValue() <= ImageRequest.RequestLevel.ENCODED_MEMORY_CACHE.getValue()) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkArgument(z);
            Uri sourceUri = imageRequest.getSourceUri();
            int sourceUriType = imageRequest.getSourceUriType();
            if (sourceUriType != 0) {
                if (sourceUriType != 2 && sourceUriType != 3) {
                    if (sourceUriType != 4 && sourceUriType != 9 && sourceUriType != 10) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported uri scheme for encoded image fetch! Uri is: ");
                        sb.append(LJIIZILJ(sourceUri));
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    return getLocalContentUriFetchEncodedImageProducerSequence();
                }
                InterfaceC1887230z6M<CloseableReference<PooledByteBuffer>> localFileFetchEncodedImageProducerSequence = getLocalFileFetchEncodedImageProducerSequence();
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
                return localFileFetchEncodedImageProducerSequence;
            }
            InterfaceC1887230z6M<CloseableReference<PooledByteBuffer>> networkFetchEncodedImageProducerSequence = getNetworkFetchEncodedImageProducerSequence();
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            return networkFetchEncodedImageProducerSequence;
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public final InterfaceC1887230z6M<CloseableReference<CloseableImage>> LIZLLL(ImageRequest imageRequest) {
        Uri sourceUri;
        int sourceUriType;
        C1887400z6d c1887400z6d;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ProducerSequenceFactory#getBasicDecodedImageSequence");
            }
            Preconditions.checkNotNull(imageRequest);
            sourceUri = imageRequest.getSourceUri();
            Preconditions.checkNotNull(sourceUri, "Uri is null.");
            sourceUriType = imageRequest.getSourceUriType();
        } finally {
        }
        if (sourceUriType != 0) {
            switch (sourceUriType) {
                case 2:
                case 9:
                    InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJIILJJIL = LJIILJJIL();
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                    return interfaceC1887230z6MLJIILJJIL;
                case 3:
                    if (imageRequest.isResizedImageDiskCacheActuallyEnabled()) {
                        InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJII = LJII();
                        if (C2399681Iq3.isTracing()) {
                            C2399681Iq3.endSection();
                        }
                        return interfaceC1887230z6MLJII;
                    }
                    InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJIIL = LJIIL();
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                    return interfaceC1887230z6MLJIIL;
                case 4:
                    if (MediaUtils.isVideo(this.LIZ.getType(sourceUri))) {
                        InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJIILJJIL2 = LJIILJJIL();
                        if (C2399681Iq3.isTracing()) {
                            C2399681Iq3.endSection();
                        }
                        return interfaceC1887230z6MLJIILJJIL2;
                    }
                    InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJIIIZ = LJIIIZ();
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                    return interfaceC1887230z6MLJIIIZ;
                case 5:
                    synchronized (this) {
                        if (this.LJJIII == null) {
                            this.LJJIII = LJIJJLI(this.LIZIZ.newLocalAssetFetchProducer());
                        }
                        c1887400z6d = this.LJJIII;
                    }
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                    return c1887400z6d;
                case 6:
                    InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJIILIIL = LJIILIIL();
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                    return interfaceC1887230z6MLJIILIIL;
                case 7:
                    InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJI = LJI();
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                    return interfaceC1887230z6MLJI;
                case 8:
                    InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJIILLIIL = LJIILLIIL();
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                    return interfaceC1887230z6MLJIILLIIL;
                case 10:
                    if (imageRequest.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                        return LJIIJ();
                    }
                    if (imageRequest.isResizedImageDiskCacheActuallyEnabled()) {
                        InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJIIIIZZ = LJIIIIZZ();
                        if (C2399681Iq3.isTracing()) {
                            C2399681Iq3.endSection();
                        }
                        return interfaceC1887230z6MLJIIIIZZ;
                    }
                    InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJIIIZ2 = LJIIIZ();
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                    return interfaceC1887230z6MLJIIIZ2;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported uri scheme! Uri is: ");
                    sb.append(LJIIZILJ(sourceUri));
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
        InterfaceC1887230z6M<CloseableReference<CloseableImage>> interfaceC1887230z6MLJIILL = LJIILL();
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return interfaceC1887230z6MLJIILL;
    }

    public final C1887400z6d LJIL(AbstractC1888200z7v abstractC1888200z7v, InterfaceC1887850z7M[] interfaceC1887850z7MArr) {
        return LJIJI(C1888020z7d.newBranchOnSeparateImagesProducer(this.LIZIZ.newResizeAndRotateProducer(this.LIZIZ.newThumbnailBranchProducer(interfaceC1887850z7MArr), true, this.LJIIIZ), this.LIZIZ.newThrottlingProducer(this.LIZIZ.newResizeAndRotateProducer(C1888020z7d.newAddImageTransformMetaDataProducer(LJJ(abstractC1888200z7v)), true, this.LJIIIZ))));
    }

    public C1888010z7c(ContentResolver contentResolver, C1888020z7d c1888020z7d, NetworkFetcher networkFetcher, boolean z, boolean z2, ThreadHandoffProducerQueue threadHandoffProducerQueue, boolean z3, boolean z4, boolean z5, boolean z6, InterfaceC1888400z8F interfaceC1888400z8F) {
        this.LIZ = contentResolver;
        this.LIZIZ = c1888020z7d;
        this.LIZJ = networkFetcher;
        this.LIZLLL = z;
        this.LJFF = threadHandoffProducerQueue;
        this.LJI = z3;
        this.LJII = z4;
        this.LJ = z5;
        this.LJIIIIZZ = z6;
        this.LJIIIZ = interfaceC1888400z8F;
    }
}
