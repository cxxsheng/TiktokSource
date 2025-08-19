package X;

import O.O;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.facebook.common.internal.Closeables;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imageformat.ImageFormatChecker;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.0z8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888670z8g implements InterfaceC1886110z4Y {
    public static boolean LJII = true;
    public final InterfaceC1886110z4Y LIZ;
    public final InterfaceC1886110z4Y LIZIZ;
    public final InterfaceC1886110z4Y LIZJ;
    public final InterfaceC1886110z4Y LIZLLL;
    public final InterfaceC1888780z8r LJ;
    public final C1888700z8j LJFF;
    public final Map<ImageFormat, InterfaceC1886110z4Y> LJI;

    public static void setEnableOOMHeif(boolean z) {
        LJII = z;
    }

    public static String parseEncodedImageInfo(EncodedImage encodedImage) {
        InputStream inputStream = encodedImage.getInputStream();
        byte[] bArr = new byte[64];
        try {
            try {
                inputStream.read(bArr);
            } finally {
                try {
                    Closeables.close(inputStream, true);
                } catch (IOException unused) {
                }
            }
        } catch (IOException e) {
            FLog.w("DefaultImageDecoder", e, "read encode Image 64 byte", new Object[0]);
        }
        return O.C("ImageFormat:", encodedImage.getImageFormat().getName(), Constants.COLON_SEPARATOR, Arrays.toString(bArr));
    }

    public static ImageDecodeOptions newDecodeOptionForStrategy(ImageDecodeOptions imageDecodeOptions, EncodedImage encodedImage) throws IOException {
        boolean z;
        Bitmap.Config bitmapConfig;
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setFrom(imageDecodeOptions);
        String uri = encodedImage.getUri();
        int viewWidth = encodedImage.getViewWidth();
        int viewHeight = encodedImage.getViewHeight();
        int width = encodedImage.getWidth();
        int height = encodedImage.getHeight();
        if (!encodedImage.hasAlpha() && !encodedImage.is10Bit()) {
            z = false;
        } else {
            z = true;
        }
        ImageFormat imageFormat = encodedImage.getImageFormat();
        if (imageDecodeOptions.isSelectBitmapConfig) {
            bitmapConfig = imageDecodeOptions.bitmapConfig;
        } else {
            bitmapConfig = AbstractC1891050zCW.getStrategy().getBitmapConfig(uri, viewWidth, viewHeight, width, height, z, imageFormat);
        }
        imageDecodeOptionsBuilder.setBitmapConfig(bitmapConfig);
        return imageDecodeOptionsBuilder.build();
    }

    public CloseableStaticBitmap decodeStaticImage(EncodedImage encodedImage, ImageDecodeOptions imageDecodeOptions) {
        Rect regionToDecode = encodedImage.getRegionToDecode();
        if (regionToDecode == null || !imageDecodeOptions.useSmartCrop) {
            regionToDecode = imageDecodeOptions.regionToDecode;
        }
        CloseableReference<Bitmap> closeableReferenceDecodeFromEncodedImageWithColorSpace = this.LJ.decodeFromEncodedImageWithColorSpace(encodedImage, imageDecodeOptions.bitmapConfig, regionToDecode, imageDecodeOptions.transformToSRGB);
        try {
            InterfaceC1888990z9C interfaceC1888990z9C = imageDecodeOptions.bitmapTransformation;
            if (interfaceC1888990z9C != null) {
                Bitmap bitmap = closeableReferenceDecodeFromEncodedImageWithColorSpace.get();
                if (interfaceC1888990z9C.modifiesTransparency()) {
                    bitmap.setHasAlpha(true);
                }
                interfaceC1888990z9C.transform(bitmap);
            }
            return new CloseableStaticBitmap(closeableReferenceDecodeFromEncodedImageWithColorSpace, ImmutableQualityInfo.FULL_QUALITY, encodedImage.getRotationAngle(), encodedImage.getExifOrientation(), regionToDecode, encodedImage.getRegionToDecode(), encodedImage.getSampleSize(), encodedImage.getImageFormat());
        } finally {
            closeableReferenceDecodeFromEncodedImageWithColorSpace.close();
        }
    }

    public CloseableImage decodeAnimatedHeif(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
        return this.LIZJ.decode(encodedImage, i, qualityInfo, imageDecodeOptions);
    }

    public CloseableImage decodeAnimatedWebp(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
        return this.LIZIZ.decode(encodedImage, i, qualityInfo, imageDecodeOptions);
    }

    public CloseableImage decodeGif(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
        InterfaceC1886110z4Y interfaceC1886110z4Y;
        if (!imageDecodeOptions.forceStaticImage && (interfaceC1886110z4Y = this.LIZ) != null) {
            return interfaceC1886110z4Y.decode(encodedImage, i, qualityInfo, imageDecodeOptions);
        }
        return decodeStaticImage(encodedImage, imageDecodeOptions);
    }

    @Override // X.InterfaceC1886110z4Y
    public CloseableImage decode(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) throws IOException {
        InterfaceC1886110z4Y interfaceC1886110z4Y;
        InterfaceC1886110z4Y interfaceC1886110z4Y2 = imageDecodeOptions.customImageDecoder;
        if (interfaceC1886110z4Y2 != null) {
            return interfaceC1886110z4Y2.decode(encodedImage, i, qualityInfo, imageDecodeOptions);
        }
        ImageFormat imageFormat = encodedImage.getImageFormat();
        if (imageFormat == null || imageFormat == ImageFormat.UNKNOWN) {
            imageFormat = ImageFormatChecker.getImageFormat_WrapIOException(encodedImage.getInputStream());
            encodedImage.setImageFormat(imageFormat);
        }
        Map<ImageFormat, InterfaceC1886110z4Y> map = this.LJI;
        if (map != null && (interfaceC1886110z4Y = map.get(imageFormat)) != null) {
            if (LJII) {
                return interfaceC1886110z4Y.decode(encodedImage, i, qualityInfo, newDecodeOptionForStrategy(imageDecodeOptions, encodedImage));
            }
            return interfaceC1886110z4Y.decode(encodedImage, i, qualityInfo, imageDecodeOptions);
        }
        return this.LJFF.decode(encodedImage, i, qualityInfo, imageDecodeOptions);
    }

    public CloseableStaticBitmap decodeJpeg(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
        Rect regionToDecode = encodedImage.getRegionToDecode();
        if (regionToDecode == null || !imageDecodeOptions.useSmartCrop) {
            regionToDecode = imageDecodeOptions.regionToDecode;
        }
        CloseableReference<Bitmap> closeableReferenceDecodeJPEGFromEncodedImageWithColorSpace = this.LJ.decodeJPEGFromEncodedImageWithColorSpace(encodedImage, imageDecodeOptions.bitmapConfig, regionToDecode, i, imageDecodeOptions.transformToSRGB);
        try {
            InterfaceC1888990z9C interfaceC1888990z9C = imageDecodeOptions.bitmapTransformation;
            if (interfaceC1888990z9C != null) {
                Bitmap bitmap = closeableReferenceDecodeJPEGFromEncodedImageWithColorSpace.get();
                if (interfaceC1888990z9C.modifiesTransparency()) {
                    bitmap.setHasAlpha(true);
                }
                interfaceC1888990z9C.transform(bitmap);
            }
            return new CloseableStaticBitmap(closeableReferenceDecodeJPEGFromEncodedImageWithColorSpace, qualityInfo, encodedImage.getRotationAngle(), encodedImage.getExifOrientation(), regionToDecode, encodedImage.getRegionToDecode(), encodedImage.getSampleSize(), encodedImage.getImageFormat());
        } finally {
            closeableReferenceDecodeJPEGFromEncodedImageWithColorSpace.close();
        }
    }

    public C1888670z8g(InterfaceC1886110z4Y interfaceC1886110z4Y, InterfaceC1886110z4Y interfaceC1886110z4Y2, InterfaceC1886110z4Y interfaceC1886110z4Y3, InterfaceC1886110z4Y interfaceC1886110z4Y4, InterfaceC1888780z8r interfaceC1888780z8r) {
        this(interfaceC1886110z4Y, interfaceC1886110z4Y2, interfaceC1886110z4Y3, interfaceC1886110z4Y4, interfaceC1888780z8r, null);
    }

    public C1888670z8g(InterfaceC1886110z4Y interfaceC1886110z4Y, InterfaceC1886110z4Y interfaceC1886110z4Y2, InterfaceC1886110z4Y interfaceC1886110z4Y3, InterfaceC1886110z4Y interfaceC1886110z4Y4, InterfaceC1888780z8r interfaceC1888780z8r, Map<ImageFormat, InterfaceC1886110z4Y> map) {
        this.LJFF = new C1888700z8j(this);
        this.LIZ = interfaceC1886110z4Y;
        this.LIZIZ = interfaceC1886110z4Y2;
        this.LIZJ = interfaceC1886110z4Y3;
        this.LIZLLL = interfaceC1886110z4Y4;
        this.LJ = interfaceC1888780z8r;
        this.LJI = map;
    }
}
