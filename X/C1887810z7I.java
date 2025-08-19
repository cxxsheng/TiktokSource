package X;

import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.IOException;

/* renamed from: X.0z7I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887810z7I implements InterfaceC1887230z6M<EncodedImage> {
    public final InterfaceC1887230z6M<EncodedImage> LIZ;
    public final InterfaceC1887230z6M<EncodedImage> mInputProducer2;

    public C1887810z7I(InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M, InterfaceC1887230z6M<EncodedImage> interfaceC1887230z6M2) {
        this.LIZ = interfaceC1887230z6M;
        this.mInputProducer2 = interfaceC1887230z6M2;
    }

    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<EncodedImage> consumer, final ProducerContext producerContext) {
        this.LIZ.produceResults(new AbstractC1887910z7S<EncodedImage, EncodedImage>(consumer, producerContext) { // from class: X.0z7H
            public final ProducerContext LIZJ;

            @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
            public final void onFailureImpl(Throwable th) {
                this.LIZLLL.mInputProducer2.produceResults(getConsumer(), this.LIZJ);
            }

            @Override // X.AbstractC1887410z6e
            public final void onNewResultImpl(Object obj, int i) throws IOException {
                EncodedImage encodedImage = (EncodedImage) obj;
                ImageRequest imageRequest = this.LIZJ.getImageRequest();
                boolean zIsLast = AbstractC1887410z6e.isLast(i);
                boolean zIsImageBigEnough = C1887840z7L.isImageBigEnough(encodedImage, imageRequest.getResizeOptions());
                if (encodedImage != null && (zIsImageBigEnough || imageRequest.getLocalThumbnailPreviewsEnabled())) {
                    if (zIsLast && zIsImageBigEnough) {
                        getConsumer().onNewResult(encodedImage, i);
                        return;
                    } else {
                        getConsumer().onNewResult(encodedImage, AbstractC1887410z6e.turnOffStatusFlag(i, 1));
                    }
                }
                if (!zIsLast || zIsImageBigEnough || imageRequest.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                    return;
                }
                EncodedImage.closeSafely(encodedImage);
                this.LIZLLL.mInputProducer2.produceResults(getConsumer(), this.LIZJ);
            }

            {
                this.LIZJ = producerContext;
            }
        }, producerContext);
    }
}
