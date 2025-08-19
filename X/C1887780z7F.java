package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.UriUtil;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import java.util.concurrent.Executor;

/* renamed from: X.0z7F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887780z7F implements InterfaceC1887230z6M<CloseableReference<CloseableImage>> {
    public final InterfaceC1889000z9D LIZ;
    public final InterfaceC1887790z7G LIZIZ;
    public final InterfaceC1887230z6M<EncodedImage> LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean mDownsampleEnabled;
    public final boolean mDownsampleEnabledForNetwork;
    public final Executor mExecutor;
    public final InterfaceC1886110z4Y mImageDecoder;
    public final boolean mOomOptEnabled;

    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<CloseableReference<CloseableImage>> consumer, final ProducerContext producerContext) {
        AbstractC1887610z6y abstractC1887610z6y;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("DecodeProducer#produceResults");
            }
            if (!UriUtil.isNetworkUri(producerContext.getImageRequest().getSourceUri())) {
                final boolean z = this.LIZLLL;
                final int i = this.LJ;
                abstractC1887610z6y = new AbstractC1887610z6y(this, consumer, producerContext, z, i) { // from class: X.0z7D
                    @Override // X.AbstractC1887610z6y
                    public final QualityInfo LIZLLL() {
                        return ImmutableQualityInfo.of(0, false, false);
                    }

                    @Override // X.AbstractC1887610z6y
                    public final int LIZJ(EncodedImage encodedImage) {
                        return encodedImage.getSize();
                    }

                    @Override // X.AbstractC1887610z6y
                    public final synchronized boolean LJFF(EncodedImage encodedImage, int i2) {
                        if (AbstractC1887410z6e.isNotLast(i2)) {
                            return false;
                        }
                        return this.mJobScheduler.updateJob(encodedImage, i2);
                    }
                };
            } else {
                final C1887970z7Y c1887970z7Y = new C1887970z7Y(this.LIZ);
                final C1887980z7Z c1887980z7Z = new C1887980z7Z(this.LIZ);
                final InterfaceC1887790z7G interfaceC1887790z7G = this.LIZIZ;
                final boolean z2 = this.LIZLLL;
                final int i2 = this.LJ;
                abstractC1887610z6y = new AbstractC1887610z6y(this, consumer, producerContext, c1887970z7Y, interfaceC1887790z7G, c1887980z7Z, z2, i2) { // from class: X.0z7E
                    public final C1887970z7Y LJII;
                    public final InterfaceC1887790z7G LJIIIIZZ;
                    public final C1887980z7Z LJIIIZ;
                    public final ProducerContext LJIIJ;
                    public int LJIIJJI;

                    @Override // X.AbstractC1887610z6y
                    public final QualityInfo LIZLLL() {
                        return this.LJIIIIZZ.getQualityInfo(this.LJII.getBestScanNumber());
                    }

                    @Override // X.AbstractC1887610z6y
                    public final int LIZJ(EncodedImage encodedImage) {
                        if (encodedImage.getImageFormat() == DefaultImageFormats.JPEG) {
                            return this.LJII.getBestScanEndOffset();
                        }
                        if (encodedImage.getImageFormat() == DefaultImageFormats.WEBP_ANIMATED) {
                            return this.LJIIIZ.getBestScanEndOffset();
                        }
                        return 0;
                    }

                    @Override // X.AbstractC1887610z6y
                    public final synchronized boolean LJFF(EncodedImage encodedImage, int i3) {
                        boolean zUpdateJob = this.mJobScheduler.updateJob(encodedImage, i3);
                        if ((AbstractC1887410z6e.isNotLast(i3) || AbstractC1887410z6e.statusHasFlag(i3, 8)) && !AbstractC1887410z6e.statusHasFlag(i3, 4) && EncodedImage.isValid(encodedImage)) {
                            if (encodedImage.getImageFormat() == DefaultImageFormats.JPEG) {
                                if (!this.LJIIJ.getImageRequest().getProgressiveRenderingEnabled()) {
                                    return false;
                                }
                                if (!this.LJII.parseMoreData(encodedImage)) {
                                    return false;
                                }
                                int bestScanNumber = this.LJII.getBestScanNumber();
                                int i4 = this.LJIIJJI;
                                if (bestScanNumber <= i4) {
                                    return false;
                                }
                                if (bestScanNumber < this.LJIIIIZZ.getNextScanNumberToDecode(i4) && !this.LJII.isEndMarkerRead()) {
                                    return false;
                                }
                                this.LJIIJJI = bestScanNumber;
                            } else if (encodedImage.getImageFormat() == DefaultImageFormats.WEBP_ANIMATED) {
                                if (!this.LJIIJ.getImageRequest().getProgressiveRenderingAnimatedEnabled()) {
                                    return false;
                                }
                                if (!this.LJIIIZ.parseMoreData(encodedImage)) {
                                    return false;
                                }
                                int bestScanNumber2 = this.LJIIIZ.getBestScanNumber();
                                if (bestScanNumber2 - this.LJIIJJI < this.LJIIJ.getImageRequest().getAwebpScanNumber() && this.LJIIJJI != 0) {
                                    return false;
                                }
                                this.LJIIJJI = bestScanNumber2;
                            } else if (DefaultImageFormats.isHeifFormat(encodedImage.getImageFormat()) && !this.LJIIJ.getImageRequest().getProgressiveRenderingHeicEnabled()) {
                                return false;
                            }
                        }
                        return zUpdateJob;
                    }

                    {
                        Preconditions.checkNotNull(c1887970z7Y);
                        this.LJII = c1887970z7Y;
                        Preconditions.checkNotNull(interfaceC1887790z7G);
                        this.LJIIIIZZ = interfaceC1887790z7G;
                        Preconditions.checkNotNull(c1887980z7Z);
                        this.LJIIIZ = c1887980z7Z;
                        Preconditions.checkNotNull(producerContext);
                        this.LJIIJ = producerContext;
                        this.LJIIJJI = 0;
                    }
                };
            }
            this.LIZJ.produceResults(abstractC1887610z6y, producerContext);
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public C1887780z7F(InterfaceC1889000z9D interfaceC1889000z9D, Executor executor, InterfaceC1886110z4Y interfaceC1886110z4Y, InterfaceC1887790z7G interfaceC1887790z7G, boolean z, boolean z2, boolean z3, InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M, int i, boolean z4) {
        Preconditions.checkNotNull(interfaceC1889000z9D);
        this.LIZ = interfaceC1889000z9D;
        Preconditions.checkNotNull(executor);
        this.mExecutor = executor;
        Preconditions.checkNotNull(interfaceC1886110z4Y);
        this.mImageDecoder = interfaceC1886110z4Y;
        Preconditions.checkNotNull(interfaceC1887790z7G);
        this.LIZIZ = interfaceC1887790z7G;
        this.mDownsampleEnabled = z;
        this.mDownsampleEnabledForNetwork = z2;
        Preconditions.checkNotNull(interfaceC1887230z6M);
        this.LIZJ = interfaceC1887230z6M;
        this.LIZLLL = z3;
        this.LJ = i;
        this.mOomOptEnabled = z4;
    }
}
