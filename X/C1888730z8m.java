package X;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;

/* renamed from: X.0z8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888730z8m implements InterfaceC1886110z4Y {
    @Override // X.InterfaceC1886110z4Y
    public final CloseableImage decode(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
        CloseableReference<Bitmap> closeableReferenceDecodeFromEncodedImageWithColorSpace = ImagePipelineFactory.getInstance().getPlatformDecoder().decodeFromEncodedImageWithColorSpace(encodedImage, imageDecodeOptions.bitmapConfig, null, imageDecodeOptions.transformToSRGB);
        try {
            InterfaceC1888990z9C interfaceC1888990z9C = imageDecodeOptions.bitmapTransformation;
            if (interfaceC1888990z9C != null) {
                Bitmap bitmap = closeableReferenceDecodeFromEncodedImageWithColorSpace.get();
                if (interfaceC1888990z9C.modifiesTransparency()) {
                    bitmap.setHasAlpha(true);
                }
                interfaceC1888990z9C.transform(bitmap);
            }
            return new CloseableStaticBitmap(closeableReferenceDecodeFromEncodedImageWithColorSpace, ImmutableQualityInfo.FULL_QUALITY, encodedImage.getRotationAngle(), encodedImage.getExifOrientation());
        } finally {
            closeableReferenceDecodeFromEncodedImageWithColorSpace.close();
        }
    }
}
