package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.facebook.common.logging.FLog;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import java.io.OutputStream;

/* renamed from: X.0z8E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888390z8E implements InterfaceC1888400z8F {
    public final int LIZ;

    public C1888390z8E(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC1888400z8F
    public InterfaceC1888340z89 createImageTranscoder(ImageFormat imageFormat, final boolean z) {
        final int i = this.LIZ;
        return new InterfaceC1888340z89(z, i) { // from class: X.0z84
            public final boolean LIZ;
            public final int LIZIZ;

            @Override // X.InterfaceC1888340z89
            public String getIdentifier() {
                return "SimpleImageTranscoder";
            }

            @Override // X.InterfaceC1888340z89
            public boolean canTranscode(ImageFormat imageFormat2) {
                if (imageFormat2 == DefaultImageFormats.JPEG) {
                    return true;
                }
                return false;
            }

            public static Bitmap.CompressFormat LIZ(ImageFormat imageFormat2) {
                if (imageFormat2 == null) {
                    return Bitmap.CompressFormat.JPEG;
                }
                if (imageFormat2 == DefaultImageFormats.JPEG) {
                    return Bitmap.CompressFormat.JPEG;
                }
                if (imageFormat2 == DefaultImageFormats.PNG) {
                    return Bitmap.CompressFormat.PNG;
                }
                if (DefaultImageFormats.isStaticWebpFormat(imageFormat2)) {
                    return Bitmap.CompressFormat.WEBP;
                }
                return Bitmap.CompressFormat.JPEG;
            }

            {
                this.LIZ = z;
                this.LIZIZ = i;
            }

            @Override // X.InterfaceC1888340z89
            public boolean canResize(EncodedImage encodedImage, RotationOptions rotationOptions, ResizeOptions resizeOptions) {
                if (rotationOptions == null) {
                    rotationOptions = RotationOptions.autoRotate();
                }
                if (this.LIZ && C1887880z7P.determineSampleSize(rotationOptions, resizeOptions, encodedImage, this.LIZIZ) > 1) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [android.graphics.BitmapFactory$Options] */
            /* JADX WARN: Type inference failed for: r2v5 */
            @Override // X.InterfaceC1888340z89
            public C1888360z8B transcode(EncodedImage encodedImage, OutputStream outputStream, RotationOptions rotationOptions, ResizeOptions resizeOptions, ImageFormat imageFormat2, Integer num) throws Throwable {
                int iDetermineSampleSize;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                OutOfMemoryError e;
                RotationOptions rotationOptionsAutoRotate = rotationOptions;
                if (num == null) {
                    num = 85;
                }
                if (rotationOptionsAutoRotate == null) {
                    rotationOptionsAutoRotate = RotationOptions.autoRotate();
                }
                int i2 = 1;
                if (!this.LIZ) {
                    iDetermineSampleSize = 1;
                } else {
                    iDetermineSampleSize = C1887880z7P.determineSampleSize(rotationOptionsAutoRotate, resizeOptions, encodedImage, this.LIZIZ);
                }
                Bitmap options = new BitmapFactory.Options();
                ((BitmapFactory.Options) options).inSampleSize = iDetermineSampleSize;
                try {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(encodedImage.getInputStream(), null, options);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                        FLog.e("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                        return new C1888360z8B(2);
                    }
                    Matrix transformationMatrix = C1888280z83.getTransformationMatrix(encodedImage, rotationOptionsAutoRotate);
                    try {
                        if (transformationMatrix != null) {
                            try {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getHeight(), transformationMatrix, false);
                            } catch (OutOfMemoryError e2) {
                                e = e2;
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                                FLog.e("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                                C1888360z8B c1888360z8B = new C1888360z8B(2);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                                return c1888360z8B;
                            } catch (Throwable th) {
                                th = th;
                                options = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                                options.recycle();
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                                throw th;
                            }
                        } else {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                        }
                        try {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(LIZ(imageFormat2), num.intValue(), outputStream);
                            if (iDetermineSampleSize > 1) {
                                i2 = 0;
                            }
                            C1888360z8B c1888360z8B2 = new C1888360z8B(i2);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                            return c1888360z8B2;
                        } catch (OutOfMemoryError e3) {
                            e = e3;
                            FLog.e("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                            C1888360z8B c1888360z8B3 = new C1888360z8B(2);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                            return c1888360z8B3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (OutOfMemoryError e4) {
                    FLog.e("SimpleImageTranscoder", "Out-Of-Memory during transcode", e4);
                    return new C1888360z8B(2);
                }
            }
        };
    }
}
