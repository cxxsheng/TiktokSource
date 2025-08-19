package X;

import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imageutils.BitmapUtil;
import java.io.IOException;

/* renamed from: X.0z7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887840z7L {
    public static int getAcceptableSize(int i) {
        return (int) (i * 1.3333334f);
    }

    public static boolean isImageBigEnough(EncodedImage encodedImage, ResizeOptions resizeOptions) throws IOException {
        if (encodedImage == null) {
            return false;
        }
        int rotationAngle = encodedImage.getRotationAngle();
        if (rotationAngle != 90 && rotationAngle != 270) {
            return isImageBigEnough(encodedImage.getWidth(), encodedImage.getHeight(), resizeOptions);
        }
        return isImageBigEnough(encodedImage.getHeight(), encodedImage.getWidth(), resizeOptions);
    }

    public static boolean isImageBigEnough(int i, int i2, ResizeOptions resizeOptions) {
        if (resizeOptions == null) {
            float acceptableSize = getAcceptableSize(i);
            float f = BitmapUtil.LIZIZ;
            if (acceptableSize >= f && getAcceptableSize(i2) >= ((int) f)) {
                return true;
            }
            return false;
        }
        if (getAcceptableSize(i) >= resizeOptions.width && getAcceptableSize(i2) >= resizeOptions.height) {
            return true;
        }
        return false;
    }
}
