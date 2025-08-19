package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.QualityInfo;
import java.io.IOException;

/* renamed from: X.0z8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1888700z8j implements InterfaceC1886110z4Y {
    public final /* synthetic */ C1888670z8g LIZ;

    public C1888700z8j(C1888670z8g c1888670z8g) {
        this.LIZ = c1888670z8g;
    }

    @Override // X.InterfaceC1886110z4Y
    public CloseableImage decode(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) throws IOException {
        ImageDecodeOptions imageDecodeOptionsNewDecodeOptionForStrategy = C1888670z8g.newDecodeOptionForStrategy(imageDecodeOptions, encodedImage);
        ImageFormat imageFormat = encodedImage.getImageFormat();
        if (imageFormat == DefaultImageFormats.JPEG) {
            return this.LIZ.decodeJpeg(encodedImage, i, qualityInfo, imageDecodeOptionsNewDecodeOptionForStrategy);
        }
        if (imageFormat == DefaultImageFormats.GIF) {
            return this.LIZ.decodeGif(encodedImage, i, qualityInfo, imageDecodeOptionsNewDecodeOptionForStrategy);
        }
        if (imageFormat == DefaultImageFormats.WEBP_ANIMATED) {
            return this.LIZ.decodeAnimatedWebp(encodedImage, i, qualityInfo, imageDecodeOptionsNewDecodeOptionForStrategy);
        }
        if (imageFormat == C1888680z8h.LIZIZ()) {
            return this.LIZ.decodeAnimatedHeif(encodedImage, i, qualityInfo, imageDecodeOptions);
        }
        if (imageFormat != ImageFormat.UNKNOWN) {
            return this.LIZ.decodeStaticImage(encodedImage, imageDecodeOptionsNewDecodeOptionForStrategy);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown image format");
        sb.append(C1888670z8g.parseEncodedImageInfo(encodedImage));
        throw new DecodeException(StringBuilderCache.release(sb), encodedImage);
    }
}
