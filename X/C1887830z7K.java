package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;

/* renamed from: X.0z7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887830z7K implements InterfaceC1887230z6M<EncodedImage> {
    public final InterfaceC1887850z7M<EncodedImage>[] LIZ;

    public C1887830z7K(InterfaceC1887850z7M<EncodedImage>... interfaceC1887850z7MArr) {
        Preconditions.checkNotNull(interfaceC1887850z7MArr);
        InterfaceC1887850z7M<EncodedImage>[] interfaceC1887850z7MArr2 = interfaceC1887850z7MArr;
        this.LIZ = interfaceC1887850z7MArr2;
        Preconditions.checkElementIndex(0, interfaceC1887850z7MArr2.length);
    }

    @Override // X.InterfaceC1887230z6M
    public void produceResults(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        if (producerContext.getImageRequest().getResizeOptions() == null) {
            consumer.onNewResult(null, 1);
        } else {
            if (produceResultsFromThumbnailProducer(0, consumer, producerContext)) {
                return;
            }
            consumer.onNewResult(null, 1);
        }
    }

    public boolean produceResultsFromThumbnailProducer(final int i, final Consumer<EncodedImage> consumer, final ProducerContext producerContext) {
        ResizeOptions resizeOptions = producerContext.getImageRequest().getResizeOptions();
        while (true) {
            InterfaceC1887850z7M<EncodedImage>[] interfaceC1887850z7MArr = this.LIZ;
            if (i < interfaceC1887850z7MArr.length) {
                if (interfaceC1887850z7MArr[i].canProvideImageForSize(resizeOptions)) {
                    if (i != -1) {
                        this.LIZ[i].produceResults(new AbstractC1887910z7S<EncodedImage, EncodedImage>(consumer, producerContext, i) { // from class: X.0z7J
                            public final ProducerContext LIZJ;
                            public final int LIZLLL;
                            public final ResizeOptions LJ;

                            @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
                            public final void onFailureImpl(Throwable th) {
                                if (!this.LJFF.produceResultsFromThumbnailProducer(this.LIZLLL + 1, getConsumer(), this.LIZJ)) {
                                    getConsumer().onFailure(th);
                                }
                            }

                            @Override // X.AbstractC1887410z6e
                            public final void onNewResultImpl(Object obj, int i2) {
                                EncodedImage encodedImage = (EncodedImage) obj;
                                if (encodedImage != null && (AbstractC1887410z6e.isNotLast(i2) || C1887840z7L.isImageBigEnough(encodedImage, this.LJ))) {
                                    getConsumer().onNewResult(encodedImage, i2);
                                } else {
                                    if (!AbstractC1887410z6e.isLast(i2)) {
                                        return;
                                    }
                                    EncodedImage.closeSafely(encodedImage);
                                    if (this.LJFF.produceResultsFromThumbnailProducer(this.LIZLLL + 1, getConsumer(), this.LIZJ)) {
                                        return;
                                    }
                                    getConsumer().onNewResult(null, 1);
                                }
                            }

                            {
                                this.LIZJ = producerContext;
                                this.LIZLLL = i;
                                this.LJ = producerContext.getImageRequest().getResizeOptions();
                            }
                        }, producerContext);
                        return true;
                    }
                    return false;
                }
                i++;
            } else {
                return false;
            }
        }
    }
}
